package com.mdkj.controller;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.mdkj.domain.SysUser;
import com.mdkj.domain.bo.LoginBo;
import com.mdkj.domain.vo.LoginVo;
import com.mdkj.service.SysUserService;
import com.mdkj.utils.R;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class SysUserController {
    @Autowired
    private SysUserService service;

    @GetMapping("/user/findAll")
    public R<List<SysUser>> findAll(){
        return R.ok("查询全部用户成功", service.findAll());
    }
    @ApiOperation("根据用户名查询用户信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "username",value = "用户名",dataType = "string",required = true,type = "path"),
    })
    @GetMapping("/user/{userName}")
    public R<SysUser> getUserByUsername(@PathVariable("userName") String userName){
        return R.ok("根据用户名称查询用户成功",service.getUserByUsername(userName));
    }
    @ApiOperation("用户登录")
    @RequestMapping("/login")
    public R<R<LoginBo>> login(@RequestBody LoginVo loginVo){
        return R.ok("登陆成功",service.login(loginVo));
    }
    @ApiOperation("获取验证码")
    @GetMapping("/captcha")
    public R<Map<String,String>> getCaptchaCode(){
        return service.getCaptchaCode();
    }

    @PostMapping("/user/add")
    public R<?> add(@RequestBody SysUser sysUser){
        service.add(sysUser);
        return R.ok("新增成功");
    }
    @PostMapping("/user/update")
    public R<?> update(@RequestBody SysUser sysUser){
        service.updateById(sysUser);
        return R.ok("修改成功");
    }
    @PostMapping("/user/delete")
    public R<?> delete(@RequestParam String ids){
        service.deleteByIds(ids);
        return R.ok("删除成功");
    }

    @SneakyThrows
    @GetMapping("/user/writeAll")
    public void writeAll(HttpServletResponse response){
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("用户表", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        EasyExcel.write(response.getOutputStream(), SysUser.class)
                .sheet("用户表")
                .doWrite(service.findAll());
    }
    @SneakyThrows
    @GetMapping("/user/readeAll")
    public R<?> readeAll(@RequestParam("file") MultipartFile file) {
        ArrayList<SysUser> list = new ArrayList<>();
        EasyExcel.read(file.getInputStream(), SysUser.class, new AnalysisEventListener<SysUser>() {
                    @Override
                    public void invoke(SysUser sysUser, AnalysisContext analysisContext) {
                        list.add(sysUser);
                        sysUser.setPassword("123456");
                        service.add(sysUser);
                    }

                    @Override
                    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
                        System.out.println("完成。。。。");
                    }
                })
                .sheet()
                .doRead();
        return R.ok("导入成功", list);

    }
    }
