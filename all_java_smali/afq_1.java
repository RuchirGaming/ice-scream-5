package com.yandex.mobile.ads.impl;

import android.view.View;
import com.yandex.mobile.ads.R;
import com.yandex.mobile.ads.instream.InstreamAdSkipInfo;
import com.yandex.mobile.ads.instream.model.MediaFile;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;
import com.yandex.mobile.ads.instream.view.InstreamAdControlsView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afq implements awc {
    private final com.yandex.mobile.ads.instream.player.ad.a a = new com.yandex.mobile.ads.instream.player.ad.a();
    private final com.yandex.mobile.ads.instream.view.b b;
    private final InstreamAdSkipInfo c;
    private boolean d;

    public afq(MediaFile mediaFile, com.yandex.mobile.ads.instream.view.b bVar) {
        this.c = mediaFile.getSkipInfo();
        this.b = bVar;
    }

    @Override // com.yandex.mobile.ads.impl.awc
    public final void a(long j, long j2) {
        InstreamAdControlsView instreamAdControlsViewA;
        if (this.d || !this.c.isSkippable() || j2 < this.c.getSkipOffset()) {
            return;
        }
        com.yandex.mobile.ads.instream.view.a aVarB = this.b.b();
        View viewFindViewById = null;
        InstreamAdView instreamAdViewA = aVarB != null ? aVarB.a() : null;
        if (instreamAdViewA != null && (instreamAdControlsViewA = com.yandex.mobile.ads.instream.player.ad.a.a(instreamAdViewA)) != null) {
            viewFindViewById = instreamAdControlsViewA.findViewById(R.id.instream_skip);
        }
        if (viewFindViewById != null) {
            this.d = true;
            viewFindViewById.setVisibility(0);
        }
    }
}
