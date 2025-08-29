package com.example.hiring.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "app.hiring")
public class AppProps {
    private String baseUrl;
    private String generatePath;
    private String submitPath;
    private String name;
    private String regNo;
    private String email;

    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }

    public String getGeneratePath() { return generatePath; }
    public void setGeneratePath(String generatePath) { this.generatePath = generatePath; }

    public String getSubmitPath() { return submitPath; }
    public void setSubmitPath(String submitPath) { this.submitPath = submitPath; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
