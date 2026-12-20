package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;
import com.yandex.mobile.ads.video.models.ad.Creative;
import com.yandex.mobile.ads.video.tracking.Tracker;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class abz {
    private final Creative a;
    private final Tracker b;
    private final afs c;

    public abz(Context context, Creative creative) {
        this.a = creative;
        this.b = new Tracker(context);
        this.c = new afs(context, this.a);
    }

    public final void a(Context context) {
        this.b.trackCreativeEvent(this.a, Tracker.Events.CREATIVE_CLICK_TRACKING);
        String clickThroughUrl = this.a.getClickThroughUrl();
        if (TextUtils.isEmpty(clickThroughUrl) || !fm.a(context, clickThroughUrl, false)) {
            return;
        }
        this.c.a();
    }
}
