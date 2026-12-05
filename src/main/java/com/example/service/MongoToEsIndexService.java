package com.example.service;

import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Service
public class MongoToEsIndexService {

  private static final Logger log = LoggerFactory.getLogger(MongoToEsIndexService.class);
  private static final Pattern VALID_INDEX_NAME = Pattern.compile("^[a-z0-9][a-z0-9_-]{0,254}$");

  private final RestClient restClient;

  public MongoToEsIndexService(@Qualifier("esRestClient") RestClient restClient) {
    this.restClient = restClient;
  }

  public void index(String collection) {
    validateIndexName(collection);
    log.info("Starting MongoDB to Elasticsearch sync for '{}'...", collection);
    clearOldIndex(collection);
  }

  private void validateIndexName(String collection) {
    if (collection == null || !VALID_INDEX_NAME.matcher(collection).matches()) {
      throw new IllegalArgumentException("Invalid index/collection name: " + collection);
    }
  }

  private void clearOldIndex(String collection) {
    try {
      restClient.delete().uri("/{index}", collection).retrieve().toBodilessEntity();
      log.info("Old '{}' index deleted.", collection);
    } catch (HttpClientErrorException.NotFound e) {
      log.info("Index '{}' does not exist yet. Proceeding...", collection);
    } catch (Exception e) {
      log.error("Failed to clear index '{}'", collection, e);
      throw e;
    }
  }
}
