package com.rikkeipay.service;
import com.rikkeipay.config.LangfuseConfig.LangfuseTelemetryClient;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class TransferService {
 private final LangfuseTelemetryClient client;
 public TransferService(LangfuseTelemetryClient client){this.client=client;}

 public TransferTelemetry processTransfer(
   String userId,String sessionId,String userName,String toAccount,double amount){
  String safeUser=PiiMasker.maskName(userName);
  String safeAccount=PiiMasker.maskAccount(toAccount);
  String maskedInput="User "+safeUser+" chuyển tiền tới "+safeAccount+" amount="+amount;

  // Replace this adapter call with the exact Langfuse SDK trace API used by the course.
  return new TransferTelemetry(UUID.randomUUID().toString(),"bank-transfer",
      userId,sessionId,maskedInput,"Transfer processed");
 }

 public record TransferTelemetry(String traceId,String traceName,String userId,
                                 String sessionId,String maskedInput,String output){}
}
