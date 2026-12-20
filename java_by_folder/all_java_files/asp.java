package com.yandex.mobile.ads.impl;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class asp<T> extends arm<T> {
    private static final int a = (int) TimeUnit.SECONDS.toMillis(10);
    private final a<T> b;

    public interface a<T> extends aro.a, aro.b<T> {
    }

    public asp(int i, String str, a<T> aVar) {
        super(i, str, aVar);
        l();
        a((arq) new arh(a, 0, 1.0f));
        this.b = aVar;
    }

    @Override // com.yandex.mobile.ads.impl.arm
    protected final void b(T t) {
        a<T> aVar = this.b;
        if (aVar != null) {
            aVar.a(t);
        }
    }
}
