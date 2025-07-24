package com.l1akr.fasauth.controller;

import com.aliyun.sdk.service.dypnsapi20170525.models.SendSmsVerifyCodeResponse;
import com.l1akr.fas_common.Result;
import com.l1akr.fas_common.util.SMSProvider;
import fas.user.User;
import fas.user.UserServiceGrpc;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@Slf4j
public class AuthController {

    public static final String TAG = "AuthController";

    @GrpcClient("fas-user-service")
    private UserServiceGrpc.UserServiceBlockingStub fasUserBlockingStub;
    public final SMSProvider smsProvider;

    public AuthController(SMSProvider smsProvider) {
        this.smsProvider = smsProvider;
    }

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

    @GetMapping("/sendSMS")
    public Result<Void> sendSMS(@RequestParam("phone") String phone) throws Exception {
        log.info("send sms to phone: {}", phone);
        CompletableFuture<SendSmsVerifyCodeResponse> response = smsProvider.sendSMS(phone);
        response.thenAccept(resp -> {
            String code = resp.getBody().getCode();
            if (!code.equals("OK")) {
                throw new RuntimeException("send sms failed");
            }
            String verifyCode = resp.getBody().getModel().getVerifyCode();
            String resuestId = resp.getBody().getModel().getRequestId();
            if (!StringUtils.hasText(code) || !StringUtils.hasText(resuestId)) {
                throw new RuntimeException("Verify code is empty");
            }
            log.info("send verify code {} to {}, requestId {}", verifyCode, phone, resuestId);
            // 添加code到缓存，等待下一步登录使用
        })
        .exceptionally(e -> {
            log.error("send sms failed as: {}", e.getMessage());
            throw new RuntimeException(e);
        });
        return Result.success(null);
    }


}