package com.example.controller;

import com.example.service.MongoToEsIndexService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mongo-es")
public class MongoToEsIndexController {

  private static Logger log = LoggerFactory.getLogger(MongoToEsIndexController.class);

  private final MongoToEsIndexService mongoToEsIndexService;

  public MongoToEsIndexController(MongoToEsIndexService mongoToEsIndexService) {
    this.mongoToEsIndexService = mongoToEsIndexService;
  }

  @PostMapping("/index/{collection}")
  public void index(@PathVariable String collection) {
    log.info("collection = {}.", collection);
  }
}
