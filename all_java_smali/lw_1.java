package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class lw {
    private final PowerManager a;
    private PowerManager.WakeLock b;
    private boolean c;
    private boolean d;

    public lw(Context context) {
        this.a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    public final void a(boolean z) {
        this.d = z;
        PowerManager.WakeLock wakeLock = this.b;
        if (wakeLock != null) {
            if (this.c && z) {
                wakeLock.acquire();
            } else {
                this.b.release();
            }
        }
    }
}
