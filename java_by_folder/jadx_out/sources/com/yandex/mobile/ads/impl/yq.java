package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yq implements yg {
    private final xw a;
    private boolean b;
    private long c;
    private long d;
    private lm e = lm.a;

    public yq(xw xwVar) {
        this.a = xwVar;
    }

    public final void a() {
        if (this.b) {
            return;
        }
        this.d = this.a.a();
        this.b = true;
    }

    public final void b() {
        if (this.b) {
            a(c_());
            this.b = false;
        }
    }

    public final void a(long j) {
        this.c = j;
        if (this.b) {
            this.d = this.a.a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.yg
    public final long c_() {
        long jA;
        long j = this.c;
        if (!this.b) {
            return j;
        }
        long jA2 = this.a.a() - this.d;
        if (this.e.b == 1.0f) {
            jA = kv.b(jA2);
        } else {
            jA = this.e.a(jA2);
        }
        return j + jA;
    }

    @Override // com.yandex.mobile.ads.impl.yg
    public final void a(lm lmVar) {
        if (this.b) {
            a(c_());
        }
        this.e = lmVar;
    }

    @Override // com.yandex.mobile.ads.impl.yg
    public final lm d() {
        return this.e;
    }
}
