package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class akl implements eq {
    private final WeakReference<Context> a;
    private final hg b;
    private final ResultReceiver c;

    public akl(Context context, hg hgVar, ResultReceiver resultReceiver) {
        this.a = new WeakReference<>(context);
        this.b = hgVar;
        this.c = resultReceiver;
    }

    @Override // com.yandex.mobile.ads.impl.eq
    public final void a(dc dcVar, String str) {
        o.a(this.a.get(), dcVar, str, this.c, this.b.g());
    }
}
