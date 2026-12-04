package com.example.config;

import java.util.Base64;
import org.springframework.boot.restclient.autoconfigure.RestClientSsl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

  private final ElasticConfig elasticConfig;

  public RestClientConfig(ElasticConfig elasticConfig) {
    this.elasticConfig = elasticConfig;
  }

  @Bean
  RestClient esRestClient(RestClient.Builder restClientBuilder, RestClientSsl ssl) {

    return restClientBuilder
        .baseUrl(elasticConfig.baseUrl())
        .defaultHeader(HttpHeaders.AUTHORIZATION, authHeader())
        .build();
  }

  private String authHeader() {
    return "Basic "
        + Base64.getEncoder()
            .encodeToString((elasticConfig.username() + ":" + elasticConfig.password()).getBytes());
  }
}
