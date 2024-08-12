package com.honeypot.util;

import lombok.extern.slf4j.Slf4j;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Slf4j
public class DateUtil {

  public static Date getBeforeTime(int num){
    Calendar beforeTime=Calendar.getInstance();
    beforeTime.add(Calendar.MINUTE,num);
    Date time = beforeTime.getTime();
    return time;
  }

  public static Long getIosEpochMilli(String date){
    try {
      DateTimeFormatter  sdf=DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
      //sdf.withZone(ZoneId.of("UTC"));
      LocalDateTime parse = LocalDateTime.parse(date, sdf);
      return parse.toInstant(ZoneOffset.of("+0")).toEpochMilli();
    } catch (Exception e) {
      log.error("e:{}",e);
    }
    return null;
  }

  public static Long getEpochMilli(){
    return LocalDateTime.now().toInstant(ZoneOffset.of("+0")).toEpochMilli();
  }

  public static Long getPlusSeconds(Long seconds){
    return LocalDateTime.now().plusSeconds(seconds).toInstant(ZoneOffset.of("+0")).toEpochMilli();
  }

  public static Long getTimeStampByString(String date){
    try {
      DateTimeFormatter  sdf=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
      LocalDateTime ldt = LocalDateTime.parse(date,sdf);
      return ldt.now().toInstant(ZoneOffset.of("+0")).toEpochMilli();
    } catch (Exception e) {
      return null;
    }
  }

  public static String getDay(){
   SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
    return sdf.format(new Date());
  }

  public static String  getMinusDay(int day){
    LocalDate localDate = LocalDate.now().minusDays(day);
    // 获取时间字符串如: 2021-03-01
    return localDate.toString();
  }
  public static List<String> getLatestMonth(int month){
    List<String> months = new ArrayList<>();
    String[] latest12Months = new String[month];
    Calendar cal = Calendar.getInstance();
    //要先+1,才能把本月的算进去
    cal.set(Calendar.MONTH, cal.get(Calendar.MONTH)+1);
    for(int i=0; i< month; i++){
      //逐次往前推1个月
      cal.set(Calendar.MONTH, cal.get(Calendar.MONTH)-1);
      latest12Months[month-1-i] = cal.get(Calendar.YEAR)+ "-" +fillZero(cal.get(Calendar.MONTH)+1 );
    }
    for (String s : latest12Months) {
      months.add(s);
    }
    return months;
  }
  public static String fillZero(int i){
    String month = "";
    if(i<10){
      month = "0" + i;
    }else{
      month = String.valueOf(i);
    }
    return month;
  }

  // 日转时间戳
  public static Long dayToTimeStamp(String date) {
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
    long timeStamp = 0;
    try {
      timeStamp = simpleDateFormat.parse(date).getTime();
    } catch (Exception e) {
      log.error("日期转换时间戳异常", e);
    }
    return timeStamp;
  }

  public static Long secondToTimeStamp(String date) {
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    long timeStamp = 0;
    try {
      timeStamp = simpleDateFormat.parse(date).getTime();
    } catch (Exception e) {
      log.error("秒转换时间戳异常", e);
    }
    return timeStamp;
  }

  // 时间戳转日
  public String timeStampToDay(Long timeStamp) {
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
    String date = simpleDateFormat.format(new Date(Long.parseLong(String.valueOf(timeStamp))));
    return date;
  }
}
