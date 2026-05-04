package com.fang.zdty1;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;

public class BypassDetectors {
    //is open more
    public static void hook_2_9_7(ClassLoader classLoader) throws Throwable{
        XposedHelpers.findAndHookMethod("net.crigh.library.base.BaseActivity", classLoader, "isOpenMore", new XC_MethodHook() {
            @Override
            protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                super.beforeHookedMethod(param);
                param.setResult(false);
            }

        });
            //xposed
        XposedHelpers.findAndHookMethod("縰丒鰬湓篚爀槽蟡塱溹斠.熏燵婨左崘畱噛淜.櫼螉彬彆.阙蔬", classLoader, "嚀畱霠剰佨晳鷡孎俪藊肊", new XC_MethodHook() {
            @Override
            protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                super.beforeHookedMethod(param);
                param.setResult(false);
            }

        });

        //traced
        XposedHelpers.findAndHookMethod("縰丒鰬湓篚爀槽蟡塱溹斠.熏燵婨左崘畱噛淜.櫼螉彬彆.阙蔬", classLoader, "帐瘷", new XC_MethodHook() {
            @Override
            protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                super.beforeHookedMethod(param);
                param.setResult(false);
            }

        });
        //模拟定位
        XposedHelpers.findAndHookMethod("珂函筙.櫼螉彬彆.亏雄開邠煱嘂咔娡葘戭.阙蔬.伎险射筡蚓", classLoader, "徛礧", new XC_MethodHook() {
            @Override
            protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                super.beforeHookedMethod(param);
                param.setResult(false);
            }

        });
        //frida
        XposedHelpers.findAndHookMethod("珂函筙.櫼螉彬彆.亏雄開邠煱嘂咔娡葘戭.阙蔬.伎险射筡蚓", classLoader, "炢冋尶肜剿塳峵洷繑杚", int.class, new XC_MethodHook() {
            @Override
            protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                super.beforeHookedMethod(param);
                int arg = (int) param.args[0];
                if (arg == 27042 || arg == 27047) {
                    param.setResult(true);  //这俩返回true，其他不变
                }
            }

        });
    }


}
