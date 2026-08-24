package com.rikkeipay.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LangfuseConfig {
 @Bean
 public LangfuseTelemetryClient langfuseTelemetryClient(LangfuseProperties p){
  return new LangfuseTelemetryClient(p.getPublicKey(),p.getSecretKey(),p.getBaseUrl());
 }
 // Adapter: bind this record to the exact Langfuse SDK client/factory for the course SDK version.
 public record LangfuseTelemetryClient(String publicKey,String secretKey,String baseUrl){}
}
