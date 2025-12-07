package com.mdkj.service;

import com.mdkj.domain.SysUser;
import com.mdkj.domain.bo.LoginBo;
import com.mdkj.domain.vo.LoginVo;
import com.mdkj.utils.R;

import java.util.List;
import java.util.Map;

public interface SysUserService {
    List<SysUser> findAll();
    SysUser getUserByUsername(String userName);
    R<LoginBo> login(LoginVo loginVo);

    void add(SysUser sysUser);

    void updateById(SysUser sysUser);
    void deleteByIds(String ids);

    R<Map<String, String>> getCaptchaCode();
}
