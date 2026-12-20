package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yr implements xw {
    protected yr() {
    }

    @Override // com.yandex.mobile.ads.impl.xw
    public final long a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.yandex.mobile.ads.impl.xw
    public final long b() {
        return SystemClock.uptimeMillis();
    }

    @Override // com.yandex.mobile.ads.impl.xw
    public final yd a(Looper looper, Handler.Callback callback) {
        return new ys(new Handler(looper, callback));
    }
}
