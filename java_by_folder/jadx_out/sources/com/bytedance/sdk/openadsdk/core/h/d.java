package com.bytedance.sdk.openadsdk.core.h;

import android.util.Log;
import com.bytedance.sdk.openadsdk.core.n;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: SdkSwitch.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class d {
    private static AtomicInteger a = new AtomicInteger(1);

    public static boolean a() {
        return a.get() == 1;
    }

    protected static void a(int i) {
        boolean z = true;
        if (i == 1 || i == 2) {
            try {
                if (a.get() != i) {
                    try {
                        a.set(i);
                    } catch (Throwable th) {
                        th = th;
                        th.printStackTrace();
                    }
                } else {
                    z = false;
                }
            } catch (Throwable th2) {
                th = th2;
                z = false;
            }
            if (z) {
                Log.e("SdkSwitch", "switch status changed: " + a());
                if (a()) {
                    n.b();
                    return;
                }
                try {
                    if (n.c() != null) {
                        n.c().b();
                    }
                    if (n.e() != null) {
                        n.e().b();
                    }
                    if (n.d() != null) {
                        n.d().b();
                    }
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
                try {
                    if (n.g() != null) {
                        n.g().b();
                    }
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                try {
                    if (n.i() != null) {
                        n.i().b();
                    }
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
            }
        }
    }
}
