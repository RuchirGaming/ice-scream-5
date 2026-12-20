package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.yandex.mobile.ads.video.models.ad.Creative;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acc {
    private final Creative a;
    private final View.OnClickListener b;

    public acc(Context context, Creative creative) {
        this.a = creative;
        this.b = new acj(context, creative);
    }

    public final void a(View view) {
        if (!TextUtils.isEmpty(this.a.getClickThroughUrl())) {
            view.setOnClickListener(this.b);
        } else {
            view.setVisibility(8);
        }
    }
}
