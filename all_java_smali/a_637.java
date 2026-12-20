package com.yandex.mobile.ads.instream.view;

import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class a {
    private final WeakReference<InstreamAdView> a;

    public a(InstreamAdView instreamAdView) {
        this.a = new WeakReference<>(instreamAdView);
    }

    public final InstreamAdView a() {
        return this.a.get();
    }
}
