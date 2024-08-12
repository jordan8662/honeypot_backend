package com.honeypot.util;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

public class MathUtil {

    public static BigDecimal median(List<BigDecimal> list) {
        // 先排序
        Collections.sort(list);
        // 如果是偶数，则为中间两个数的和除以2
        if (list.size() % 2 == 0) {
            BigDecimal pre = list.get(list.size() / 2 - 1);
            BigDecimal cur = list.get(list.size() / 2);
            return pre.add(cur).divide(BigDecimal.valueOf(2), 8, BigDecimal.ROUND_HALF_UP);
        } else {
            return list.get(list.size() / 2);
        }
    }

    public static BigDecimal rate(BigDecimal begin, BigDecimal end) {
        if (end==null||end.doubleValue()==0){
            return BigDecimal.ZERO;
        }
        if(begin==null||begin.doubleValue()==0){
            return BigDecimal.ZERO;
        }
        return begin.subtract(end).divide(end, 8, BigDecimal.ROUND_HALF_UP);
    }

    public static BigDecimal proportion(BigDecimal first, BigDecimal second) {
        if (second==null||second.doubleValue()==0){
            return BigDecimal.ZERO;
        }
        return first.divide(second, 8, BigDecimal.ROUND_HALF_UP);
    }

    public static String subtractByString(String begin, String end){
        if(begin == null){
            begin = "0";
        }
        if(end == null){
            end = "0";
        }
        return new BigDecimal(begin).subtract(new BigDecimal(end)).toPlainString();
    }

    public static String addByString(String begin, String end){
        if(begin == null){
            begin = "0";
        }
        if(end == null){
            end = "0";
        }
        return new BigDecimal(begin).add(new BigDecimal(end)).toPlainString();
    }
}