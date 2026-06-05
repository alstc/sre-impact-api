package com.sre.impact.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Value("${spring.datasource.url:jdbc:postgresql://localhost:5432/sre_impact_db}")
    private String databaseUrl;

    @Value("${spring.datasource.username:sre_user}")
    private String databaseUsername;

    @Value("${spring.datasource.password:sre_pass}")
    private String databasePassword;

    @Value("${server.host:0.0.0.0}")
    private String appHost;

    @Value("${server.port:8000}")
    private int appPort;

    @Value("${spring.profiles.active:development}")
    private String appEnv;

    @Value("${logging.level.root:INFO}")
    private String logLevel;

    public String getDatabaseUrl() {
        return databaseUrl;
    }

    public String getDatabaseUsername() {
        return databaseUsername;
    }

    public String getDatabasePassword() {
        return databasePassword;
    }

    public String getAppHost() {
        return appHost;
    }

    public int getAppPort() {
        return appPort;
    }

    public String getAppEnv() {
        return appEnv;
    }

    public String getLogLevel() {
        return logLevel;
    }
}
