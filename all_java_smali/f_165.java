package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.IListenerManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: CommonDialogHelper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class f {
    private static final Map<String, a> a = Collections.synchronizedMap(new HashMap());
    private static IListenerManager b;

    /* JADX INFO: compiled from: CommonDialogHelper.java */
    public interface a {
        void a();

        void b();

        void c();
    }

    public static void a(String str) {
        a(str, 1);
    }

    public static void b(String str) {
        a(str, 2);
    }

    public static void c(String str) {
        a(str, 3);
    }

    public static a d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return a.remove(str);
    }

    private static void a(final String str, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.f.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        f.b().broadcastDialogListener(str, i);
                    } catch (Throwable unused) {
                    }
                }
            }).start();
            return;
        }
        a aVarD = d(str);
        if (aVarD == null) {
            return;
        }
        if (i == 1) {
            aVarD.a();
            return;
        }
        if (i == 2) {
            aVarD.b();
        } else if (i == 3) {
            aVarD.c();
        } else {
            aVarD.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IListenerManager b() {
        if (b == null) {
            b = com.bytedance.sdk.openadsdk.multipro.aidl.a.b.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(com.bytedance.sdk.openadsdk.core.n.a()).a(2));
        }
        return b;
    }
}
