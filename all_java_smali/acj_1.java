package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import com.yandex.mobile.ads.video.models.ad.Creative;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acj implements View.OnClickListener {
    private final abz a;

    public acj(Context context, Creative creative) {
        this.a = new abz(context, creative);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a.a(view.getContext());
    }
}
