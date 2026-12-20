package com.yandex.mobile.ads.impl;

import android.widget.ProgressBar;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;
import com.yandex.mobile.ads.instream.view.InstreamAdControlsView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afp implements awc {
    private final com.yandex.mobile.ads.instream.view.b a;
    private final com.yandex.mobile.ads.instream.player.ad.a b = new com.yandex.mobile.ads.instream.player.ad.a();
    private final acp c = new acp();

    public afp(com.yandex.mobile.ads.instream.view.b bVar) {
        this.a = bVar;
    }

    @Override // com.yandex.mobile.ads.impl.awc
    public final void a(long j, long j2) {
        InstreamAdControlsView instreamAdControlsViewA;
        com.yandex.mobile.ads.instream.view.a aVarB = this.a.b();
        ProgressBar progressBarB = null;
        InstreamAdView instreamAdViewA = aVarB != null ? aVarB.a() : null;
        if (instreamAdViewA != null && (instreamAdControlsViewA = com.yandex.mobile.ads.instream.player.ad.a.a(instreamAdViewA)) != null) {
            progressBarB = instreamAdControlsViewA.b();
        }
        if (progressBarB != null) {
            progressBarB.setProgress(Math.round((j2 / j) * progressBarB.getMax()));
        }
    }
}
