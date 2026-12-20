package com.yandex.mobile.ads.impl;

import android.view.TextureView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqp {
    private final apq a;

    public aqp(apq apqVar) {
        this.a = apqVar;
    }

    public final void a(aqo aqoVar) {
        TextureView textureViewB = aqoVar.b();
        this.a.a(textureViewB);
        textureViewB.setVisibility(4);
        aqoVar.c().setVisibility(0);
        aqoVar.a().setVisibility(0);
    }

    public final void b(aqo aqoVar) {
        TextureView textureViewB = aqoVar.b();
        this.a.a((TextureView) null);
        textureViewB.setVisibility(8);
        aqoVar.c().setVisibility(8);
        aqoVar.a().setVisibility(8);
    }
}
