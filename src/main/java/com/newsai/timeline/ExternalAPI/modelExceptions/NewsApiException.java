package com.newsai.timeline.ExternalAPI.modelExceptions;

public class NewsApiException extends RuntimeException {
  public NewsApiException(String message) {
    super(message);
  }
}
