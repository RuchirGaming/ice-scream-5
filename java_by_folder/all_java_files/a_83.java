package com.bytedance.sdk.openadsdk.core.g;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import com.bytedance.sdk.openadsdk.utils.q;

/* JADX INFO: compiled from: MIUIPermissionUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a {
    private static final String a = a.class.getSimpleName();

    public static boolean a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 19) {
            return b(context, str);
        }
        return c(context, str);
    }

    private static boolean b(Context context, String str) {
        q.e(a, "checkPermissinKITKATNew，permission：" + str);
        boolean z = true;
        try {
            str.hashCode();
            String lowerCase = str.replaceFirst("android.permission.", "android:").toLowerCase();
            int iCheckOp = ((AppOpsManager) context.getSystemService("appops")).checkOp(lowerCase, Binder.getCallingUid(), context.getPackageName());
            q.e(a, "checkPermissinKITKATNew，locationOp,permission：" + iCheckOp + "," + lowerCase);
            if (iCheckOp == 0) {
                return true;
            }
            z = false;
            q.e(a, "checkPermissinKITKATNew，false,permission：" + lowerCase);
            return false;
        } catch (Exception e) {
            q.e(a, "If there is an error in the permission check, it returns true by default, and the exception code is: " + e);
            return z;
        }
    }

    private static boolean c(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
