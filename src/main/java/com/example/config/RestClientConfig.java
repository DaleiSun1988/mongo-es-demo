package com.example.config;

import org.springframework.boot.restclient.autoconfigure.RestClientSsl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

  private final ElasticConfig elasticConfig;

  public RestClientConfig(ElasticConfig elasticConfig) {
    this.elasticConfig = elasticConfig;
  }

  @Bean
  RestClient esRestClient(RestClient.Builder restClientBuilder, RestClientSsl ssl) {
    restClientBuilder.baseUrl(elasticConfig.baseUrl());

    if (StringUtils.hasText(elasticConfig.username())
        && StringUtils.hasText(elasticConfig.password())) {
      restClientBuilder.defaultHeaders(
          headers -> headers.setBasicAuth(elasticConfig.username(), elasticConfig.password()));
    }

    if (StringUtils.hasText(elasticConfig.sslBundle())) {
      restClientBuilder.apply(ssl.fromBundle(elasticConfig.sslBundle()));
    }

    return restClientBuilder.build();
  }
}
