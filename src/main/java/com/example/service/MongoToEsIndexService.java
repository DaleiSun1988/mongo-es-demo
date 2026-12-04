package com.example.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Service
public class MongoToEsIndexService {

  private static final Logger log = LoggerFactory.getLogger(MongoToEsIndexService.class);

  private final RestClient restClient;

  public MongoToEsIndexService(RestClient restClient) {
    this.restClient = restClient;
  }

  public void index(String collection) {
    log.info("Starting MongoDB to Elasticsearch sync...");
    clearOldIndex(collection);
  }

  private void clearOldIndex(String collection) {
    try {
      ResponseEntity<Void> response =
          restClient.head().uri("/" + collection).retrieve().toBodilessEntity();

      if (response.getStatusCode().is2xxSuccessful()) {
        restClient.delete().uri("/" + collection).retrieve().toBodilessEntity();
        log.info("Old '{}' index deleted.");
      }
    } catch (HttpClientErrorException.NotFound e) {
      log.info("Index '{}' does not exist yet. Proceeding...", collection);
    } catch (Exception e) {
      log.info("Failed to clear index '{}': {}", collection, e.getMessage());
    }
  }
}
