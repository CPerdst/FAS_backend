package com.l1akr.fasauth.properties;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ConfigurationProperties(prefix = "properties")
@Component
public class AuthProperties {

    private String alibabaAccessKeyId;

    private String alibabaAccessKeySecret;

}
