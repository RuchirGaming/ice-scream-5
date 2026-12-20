package com.bytedance.sdk.openadsdk.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: InitChecker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class m {
    /* JADX WARN: Code duplicated, block: B:40:0x00b1 A[Catch: all -> 0x00d8, TRY_LEAVE, TryCatch #3 {all -> 0x00d8, blocks: (B:37:0x00a9, B:40:0x00b1), top: B:53:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0  */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x00b1, please report this as an issue */
    public static void a() {
        Context contextA = com.bytedance.sdk.openadsdk.core.n.a();
        if (contextA != null && q.c()) {
            q.e("TTAdSdk-InitChecker", "Current process name：" + b(contextA));
            q.e("TTAdSdk-InitChecker", "The pangolin sdk access, the environment is debug, the initial configuration detection starts");
            String packageName = contextA.getPackageName();
            int i = contextA.getApplicationInfo().targetSdkVersion;
            PackageManager packageManager = contextA.getPackageManager();
            a(contextA);
            boolean z = false;
            boolean z2 = true;
            try {
                String[] strArr = packageManager.getPackageInfo(packageName, 4096).requestedPermissions;
                if (strArr != null && strArr.length > 0) {
                    List<String> listB = b();
                    for (String str : strArr) {
                        if (str != null) {
                            listB.remove(str);
                        }
                    }
                    if (listB.isEmpty()) {
                        q.e("TTAdSdk-InitChecker", "AndroidManifest.xml permissions configuration is normal");
                    } else {
                        Iterator<String> it = listB.iterator();
                        while (it.hasNext()) {
                            try {
                                try {
                                    q.e("TTAdSdk-InitChecker", "    May be missing permissions：" + it.next() + "，Please refer to the access documentation");
                                    z2 = false;
                                } catch (Throwable th) {
                                    th = th;
                                    q.c("TTAdSdk-InitChecker", "The usage-permission configuration error in AndroidManifest.xml, please refer to the access documentation", th);
                                    z2 = z;
                                    if (Build.VERSION.SDK_INT >= 23) {
                                        q.e("TTAdSdk-InitChecker", "No adaptation required for dynamic permissions：target=" + i + "&phone=" + Build.VERSION.SDK_INT + ", require=23");
                                    } else {
                                        q.e("TTAdSdk-InitChecker", "No adaptation required for dynamic permissions：target=" + i + "&phone=" + Build.VERSION.SDK_INT + ", require=23");
                                    }
                                    if (!z2) {
                                        q.e("TTAdSdk-InitChecker", "You have not configured permission, please refer to the access documentation, otherwise it will affect the conversion");
                                    }
                                    q.e("TTAdSdk-InitChecker", "End of pangolin sdk initial configuration test");
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z = z2;
                            }
                        }
                    }
                } else {
                    q.e("TTAdSdk-InitChecker", "The uses-permission configuration in AndroidManifest.xml is missing, please refer to the access documentation");
                }
            } catch (Throwable th3) {
                th = th3;
                z = true;
            }
            try {
                if (Build.VERSION.SDK_INT >= 23 || i < 23) {
                    q.e("TTAdSdk-InitChecker", "No adaptation required for dynamic permissions：target=" + i + "&phone=" + Build.VERSION.SDK_INT + ", require=23");
                }
            } catch (Throwable th4) {
                q.c("TTAdSdk-InitChecker", "The dynamic permission is abnormal. Please check and read the access document in detail： ", th4);
            }
            if (!z2) {
                q.e("TTAdSdk-InitChecker", "You have not configured permission, please refer to the access documentation, otherwise it will affect the conversion");
            }
            q.e("TTAdSdk-InitChecker", "End of pangolin sdk initial configuration test");
        }
    }

    private static String b(Context context) {
        try {
            int iMyPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                return "unknown";
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    private static List<String> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        arrayList.add("android.permission.WAKE_LOCK");
        return arrayList;
    }

    public static boolean a(Context context) {
        q.e("TTAdSdk-InitChecker", "Start to check if TTMultiProvider and FileProvider are registered in AndroidManifest");
        boolean z = false;
        if (context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        List<ProviderInfo> listQueryContentProviders = context.getPackageManager().queryContentProviders(context.getApplicationInfo().processName, context.getApplicationInfo().uid, 131072);
        if (listQueryContentProviders == null || listQueryContentProviders.size() == 0) {
            q.e("TTAdSdk-InitChecker", "TTMultiProvider isTTMultiProviderRegistered pInfos == null or pInfos.size() == 0");
            return false;
        }
        boolean z2 = false;
        for (ProviderInfo providerInfo : listQueryContentProviders) {
            if ("com.bytedance.sdk.openadsdk.multipro.TTMultiProvider".equals(providerInfo.name)) {
                String str = packageName + ".TTMultiProvider";
                if (TextUtils.isEmpty(str) || !str.equals(providerInfo.authority)) {
                    q.e("TTAdSdk-InitChecker", "TTMultiProvider configuration exception in AndroidManifest.xml: android: authorities, please refer to the access documentation");
                    z = true;
                } else {
                    q.e("TTAdSdk-InitChecker", "TTMultiProvider configuration in AndroidManifest.xml is normal");
                    z = true;
                    z2 = true;
                }
            }
        }
        if (!z) {
            q.e("TTAdSdk-InitChecker", "You have not configured TTMultiProvider, please refer to the access documentation, otherwise it will affect the conversion");
        }
        q.e("TTAdSdk-InitChecker", "End the check of whether TTMultiProvider and FileProvider are registered in AndroidManifest");
        return z2;
    }
}
