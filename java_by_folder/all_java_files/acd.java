package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.model.MediaFile;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;
import com.yandex.mobile.ads.instream.view.InstreamAdControlsView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acd implements acg {
    private final aca a;
    private final ack b;
    private final com.yandex.mobile.ads.instream.player.ad.a d = new com.yandex.mobile.ads.instream.player.ad.a();
    private final acl c = new acl();

    public acd(Context context, com.yandex.mobile.ads.instream.a aVar, avo<MediaFile> avoVar) {
        this.a = new aca(aVar);
        this.b = new ack(context, aVar, this.a, avoVar);
    }

    @Override // com.yandex.mobile.ads.impl.acg
    public final void a(InstreamAdView instreamAdView) {
        InstreamAdControlsView instreamAdControlsViewA = com.yandex.mobile.ads.instream.player.ad.a.a(instreamAdView);
        if (instreamAdControlsViewA != null) {
            instreamAdView.removeView(instreamAdControlsViewA);
        }
        com.yandex.mobile.ads.instream.player.ad.a.a(instreamAdView, null);
    }

    @Override // com.yandex.mobile.ads.impl.acg
    public final void a(InstreamAdView instreamAdView, afe afeVar) {
        InstreamAdControlsView instreamAdControlsViewA = acl.a(instreamAdView.getContext(), instreamAdView);
        if (instreamAdControlsViewA != null) {
            this.b.a(instreamAdControlsViewA, afeVar);
            instreamAdView.addView(instreamAdControlsViewA);
        }
        com.yandex.mobile.ads.instream.player.ad.a.a(instreamAdView, instreamAdControlsViewA);
        this.a.a(afeVar.a());
    }
}
