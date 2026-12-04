package com.example.config;

import java.net.URI;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @param baseUrl Elastic base url
 * @param username Elastic username
 * @param password Elastic password
 */
@ConfigurationProperties(prefix = "es")
public record ElasticConfig(URI baseUrl, String username, String password) {}
