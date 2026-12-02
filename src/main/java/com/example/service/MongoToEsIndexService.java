package com.example.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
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
    restClient.head().uri("/" + collection).retrieve().toBodilessEntity();
  }
}
