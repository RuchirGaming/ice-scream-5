package com.yandex.metrica.impl.ob;

import android.app.Activity;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1942wx implements Runnable {
    final /* synthetic */ List a;
    final /* synthetic */ Xw b;
    final /* synthetic */ Activity c;
    final /* synthetic */ C1812rx d;
    final /* synthetic */ C1654lw e;
    final /* synthetic */ boolean f;
    final /* synthetic */ C1968xx g;

    RunnableC1942wx(C1968xx c1968xx, List list, Xw xw, Activity activity, C1812rx c1812rx, C1654lw c1654lw, boolean z) {
        this.g = c1968xx;
        this.a = list;
        this.b = xw;
        this.c = activity;
        this.d = c1812rx;
        this.e = c1654lw;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Uw uwA;
        InterfaceC1863tw interfaceC1863twA = this.g.f.a(this.a, this.g.g, this.b);
        long jA = this.g.c.a();
        this.g.a(this.c, jA);
        try {
            uwA = this.g.d.a(this.c, this.d, this.e.c(), interfaceC1863twA, this.f);
        } catch (Throwable th) {
            this.g.a((List<InterfaceC1761px>) this.a, th, this.d);
            uwA = null;
        }
        Uw uw = uwA;
        if (uw != null) {
            this.g.a(this.a, uw, interfaceC1863twA.a(), this.c, this.b, this.e, jA);
        }
    }
}
