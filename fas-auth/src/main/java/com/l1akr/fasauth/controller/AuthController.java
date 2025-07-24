package com.l1akr.fasauth.controller;

import fas.user.User;
import fas.user.UserServiceGrpc;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class AuthController {

    public static final String TAG = "AuthController";

    @GrpcClient("fas-user-service")
    private UserServiceGrpc.UserServiceBlockingStub fasUserBlockingStub;

    public AuthController() {}

    @GetMapping("health")
    public String health() {
        return "health";
    }

    @GetMapping("/test")
    public String test() {
        User.GetUserByTelephoneRequest request = User.GetUserByTelephoneRequest.newBuilder()
                        .setTelephone("12345678901")
                                .build();
        User.GetUserByTelephoneResponse getUserByTelephoneResponse = fasUserBlockingStub.getUserByTelephone(request);
        return getUserByTelephoneResponse.getUser().getId();
    }




}