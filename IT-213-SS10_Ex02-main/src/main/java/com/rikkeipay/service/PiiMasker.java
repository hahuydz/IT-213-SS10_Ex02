package com.rikkeipay.service;
public final class PiiMasker {
 private PiiMasker(){}
 public static String maskAccount(String v){
  if(v==null||v.length()<=4)return "****";
  return "*".repeat(v.length()-4)+v.substring(v.length()-4);
 }
 public static String maskName(String v){
  if(v==null||v.isBlank())return "***";
  v=v.trim();
  if(v.length()<=2)return v.charAt(0)+"*";
  return v.charAt(0)+"*".repeat(v.length()-2)+v.charAt(v.length()-1);
 }
}
