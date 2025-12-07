package com.mdkj.domain.vo;

import lombok.Data;

@Data
public class LoginVo {
    /**
     * 用户名称
     */
    private String username;
    /**
     * 密码
     */
    private String password;
    /**
     * 验证码
     */
    private String code;
    /**
     * sessionId
     */
    private String sessionId;
}
