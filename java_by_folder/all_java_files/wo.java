package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class wo implements wi.a {
    private final Context a;
    private final wz b;
    private final wi.a c;

    public wo(Context context, String str) {
        this(context, str, (byte) 0);
    }

    private wo(Context context, String str, byte b) {
        this(context, new wq(str));
    }

    private wo(Context context, wi.a aVar) {
        this.a = context.getApplicationContext();
        this.b = null;
        this.c = aVar;
    }

    @Override // com.yandex.mobile.ads.impl.wi.a
    public final /* synthetic */ wi a() {
        wn wnVar = new wn(this.a, this.c.a());
        wz wzVar = this.b;
        if (wzVar != null) {
            wnVar.a(wzVar);
        }
        return wnVar;
    }
}
