package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.IListenerManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: CommonPermissionUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class g {
    private static final Map<String, a> a = Collections.synchronizedMap(new HashMap());
    private static IListenerManager b;

    /* JADX INFO: compiled from: CommonPermissionUtils.java */
    public interface a {
        void a();

        void a(String str);
    }

    public static void a(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.g.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        q.b("MultiProcess", "handleYes-1，key=" + str);
                        g.b().broadcastPermissionListener(str, null);
                    } catch (Throwable unused) {
                    }
                }
            }).start();
            return;
        }
        a aVarB = b(str);
        if (aVarB == null) {
            return;
        }
        aVarB.a();
    }

    public static void a(final String str, final String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.g.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        q.b("MultiProcess", "handleNo-1，key=" + str + "，permission=" + str2);
                        g.b().broadcastPermissionListener(str, str2);
                    } catch (Throwable unused) {
                    }
                }
            }).start();
            return;
        }
        a aVarB = b(str);
        if (aVarB == null) {
            return;
        }
        aVarB.a(str2);
    }

    private static a b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return a.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IListenerManager b() {
        if (b == null) {
            b = com.bytedance.sdk.openadsdk.multipro.aidl.a.c.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(com.bytedance.sdk.openadsdk.core.n.a()).a(4));
        }
        return b;
    }
}
