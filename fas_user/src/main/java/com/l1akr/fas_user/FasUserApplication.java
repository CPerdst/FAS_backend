package com.l1akr.fas_user;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.l1akr.fas_user.pojo.dao")
public class FasUserApplication {

    public static void main(String[] args) {
        SpringApplication.run(FasUserApplication.class, args);
    }

}
