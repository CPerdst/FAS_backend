package com.l1akr.fasauth;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.l1akr.fas_common.dao")
public class FasAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(FasAuthApplication.class, args);
    }

}
