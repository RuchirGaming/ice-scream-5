package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.models.vmap.AdBreak;
import com.yandex.mobile.ads.video.tracking.Tracker;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afn {
    private final AdBreak a;
    private final Tracker b;

    public afn(Context context, AdBreak adBreak) {
        this.a = adBreak;
        this.b = new Tracker(context);
    }

    public final void a() {
        this.b.trackAdBreakEvent(this.a, Tracker.Events.AD_BREAK_START);
    }

    public final void b() {
        this.b.trackAdBreakEvent(this.a, Tracker.Events.AD_BREAK_END);
    }

    public final void c() {
        this.b.trackAdBreakEvent(this.a, "error");
    }
}
