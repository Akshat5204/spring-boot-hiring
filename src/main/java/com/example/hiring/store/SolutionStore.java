package com.example.hiring.store;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class SolutionStore {
  private final JdbcTemplate jdbc;

  public SolutionStore(JdbcTemplate jdbc) {
    this.jdbc = jdbc;
  }

  public void save(String regNo, String finalQuery) {
    jdbc.update("INSERT INTO solutions(reg_no, final_query) VALUES (?, ?)", regNo, finalQuery);
  }
}
