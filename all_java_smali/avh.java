package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.impl.avq;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class avh<T extends avq> {
    private final avj<T> a;
    private final avu b;
    private final avn c;
    private final T d;

    public avh(Context context, avj<T> avjVar, avl avlVar, avo<T> avoVar, avx avxVar, avi<T> aviVar) {
        this.a = avjVar;
        this.d = (T) avoVar.c();
        avu avuVarA = new avs(avjVar, avlVar, new awa(avoVar, avxVar)).a(context);
        this.b = avuVarA;
        this.c = new avn(context, avoVar, this.a, avuVarA, aviVar);
    }

    public final void a() {
        this.a.a(this.c);
        this.a.a(this.d);
    }

    public final void b() {
        this.a.a();
    }

    public final void c() {
        this.b.b();
        this.a.b();
    }

    public final void d() {
        this.a.c();
    }
}
