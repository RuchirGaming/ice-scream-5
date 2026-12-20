package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class kx implements yg {
    private final yq a;
    private final a b;
    private lp c;
    private yg d;
    private boolean e = true;
    private boolean f;

    public interface a {
        void a(lm lmVar);
    }

    public kx(a aVar, xw xwVar) {
        this.b = aVar;
        this.a = new yq(xwVar);
    }

    public final void a() {
        this.f = true;
        this.a.a();
    }

    public final void b() {
        this.f = false;
        this.a.b();
    }

    public final void a(long j) {
        this.a.a(j);
    }

    public final void a(lp lpVar) throws kz {
        yg ygVar;
        yg ygVarC = lpVar.c();
        if (ygVarC == null || ygVarC == (ygVar = this.d)) {
            return;
        }
        if (ygVar != null) {
            throw kz.a(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.d = ygVarC;
        this.c = lpVar;
        ygVarC.a(this.a.d());
    }

    public final void b(lp lpVar) {
        if (lpVar == this.c) {
            this.d = null;
            this.c = null;
            this.e = true;
        }
    }

    @Override // com.yandex.mobile.ads.impl.yg
    public final long c_() {
        return this.e ? this.a.c_() : this.d.c_();
    }

    @Override // com.yandex.mobile.ads.impl.yg
    public final void a(lm lmVar) {
        yg ygVar = this.d;
        if (ygVar != null) {
            ygVar.a(lmVar);
            lmVar = this.d.d();
        }
        this.a.a(lmVar);
    }

    @Override // com.yandex.mobile.ads.impl.yg
    public final lm d() {
        yg ygVar = this.d;
        if (ygVar != null) {
            return ygVar.d();
        }
        return this.a.d();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    public final long a(boolean z) {
        lm lmVarD;
        lp lpVar = this.c;
        if (lpVar == null || lpVar.y() || (!this.c.x() && (z || this.c.g()))) {
            this.e = true;
            if (this.f) {
                this.a.a();
            }
        } else {
            long jC_ = this.d.c_();
            if (!this.e) {
                this.a.a(jC_);
                lmVarD = this.d.d();
                if (!lmVarD.equals(this.a.d())) {
                    this.a.a(lmVarD);
                    this.b.a(lmVarD);
                }
            } else if (jC_ < this.a.c_()) {
                this.a.b();
            } else {
                this.e = false;
                if (this.f) {
                    this.a.a();
                }
                this.a.a(jC_);
                lmVarD = this.d.d();
                if (!lmVarD.equals(this.a.d())) {
                    this.a.a(lmVarD);
                    this.b.a(lmVarD);
                }
            }
        }
        return c_();
    }
}
