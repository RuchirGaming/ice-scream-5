package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.models.ad.Creative;
import com.yandex.mobile.ads.video.tracking.Tracker;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class avv implements awd {
    private final Creative a;
    private final Tracker b;
    private boolean c;

    avv(Context context, avo avoVar) {
        this.a = avoVar.a();
        this.b = new Tracker(context);
    }

    @Override // com.yandex.mobile.ads.impl.awd
    public final void a(boolean z) {
        if (this.c || !z) {
            return;
        }
        this.c = true;
        this.b.trackCreativeEvent(this.a, Tracker.Events.CREATIVE_VIEW);
    }
}
