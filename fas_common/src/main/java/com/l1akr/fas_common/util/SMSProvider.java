package com.l1akr.fas_common.util;

import com.aliyun.auth.credentials.Credential;
import com.aliyun.auth.credentials.provider.StaticCredentialProvider;
import com.aliyun.sdk.service.dypnsapi20170525.AsyncClient;
import com.aliyun.sdk.service.dypnsapi20170525.models.SendSmsVerifyCodeRequest;
import com.aliyun.sdk.service.dypnsapi20170525.models.SendSmsVerifyCodeResponse;
import com.l1akr.fas_common.enums.CountryCodeEnum;
import com.l1akr.fas_common.enums.SingNameEnum;
import com.l1akr.fas_common.enums.TemplateCodeEnum;
import darabonba.core.client.ClientOverrideConfiguration;
import lombok.extern.slf4j.Slf4j;
import java.util.concurrent.CompletableFuture;

@Slf4j
public class SMSProvider {

    public final static CountryCodeEnum DEFAULT_COUNTRY_CODE = CountryCodeEnum.CN;
    public final static SingNameEnum DEFAULT_SING_NAME = SingNameEnum.QUICK_VERIFY_CODE;
    public final static TemplateCodeEnum DEFAULT_TEMPLATE_CODE = TemplateCodeEnum.LOGIN_OR_REGISTER;
    public final static String DEFAULT_TEMPLATE_PARAM = "{\"code\":\"##code##\",\"min\":\"5\"}";
    public final static Long DEFAULT_INTERVAL = 60L;
    public final static Long DEFAULT_VALID_TIME = 60L;
    public final static Long DEFAULT_CODE_LENGTH = 4L;

    private final AsyncClient asyncClient;

    public SMSProvider(String accessKeyId, String accessKeySecret) {
        StaticCredentialProvider provider = StaticCredentialProvider.create(Credential.builder()
                .accessKeyId(accessKeyId)
                .accessKeySecret(accessKeySecret)
                .build());
        asyncClient = AsyncClient.builder()
                .credentialsProvider(provider)
                .region("cn-hangzhou")
                .overrideConfiguration(
                        ClientOverrideConfiguration.create()
                                .setEndpointOverride("dypnsapi.aliyuncs.com")
                ).build();
    }

    public CompletableFuture<SendSmsVerifyCodeResponse> sendSMS(String phoneNumber) throws Exception {
        return sendSMS(phoneNumber,
                DEFAULT_COUNTRY_CODE.getCode().toString(),
                DEFAULT_SING_NAME.getContent(),
                DEFAULT_TEMPLATE_CODE.getTemplateCode());
    }

    public CompletableFuture<SendSmsVerifyCodeResponse> sendSMS(String phoneNumber, String countryCode, String singName, String templateCode) throws Exception {
        return sendSMS(phoneNumber, countryCode, singName, templateCode, null, 60L, 60L, 4L, true);
    }

    private CompletableFuture<SendSmsVerifyCodeResponse> sendSMS(String phoneNum,
                        String countryCode,
                        String signName,
                        String templateCode,
                        String templateParam,
                        Long interval,
                        Long validTime,
                        Long codeLength,
                        Boolean returnVerifyCode) throws Exception {
        SendSmsVerifyCodeRequest request = SendSmsVerifyCodeRequest.builder()
                .countryCode(countryCode == null ? DEFAULT_COUNTRY_CODE.getCode().toString() : countryCode)
                .templateCode(templateCode == null ? DEFAULT_TEMPLATE_CODE.getTemplateCode() : templateCode)
                .templateParam(templateParam == null ? DEFAULT_TEMPLATE_PARAM : templateParam)
                .interval(interval == null ? DEFAULT_INTERVAL : interval)
                .validTime(validTime == null ? DEFAULT_VALID_TIME : validTime)
                .returnVerifyCode(true)
                .codeLength(codeLength == null ? DEFAULT_CODE_LENGTH : codeLength)
                .phoneNumber(phoneNum)
                .signName(signName == null ? DEFAULT_SING_NAME.getContent() : signName)
                .build();
        return asyncClient.sendSmsVerifyCode(request);
    }

}
