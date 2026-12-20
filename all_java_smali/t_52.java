package com.tapjoy.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class t {
    private static Handler a;

    public static synchronized Handler a() {
        if (a == null) {
            a = new Handler(Looper.getMainLooper());
        }
        return a;
    }

    public static av a(final Handler handler) {
        return new av() { // from class: com.tapjoy.internal.t.1
            @Override // com.tapjoy.internal.av
            public final boolean a(Runnable runnable) {
                return handler.post(runnable);
            }
        };
    }
}
