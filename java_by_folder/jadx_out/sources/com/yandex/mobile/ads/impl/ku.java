package com.yandex.mobile.ads.impl;

import android.os.Looper;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class ku implements lp, lq {
    private final int a;
    private lr c;
    private int d;
    private int e;
    private tr f;
    private le[] g;
    private long h;
    private boolean j;
    private boolean k;
    private final lf b = new lf();
    private long i = Long.MIN_VALUE;

    @Override // com.yandex.mobile.ads.impl.lp
    public /* synthetic */ void a(float f) throws kz {
        lp.CC.$default$a(this, f);
    }

    @Override // com.yandex.mobile.ads.impl.lo.b
    public void a(int i, Object obj) throws kz {
    }

    protected void a(long j, boolean z) throws kz {
    }

    protected void a(boolean z) throws kz {
    }

    protected void a(le[] leVarArr, long j) throws kz {
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final lq b() {
        return this;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public yg c() {
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.lq
    public int o() throws kz {
        return 0;
    }

    protected void p() throws kz {
    }

    protected void q() throws kz {
    }

    protected void r() {
    }

    protected void s() {
    }

    public ku(int i) {
        this.a = i;
    }

    @Override // com.yandex.mobile.ads.impl.lp, com.yandex.mobile.ads.impl.lq
    public final int a() {
        return this.a;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void a(int i) {
        this.d = i;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final int d_() {
        return this.e;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void a(lr lrVar, le[] leVarArr, tr trVar, long j, boolean z, long j2) throws kz {
        xu.b(this.e == 0);
        this.c = lrVar;
        this.e = 1;
        a(z);
        a(leVarArr, trVar, j2);
        a(j, z);
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void e() throws kz {
        xu.b(this.e == 1);
        this.e = 2;
        p();
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void a(le[] leVarArr, tr trVar, long j) throws kz {
        xu.b(!this.j);
        this.f = trVar;
        this.i = j;
        this.g = leVarArr;
        this.h = j;
        a(leVarArr, j);
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final tr f() {
        return this.f;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final boolean g() {
        return this.i == Long.MIN_VALUE;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final long h() {
        return this.i;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void i() {
        this.j = true;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final boolean j() {
        return this.j;
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void k() throws IOException {
        this.f.c();
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void a(long j) throws kz {
        this.j = false;
        this.i = j;
        a(j, false);
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void l() throws kz {
        xu.b(this.e == 2);
        this.e = 1;
        q();
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void m() {
        xu.b(this.e == 1);
        this.b.a();
        this.e = 0;
        this.f = null;
        this.g = null;
        this.j = false;
        r();
    }

    @Override // com.yandex.mobile.ads.impl.lp
    public final void n() {
        xu.b(this.e == 0);
        this.b.a();
        s();
    }

    protected final lf t() {
        this.b.a();
        return this.b;
    }

    protected final le[] u() {
        return this.g;
    }

    protected final lr v() {
        return this.c;
    }

    protected final <T extends no> nl<T> a(le leVar, le leVar2, nm<T> nmVar, nl<T> nlVar) throws kz {
        nl<T> nlVarA = null;
        if (!(!yw.a(leVar2.l, leVar == null ? null : leVar.l))) {
            return nlVar;
        }
        if (leVar2.l != null) {
            if (nmVar == null) {
                throw a(new IllegalStateException("Media requires a DrmSessionManager"), leVar2);
            }
            nlVarA = nmVar.a((Looper) xu.b(Looper.myLooper()), leVar2.l);
        }
        if (nlVar != null) {
            nlVar.i();
        }
        return nlVarA;
    }

    protected final kz a(Exception exc, le leVar) {
        int iA;
        if (leVar == null || this.k) {
            iA = 4;
        } else {
            this.k = true;
            try {
                iA = a(leVar) & 7;
                this.k = false;
            } catch (kz unused) {
                this.k = false;
                iA = 4;
            } catch (Throwable th) {
                this.k = false;
                throw th;
            }
        }
        return kz.a(exc, this.d, leVar, iA);
    }

    protected final int a(lf lfVar, ne neVar, boolean z) {
        int iA = this.f.a(lfVar, neVar, z);
        if (iA == -4) {
            if (neVar.c()) {
                this.i = Long.MIN_VALUE;
                return this.j ? -4 : -3;
            }
            neVar.d += this.h;
            this.i = Math.max(this.i, neVar.d);
        } else if (iA == -5) {
            le leVar = lfVar.c;
            if (leVar.m != Long.MAX_VALUE) {
                lfVar.c = leVar.a(leVar.m + this.h);
            }
        }
        return iA;
    }

    protected final int b(long j) {
        return this.f.a(j - this.h);
    }

    protected final boolean w() {
        return g() ? this.j : this.f.b();
    }

    protected static boolean a(nm<?> nmVar, nk nkVar) {
        if (nkVar == null) {
            return true;
        }
        if (nmVar == null) {
            return false;
        }
        return nmVar.a(nkVar);
    }
}
