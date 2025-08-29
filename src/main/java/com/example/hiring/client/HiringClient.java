package com.example.hiring.client;

import com.example.hiring.config.AppProps;
import com.example.hiring.model.GenerateWebhookRequest;
import com.example.hiring.model.GenerateWebhookResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class HiringClient {
  private final WebClient webClient;
  private final AppProps props;

  public HiringClient(AppProps props) {
    this.props = props;
    this.webClient = WebClient.builder()
        .baseUrl(props.getBaseUrl())
        .build();
  }

  public GenerateWebhookResponse generateWebhook(GenerateWebhookRequest req) {
    return webClient.post()
        .uri(props.getGeneratePath())
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue(req)
        .retrieve()
        .bodyToMono(GenerateWebhookResponse.class)
        .block();
  }

  public void submitFinalQuery(String finalQuery, String accessToken) {
    // The instructions say Authorization: <accessToken> (no "Bearer " prefix),
    // so we set the header exactly to the token value.
    webClient.post()
        .uri(props.getSubmitPath())
        .header("Authorization", accessToken)
        .contentType(MediaType.APPLICATION_JSON)
        .bodyValue(new SubmitBody(finalQuery))
        .retrieve()
        .toBodilessEntity()
        .block();
  }

  // small inner DTO for submit
  static class SubmitBody {
    private String finalQuery;
    public SubmitBody(String finalQuery) { this.finalQuery = finalQuery; }
    public String getFinalQuery() { return finalQuery; }
    public void setFinalQuery(String finalQuery) { this.finalQuery = finalQuery; }
  }
}
