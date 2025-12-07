package com.mdkj.domain.bo;

import lombok.Data;

@Data
public class LoginBo {
    /**
     * id
     */
    private Long id;
    /**
     * 电话
     */
    private String phone;
    /**
     * 用户名
     */
    private String username;
    /**
     * 昵称
     */
    private String nickName;
}
