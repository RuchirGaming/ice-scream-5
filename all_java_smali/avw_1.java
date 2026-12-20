package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.SystemClock;
import com.yandex.mobile.ads.video.tracking.Tracker;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class avw implements awd {
    private final avo a;
    private final Tracker b;
    private Long c;
    private boolean d;

    public avw(Context context, avo avoVar) {
        this.a = avoVar;
        this.b = new Tracker(context);
    }

    @Override // com.yandex.mobile.ads.impl.awd
    public final void a(boolean z) {
        if (this.d) {
            return;
        }
        if (!z) {
            this.c = null;
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = this.c;
        if (l == null) {
            this.c = Long.valueOf(jElapsedRealtime);
        } else if (jElapsedRealtime - l.longValue() >= 2000) {
            this.d = true;
            this.b.trackAdEvent(this.a.b(), "impression");
        }
    }
}
