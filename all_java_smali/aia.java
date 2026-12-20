package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.FrameLayout;
import com.yandex.mobile.ads.nativeads.MediaView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aia {
    private final aa<?> a;
    private final apa b = new apa();
    private final aqq c = new aqq();
    private final aid d = new aid();

    public aia(aa<?> aaVar) {
        this.a = aaVar;
    }

    public final aih a(MediaView mediaView, hg hgVar) {
        Context context = mediaView.getContext();
        apk apkVarB = new apk.a().a().b();
        aqo aqoVarA = this.c.a(context, apkVarB);
        mediaView.removeAllViews();
        mediaView.addView(aqoVarA, new FrameLayout.LayoutParams(-1, -1));
        return new air(mediaView, new aim(aqoVarA, apkVarB, hgVar, this.a));
    }
}
