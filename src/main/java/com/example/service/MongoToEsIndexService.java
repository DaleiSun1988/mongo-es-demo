package com.example.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MongoToEsIndexService {

  private static final Logger log = LoggerFactory.getLogger(MongoToEsIndexService.class);

  public void index(String collection) {
    log.info("Starting MongoDB to Elasticsearch sync...");
    clearOldIndex();
  }

  private void clearOldIndex() {}
}
