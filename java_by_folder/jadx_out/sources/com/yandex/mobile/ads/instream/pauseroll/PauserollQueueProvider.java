package com.yandex.mobile.ads.instream.pauseroll;

import android.content.Context;
import com.yandex.mobile.ads.impl.adk;
import com.yandex.mobile.ads.impl.adl;
import com.yandex.mobile.ads.impl.adq;
import com.yandex.mobile.ads.instream.InstreamAd;
import com.yandex.mobile.ads.instream.InstreamAdBreakQueue;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class PauserollQueueProvider {
    private final adq<Pauseroll> a;
    private final adk<Pauseroll> b = new adl();

    public PauserollQueueProvider(Context context, InstreamAd instreamAd) {
        this.a = new adq<>(context, instreamAd);
    }

    public InstreamAdBreakQueue<Pauseroll> getQueue() {
        return this.a.a(this.b, "pauseroll");
    }
}
