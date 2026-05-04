package com.fang.zdty1;


import android.content.Context;


import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class Hook implements IXposedHookLoadPackage {
    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable {
    if(loadPackageParam.packageName.equals("net.crigh.mysport")){
        dingXiangAttach(loadPackageParam);
    }
    }
    public static  void dingXiangAttach(XC_LoadPackage.LoadPackageParam loadPackageParam) throws Throwable{
        try{
            XposedHelpers.findAndHookMethod("com.security.shell.V5App", loadPackageParam.classLoader, "_attachBaseContext", Context.class,
                    new XC_MethodHook() {
                        @Override
                        protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                            super.afterHookedMethod(param);
                            super.afterHookedMethod(param);
                            Context context = (Context) param.args[0];
                            String version = AppInfo.getAppVersionCode(context);
                            ClassLoader classLoader = context.getClassLoader();
                            XposedBridge.log("CGSportsBypass: Got Application Version Code: " + version);
                            startHook(classLoader, version);
                        }
                    });
        } catch (XposedHelpers.ClassNotFoundError | NoSuchMethodError e2) {
            XposedBridge.log("CGSportsBypass: Failed to hook both AppStub1 and V5App: " + e2.getMessage());
        }
    }
    public static void startHook(ClassLoader classLoader, String version) throws Throwable {
        switch (version){
            case "2.9.7":
                BypassDetectors.hook_2_9_7(classLoader);
                DeviceFake.hook_2_9_7(classLoader);
                break;
            default:
                XposedBridge.log("MYSportsBypass: Not Supporting Your Version Now... ");
                break;
        }
    }
}
