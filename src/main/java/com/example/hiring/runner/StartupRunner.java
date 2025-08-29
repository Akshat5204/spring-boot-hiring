package com.example.hiring.runner;

import com.example.hiring.client.HiringClient;
import com.example.hiring.config.AppProps;
import com.example.hiring.model.GenerateWebhookRequest;
import com.example.hiring.model.GenerateWebhookResponse;
import com.example.hiring.store.SolutionStore;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
public class StartupRunner implements ApplicationRunner {
  private final AppProps props;
  private final HiringClient client;
  private final SolutionStore store;

  public StartupRunner(AppProps props, HiringClient client, SolutionStore store) {
    this.props = props;
    this.client = client;
    this.store = store;
  }

  @Override
  public void run(ApplicationArguments args) throws Exception {
    // 1) Generate webhook + token
    var req = new GenerateWebhookRequest(props.getName(), props.getRegNo(), props.getEmail());
    GenerateWebhookResponse resp = client.generateWebhook(req);
    if (resp == null || resp.getAccessToken() == null) {
      throw new IllegalStateException("Failed to obtain webhook/token");
    }

    // 2) Decide which SQL to use (odd => Question 1, even => Question 2)
    String finalQuery = loadSqlForRegNo(props.getRegNo());

    // 3) Store locally
    store.save(props.getRegNo(), finalQuery);

    // 4) Submit final SQL query with JWT in Authorization header
    client.submitFinalQuery(finalQuery, resp.getAccessToken());

    System.out.println(" Submitted solution to webhook: " + resp.getWebhook());
  }

  private String loadSqlForRegNo(String regNo) throws Exception {
    int lastTwo = extractLastTwoDigits(regNo);
    boolean odd = (lastTwo % 2) == 1;
    String path = odd ? "sql/odd.sql" : "sql/even.sql";
    var res = new ClassPathResource(path);
    if (!res.exists()) {
      throw new IllegalStateException("Missing SQL file: " + path);
    }
    try (var in = res.getInputStream()) {
      return new String(in.readAllBytes(), StandardCharsets.UTF_8).trim();
    }
  }

  private int extractLastTwoDigits(String regNo) {
    // keep only digits, then last two; if not enough, default to 0
    String digits = regNo.replaceAll("\\D+", "");
    if (digits.length() < 2) return 0;
    return Integer.parseInt(digits.substring(digits.length() - 2));
  }
}
