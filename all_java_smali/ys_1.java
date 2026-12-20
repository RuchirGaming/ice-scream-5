package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ys implements yd {
    private final Handler a;

    public ys(Handler handler) {
        this.a = handler;
    }

    @Override // com.yandex.mobile.ads.impl.yd
    public final Looper a() {
        return this.a.getLooper();
    }

    @Override // com.yandex.mobile.ads.impl.yd
    public final Message a(int i, Object obj) {
        return this.a.obtainMessage(i, obj);
    }

    @Override // com.yandex.mobile.ads.impl.yd
    public final Message a(int i) {
        return this.a.obtainMessage(1, i, 0);
    }

    @Override // com.yandex.mobile.ads.impl.yd
    public final Message a(int i, int i2, int i3, Object obj) {
        return this.a.obtainMessage(i, i2, i3, obj);
    }

    @Override // com.yandex.mobile.ads.impl.yd
    public final boolean b(int i) {
        return this.a.sendEmptyMessage(i);
    }

    @Override // com.yandex.mobile.ads.impl.yd
    public final boolean a(long j) {
        return this.a.sendEmptyMessageAtTime(2, j);
    }

    @Override // com.yandex.mobile.ads.impl.yd
    public final void b() {
        this.a.removeMessages(2);
    }
}
