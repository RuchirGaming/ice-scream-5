package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ep implements eq {
    private final WeakReference<Context> a;
    private final ResultReceiver b;
    private final boolean c;

    public ep(Context context, boolean z, ResultReceiver resultReceiver) {
        this.a = new WeakReference<>(context);
        this.c = z;
        this.b = resultReceiver;
    }

    @Override // com.yandex.mobile.ads.impl.eq
    public final void a(dc dcVar, String str) {
        o.a(this.a.get(), dcVar, str, this.b, this.c);
    }
}
