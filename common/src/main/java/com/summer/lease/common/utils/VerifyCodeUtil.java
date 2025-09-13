package com.summer.lease.common.utils;

import java.util.Random;

public class VerifyCodeUtil {

    public static String getRandomCode(Integer lenth) {
        StringBuffer sb = new StringBuffer();
        Random random = new Random();
        for (int i = 0; i < lenth; i++) {
            int number = random.nextInt(10);
            sb.append(number);
        }
        return sb.toString();
    }
}
