package com.mdkj.domain;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.swing.*;
import java.time.LocalDateTime;

@TableName("sys_user")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SysUser {
    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 用户名称
     */
    @ExcelProperty(value = {"用户基本信息","用户名"},index = 0)
    private String username;
    /**
     * 密码
     */
    @ExcelProperty(value ={"用户基本信息","用户名"},index = 3)
    @ExcelIgnore
    private String password;
    /**
     * 手机号
     */
    @ExcelProperty(value = {"用户基本信息","手机号码"},index = 1)
    private String phone;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 状态
     */
    private Integer status;
    /**
     * 性别
     */
    private Integer sex;
    /**
     * 删除标识
     */
    private Integer deleted;
    /**
     * 创建人
     */
    private Long createId;
    /**
     * 修改人
     */
    private Long updateId;
    private String NickName;
    private int createWhere;
    @DateTimeFormat("yyyy-MM-dd HH:mm:SS")
    private LocalDateTime createTime;
    private LocalDateTime updateTime;


}
