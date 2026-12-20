package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.view.InstreamMuteView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aco {
    private final aca a;

    public aco(aca acaVar) {
        this.a = acaVar;
    }

    public final void a(InstreamMuteView instreamMuteView, afe afeVar) {
        instreamMuteView.setOnClickListener(new acn(this.a, instreamMuteView));
        instreamMuteView.setMuted(afeVar.a());
    }
}
