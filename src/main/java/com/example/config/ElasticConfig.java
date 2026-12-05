package com.example.config;

import java.net.URI;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @param baseUrl Elastic base url
 * @param username Elastic username
 * @param password Elastic password
 * @param sslBundle Optional Spring Boot SSL bundle name for custom CA truststore
 */
@ConfigurationProperties(prefix = "es")
public record ElasticConfig(URI baseUrl, String username, String password, String sslBundle) {}
