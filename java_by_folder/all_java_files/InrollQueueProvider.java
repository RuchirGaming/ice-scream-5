package com.yandex.mobile.ads.instream.inroll;

import android.content.Context;
import com.yandex.mobile.ads.impl.adj;
import com.yandex.mobile.ads.impl.adk;
import com.yandex.mobile.ads.impl.adq;
import com.yandex.mobile.ads.instream.InstreamAd;
import com.yandex.mobile.ads.instream.InstreamAdBreakQueue;
import com.yandex.mobile.ads.instream.InstreamAdBreakType;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class InrollQueueProvider {
    private final adq<Inroll> a;
    private final adk<Inroll> b = new adj();

    public InrollQueueProvider(Context context, InstreamAd instreamAd) {
        this.a = new adq<>(context, instreamAd);
    }

    public InstreamAdBreakQueue<Inroll> getQueue() {
        return this.a.a(this.b, InstreamAdBreakType.INROLL);
    }
}
