package com.yandex.mobile.ads.impl;

import android.view.View;
import com.yandex.mobile.ads.instream.view.InstreamMuteView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acn implements View.OnClickListener {
    private final aca a;
    private final InstreamMuteView b;

    public acn(aca acaVar, InstreamMuteView instreamMuteView) {
        this.a = acaVar;
        this.b = instreamMuteView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z = !this.b.a();
        this.b.setMuted(z);
        this.a.a(z);
    }
}
