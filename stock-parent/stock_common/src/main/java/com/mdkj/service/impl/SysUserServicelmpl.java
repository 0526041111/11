package com.mdkj.service.impl;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import com.alibaba.druid.util.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.mdkj.domain.StockConstant;
import com.mdkj.domain.SysUser;
import com.mdkj.domain.bo.LoginBo;
import com.mdkj.domain.vo.LoginVo;
import com.mdkj.mapper.SysUserMapper;
import com.mdkj.service.SysUserService;
import com.mdkj.utils.R;
import com.mdkj.utils.ResponseCode;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SysUserServicelmpl implements SysUserService {


    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    public R<Map<String, String>> getCaptchaCode() {
        LineCaptcha captcha = CaptchaUtil.createLineCaptcha(250, 40,4,5);
        captcha.setBackground(Color.LIGHT_GRAY);
        String code = captcha.getCode();
        String imageBase64 = captcha.getImageBase64();
        String sessionId = IdWorker.getIdStr();
        redisTemplate.opsForValue().set(StockConstant.CHECK_PREFIX + sessionId,code);
        Map<String,String> map = new HashMap<>();
        map.put("imageData",imageBase64);
        map.put("sessionId",sessionId);
        return R.ok(map);
    }

    @Autowired
    private RedisTemplate redisTemplate;


    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public R<LoginBo> login(LoginVo vo) {
        //判断参数是否合法
        if (vo == null || StringUtils.isEmpty(vo.getUsername()) ||   // 用户名
                StringUtils.isEmpty(vo.getPassword()) || StringUtils.isEmpty(vo.getCode())) {   // 验证码
            return R.error(ResponseCode.DATA_ERROR);   // 0-参数异常
        }
        // 校验验证码和sessionId是否有效
        if (StringUtils.isEmpty(vo.getCode()) ||    // 验证码
                StringUtils.isEmpty(vo.getSessionId())){    // 验证码对应的sessionId
            return R.error(ResponseCode.CHECK_CODE_ERROR);
        }    // 0-验证码错误
        Object code = redisTemplate.opsForValue().get(StockConstant.CHECK_PREFIX + vo.getSessionId());
        if (code==null){
            return R.error("验证码过期");
        }
        if (!code.toString().equals(vo.getCode())){
            return R.error(ResponseCode.CHECK_CODE_ERROR);
        }

        //根据用户名称查询用户信息，用户名
        SysUser user = sysUserMapper.findByUserName(vo.getUsername());

        //判断用户是否存在
        if (user == null) {
            //用户不存在
            return R.error(ResponseCode.ACCOUNT_NOT_EXISTS);   // 0-该账号不存在
        }

        //调用密码匹配器匹配输入的明文密码和数据库的密文密码
        if (!passwordEncoder.matches(vo.getPassword(), user.getPassword())) {   // 密码！用户密码密文
            return R.error(ResponseCode.USERNAME_OR_PASSWORD_ERROR);   // 0-用户名或密码错误
        }

        //响应
        LoginBo respVo = new LoginBo();
        // respVo.setUsername(user.getUsername());
        // respVo.setClickName(user.getClickName());
        // respVo.setPhone(user.getPhone());
        // respVo.setId(user.getId());

        //发现LoginBo与sysUser对象属性名称和类型一致
        //属性名称与类型必须相同，否则属性值无法copy
        BeanUtils.copyProperties(user, respVo);
        return R.ok(respVo);
    }


    @Override
    public void add(SysUser sysUser) {
        sysUser.setPassword(passwordEncoder.encode(sysUser.getPassword()));
        sysUser.setCreateTime(LocalDateTime.now());
        int insert = mapper.insert(sysUser);
        if (insert != 1) {
            throw new RuntimeException("新增失败");
        }
    }

    @Override
    public void updateById(SysUser sysUser) {
        sysUser.setUpdateTime(LocalDateTime.now());
        int i = mapper.updateById(sysUser);
        if (i != 1) {
            throw new RuntimeException("修改失败");
        }
    }

    @Override
    @Transactional
    public void deleteByIds(String ids) {
        for(String id:ids.split(",")){
            SysUser sysUser = new SysUser();
            sysUser.setId(Long.valueOf(id));
            sysUser.setDeleted(0);
            sysUser.setUpdateTime(LocalDateTime.now());
            mapper.updateById(sysUser);
        }
    }


    @Autowired
    private SysUserMapper mapper;

    @Override
    public List<SysUser> findAll() {
        return mapper.selectList(null);
    }

    @Override
    public SysUser getUserByUsername(String userName) {
        return mapper.findByUsername(userName);
    }
}
