package com.example.hiring.model;

public class GenerateWebhookResponse {
  private String webhook;      // returned webhook URL
  private String accessToken;  // JWT string

  public String getWebhook() { return webhook; }
  public void setWebhook(String webhook) { this.webhook = webhook; }
  public String getAccessToken() { return accessToken; }
  public void setAccessToken(String accessToken) { this.accessToken = accessToken; }
}
