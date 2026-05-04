package com.fang.zdty1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;

import java.util.Random;
import java.util.UUID;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;

public class DeviceFake {
    private static String genAndroidId() {
        return UUID.randomUUID().toString().replaceAll("-", "").substring(0, 16);
    }

    // 方法1：使用固定的合法 TAC（不需要 Context）
    private static String genImei() {
        String realTac = "352086";  // 固定的合法 TAC
        String randomPart = generateRandomNumeric(9);
        String imei14 = realTac + randomPart;
        int checkDigit = calculateLuhnCheckDigit(imei14);
        return imei14 + checkDigit;
    }
    // 生成指定位数的随机数字串
    private static String generateRandomNumeric(int length) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    // 计算 Luhn 校验位（标准 IMEI 算法）
    private static int calculateLuhnCheckDigit(String imeiWithoutCheck) {
        int sum = 0;
        boolean isDouble = true;  // IMEI 从右向左，第一个数字（个位）不翻倍

        // 从右向左遍历
        for (int i = imeiWithoutCheck.length() - 1; i >= 0; i--) {
            int digit = imeiWithoutCheck.charAt(i) - '0';
            if (isDouble) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }
            sum += digit;
            isDouble = !isDouble;
        }

        int checkDigit = (10 - (sum % 10)) % 10;
        return checkDigit;
    }

    static String android_id = genAndroidId();
    static String imei = genImei();
    public static void hook_2_9_7 (ClassLoader classLoader) throws Throwable {
        XposedHelpers.findAndHookMethod("珂函筙.櫼螉彬彆.亏雄開邠煱嘂咔娡葘戭.阙蔬.熏燵婨左崘畱噛淜", classLoader, "粡掰镖烟稍醏生髣", new XC_MethodHook() {
            @Override
            protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                super.beforeHookedMethod(param);
                param.setResult(android_id);
            }

        });
        XposedHelpers.findAndHookMethod("珂函筙.櫼螉彬彆.亏雄開邠煱嘂咔娡葘戭.阙蔬.熏燵婨左崘畱噛淜", classLoader, "欜皧抾藃蓊帾鲃嗟峹鮧", new XC_MethodHook() {
            @Override
            protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                super.beforeHookedMethod(param);
                param.setResult(imei);
            }

        });

    }

}
