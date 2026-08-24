package com.rikkeipay;
import com.rikkeipay.config.LangfuseProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(LangfuseProperties.class)
public class RikkeiPayApplication {
 public static void main(String[] args){SpringApplication.run(RikkeiPayApplication.class,args);}
}
