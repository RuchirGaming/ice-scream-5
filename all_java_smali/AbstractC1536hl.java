package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1536hl<T> implements InterfaceC1509gl<T> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1509gl
    public Tj<T> a(Context context) {
        return a(context, c(context));
    }

    protected abstract Tj<T> a(Context context, Mi mi);

    @Override // com.yandex.metrica.impl.ob.InterfaceC1509gl
    public Tj<T> b(Context context) {
        return a(context, d(context));
    }

    protected abstract Mi c(Context context);

    protected abstract Mi d(Context context);
}
