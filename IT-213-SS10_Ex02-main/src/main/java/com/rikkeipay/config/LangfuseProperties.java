package com.rikkeipay.config;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix="langfuse")
public class LangfuseProperties {
 private String publicKey;
 private String secretKey;
 private String baseUrl="https://cloud.langfuse.com";
 public String getPublicKey(){return publicKey;}
 public void setPublicKey(String v){publicKey=v;}
 public String getSecretKey(){return secretKey;}
 public void setSecretKey(String v){secretKey=v;}
 public String getBaseUrl(){return baseUrl;}
 public void setBaseUrl(String v){baseUrl=v;}
}
