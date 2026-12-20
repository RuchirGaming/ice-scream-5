package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import com.yandex.mobile.ads.instream.model.MediaFile;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acb implements acg {
    private final View.OnClickListener a;

    acb(Context context, avo<MediaFile> avoVar) {
        this.a = new acj(context, avoVar.a());
    }

    @Override // com.yandex.mobile.ads.impl.acg
    public final void a(InstreamAdView instreamAdView, afe afeVar) {
        instreamAdView.setOnClickListener(this.a);
    }

    @Override // com.yandex.mobile.ads.impl.acg
    public final void a(InstreamAdView instreamAdView) {
        instreamAdView.setOnClickListener(null);
        instreamAdView.setClickable(false);
    }
}
