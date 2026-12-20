package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Qh {
    private final Gy a;
    private final Lh b;

    public interface a {
        void a();
    }

    public Qh(Gy gy, Lh lh) {
        this.a = gy;
        this.b = lh;
    }

    public void a(long j, a aVar) {
        this.a.a(new Ph(this, aVar), j);
    }

    public void a(long j, boolean z) {
        this.b.a(j, z);
    }

    public void a() {
        this.b.a();
    }
}
