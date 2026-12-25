package com.ksorigy.taskmanagementsystem.config;

import com.dropbox.core.DbxRequestConfig;
import com.dropbox.core.oauth.DbxCredential;
import com.dropbox.core.v2.DbxClientV2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DropboxConfig {
    private static final String CLIENT_IDENTIFIER = "denny-task-manager-dev";

    @Value("${dropbox.app.key}")
    private String appKey;
    @Value("${dropbox.app.secret}")
    private String appSecret;
    @Value("${dropbox.refresh.token}")
    private String refreshToken;

    @Bean
    public DbxClientV2 dbxClientV2() {
        DbxRequestConfig dbxRequestConfig = DbxRequestConfig.newBuilder(CLIENT_IDENTIFIER).build();
        DbxCredential dbxCredential = new DbxCredential("", 0L, refreshToken, appKey, appSecret);

        return new DbxClientV2(dbxRequestConfig, dbxCredential);
    }
}
