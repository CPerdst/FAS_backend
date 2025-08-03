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
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import java.util.concurrent.CompletableFuture;

@Slf4j
public class SMSProvider {

    private final static CountryCodeEnum DEFAULT_COUNTRY_CODE = CountryCodeEnum.CN;
    private final static SingNameEnum DEFAULT_SING_NAME = SingNameEnum.QUICK_VERIFY_CODE;
    private final static TemplateCodeEnum DEFAULT_TEMPLATE_CODE = TemplateCodeEnum.LOGIN_OR_REGISTER;
    private final static String DEFAULT_TEMPLATE_PARAM = "{\"code\":\"##code##\",\"min\":\"5\"}";
    private final static Long DEFAULT_INTERVAL = 60L; // 默认时间间隔1分钟
    private final static Long DEFAULT_VALID_TIME = 300L; // 默认有效时长5分钟
    private final static Long DEFAULT_CODE_LENGTH = 4L; // 默认验证码长度4位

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
                .returnVerifyCode(returnVerifyCode)
                .codeLength(codeLength == null ? DEFAULT_CODE_LENGTH : codeLength)
                .phoneNumber(phoneNum)
                .signName(signName == null ? DEFAULT_SING_NAME.getContent() : signName)
                .build();
        return asyncClient.sendSmsVerifyCode(request);
    }

    public void sendSMS(SMSBuilderInitializer smsBuilderInitializer) {
        SMSBuilder smsBuilder = smsBuilderInitializer.initialize(new SMSBuilder.SMSBuilderBuilder());
        sendSMS(smsBuilder);
    }

    public void sendSMS(SMSBuilder smsBuilder) {
        try {
            CompletableFuture<SendSmsVerifyCodeResponse> asyncResponse = sendSMS(
                    smsBuilder.getPhoneNumber(),
                    smsBuilder.getCountryCode(),
                    smsBuilder.getSingName(),
                    smsBuilder.getTemplateCode(),
                    smsBuilder.getTemplateParam(),
                    smsBuilder.getInterval(),
                    smsBuilder.getValidTime(),
                    smsBuilder.getCodeLength(),
                    smsBuilder.returnVerifyCode
            );
            if (smsBuilder.getReturnVerifyCode()) {
                SMSCallback callback = smsBuilder.getCallback();
                if (callback != null) {
                    asyncResponse.thenAccept(response -> {
                        String code = response.getBody().getCode();
                        if (!code.equals("OK")) {
                            callback.onException(new RuntimeException(response.getBody().getMessage()));
                            return;
                        }
                        String verifyCode = response.getBody().getModel().getVerifyCode();
                        String requestId = response.getBody().getModel().getRequestId();
                        callback.onReceivedCode(verifyCode, requestId);
                    });
                }
            }
        } catch (Exception e) {
            if (smsBuilder.getCallback() != null) {
                smsBuilder.getCallback().onException(e);
            }
        }

    }

    public interface SMSBuilderInitializer {

        SMSBuilder initialize(SMSBuilder.SMSBuilderBuilder builder);

    }


    public interface SMSCallback {

        void onReceivedCode(String code, String requestId);

        void onException(Exception e);

    }

    @Builder
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class SMSBuilder {

        private String phoneNumber = null;

        @Builder.Default
        private String countryCode = DEFAULT_COUNTRY_CODE.getCode().toString();

        @Builder.Default
        private String singName = DEFAULT_SING_NAME.getContent();

        @Builder.Default
        private String templateCode = DEFAULT_TEMPLATE_CODE.getTemplateCode();

        @Builder.Default
        private String templateParam = DEFAULT_TEMPLATE_PARAM;

        @Builder.Default
        private Long interval = DEFAULT_INTERVAL;

        @Builder.Default
        private Long validTime = DEFAULT_VALID_TIME;

        @Builder.Default
        private Long codeLength = DEFAULT_CODE_LENGTH;

        @Builder.Default
        private Boolean returnVerifyCode = true;

        private SMSCallback callback = null;

    }

}
