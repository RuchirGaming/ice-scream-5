package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.models.ad.Creative;
import com.yandex.mobile.ads.video.tracking.Tracker;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class avm {
    private final Creative a;
    private final Tracker b;

    public avm(Context context, avo avoVar) {
        this.a = avoVar.a();
        this.b = new Tracker(context);
    }

    public final void a() {
        this.b.trackCreativeEvent(this.a, "start");
    }

    public final void b() {
        this.b.trackCreativeEvent(this.a, Tracker.Events.CREATIVE_PAUSE);
    }

    public final void c() {
        this.b.trackCreativeEvent(this.a, Tracker.Events.CREATIVE_RESUME);
    }

    public final void d() {
        this.b.trackCreativeEvent(this.a, "complete");
    }

    public final void e() {
        this.b.trackCreativeEvent(this.a, Tracker.Events.CREATIVE_SKIP);
    }
}
