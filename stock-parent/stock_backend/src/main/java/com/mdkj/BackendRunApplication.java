package com.mdkj;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.mdkj.mapper")
public class BackendRunApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendRunApplication.class);
        System.out.println("启动成功！！！");
    }
}
