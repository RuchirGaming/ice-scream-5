package com.yandex.mobile.ads.impl;

import android.os.Looper;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class tq implements op {
    private int A;
    private boolean B;
    private le C;
    private long D;
    private boolean E;
    private final tp a;
    private final nm<?> c;
    private b d;
    private final Looper e;
    private le f;
    private nl<?> g;
    private int p;
    private int q;
    private int r;
    private int s;
    private boolean v;
    private le y;
    private le z;
    private final a b = new a();
    private int h = 1000;
    private int[] i = new int[1000];
    private long[] j = new long[1000];
    private long[] m = new long[1000];
    private int[] l = new int[1000];
    private int[] k = new int[1000];
    private op.a[] n = new op.a[1000];
    private le[] o = new le[1000];
    private long t = Long.MIN_VALUE;
    private long u = Long.MIN_VALUE;
    private boolean x = true;
    private boolean w = true;

    public interface b {
        void j();
    }

    public tq(wb wbVar, Looper looper, nm<?> nmVar) {
        this.a = new tp(wbVar);
        this.e = looper;
        this.c = nmVar;
    }

    public final void a() {
        b(true);
        n();
    }

    public final void b() {
        b(false);
    }

    private void b(boolean z) {
        this.a.a();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.w = true;
        this.t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.v = false;
        this.z = null;
        if (z) {
            this.C = null;
            this.y = null;
            this.x = true;
        }
    }

    public final int c() {
        return this.q + this.p;
    }

    public final void d() {
        k();
        n();
    }

    public final void e() throws IOException {
        nl<?> nlVar = this.g;
        if (nlVar != null && nlVar.c() == 1) {
            throw ((nl.a) xu.b(this.g.e()));
        }
    }

    public final int f() {
        return this.q + this.s;
    }

    public final synchronized le g() {
        if (this.x) {
            return null;
        }
        return this.y;
    }

    public final synchronized long h() {
        return this.u;
    }

    public final synchronized boolean i() {
        return this.v;
    }

    public final synchronized boolean a(boolean z) {
        if (!o()) {
            return z || this.v || !(this.y == null || this.y == this.f);
        }
        int iD = d(this.s);
        if (this.o[iD] != this.f) {
            return true;
        }
        return a(iD);
    }

    public final int a(lf lfVar, ne neVar, boolean z, boolean z2, long j) {
        int iA = a(lfVar, neVar, z, z2, j, this.b);
        if (iA == -4 && !neVar.c() && !neVar.g()) {
            this.a.a(neVar, this.b);
        }
        return iA;
    }

    public final synchronized boolean a(long j, boolean z) {
        l();
        int iD = d(this.s);
        if (o() && j >= this.m[iD] && (j <= this.u || z)) {
            int iA = a(iD, this.p - this.s, j, true);
            if (iA == -1) {
                return false;
            }
            this.s += iA;
            return true;
        }
        return false;
    }

    public final synchronized int a(long j) {
        int iD = d(this.s);
        if (o() && j >= this.m[iD]) {
            int iA = a(iD, this.p - this.s, j, true);
            if (iA == -1) {
                return 0;
            }
            this.s += iA;
            return iA;
        }
        return 0;
    }

    public final synchronized int j() {
        int i;
        i = this.p - this.s;
        this.s = this.p;
        return i;
    }

    public final void a(long j, boolean z, boolean z2) {
        this.a.a(b(j, z, z2));
    }

    public final void k() {
        this.a.a(m());
    }

    public final void a(b bVar) {
        this.d = bVar;
    }

    @Override // com.yandex.mobile.ads.impl.op
    public final int a(oc ocVar, int i, boolean z) throws InterruptedException, IOException {
        return this.a.a(ocVar, i, z);
    }

    @Override // com.yandex.mobile.ads.impl.op
    public final void a(yk ykVar, int i) {
        this.a.a(ykVar, i);
    }

    @Override // com.yandex.mobile.ads.impl.op
    public final void a(long j, int i, int i2, int i3, op.a aVar) {
        if (this.B) {
            a(this.C);
        }
        long j2 = j + this.D;
        if (this.E) {
            if ((i & 1) == 0 || !b(j2)) {
                return;
            } else {
                this.E = false;
            }
        }
        a(j2, i, (this.a.c() - ((long) i2)) - ((long) i3), i2, aVar);
    }

    private synchronized void l() {
        this.s = 0;
        this.a.b();
    }

    private synchronized int a(lf lfVar, ne neVar, boolean z, boolean z2, long j, a aVar) {
        boolean zO;
        neVar.c = false;
        int iD = -1;
        while (true) {
            zO = o();
            if (!zO) {
                break;
            }
            iD = d(this.s);
            if (this.m[iD] >= j || !yh.d(this.o[iD].i)) {
                break;
            }
            this.s++;
        }
        if (!zO) {
            if (!z2 && !this.v) {
                if (this.y == null || (!z && this.y == this.f)) {
                    return -3;
                }
                a((le) xu.b(this.y), lfVar);
                return -5;
            }
            neVar.a_(4);
            return -4;
        }
        if (!z && this.o[iD] == this.f) {
            if (!a(iD)) {
                neVar.c = true;
                return -3;
            }
            neVar.a_(this.l[iD]);
            neVar.d = this.m[iD];
            if (neVar.d < j) {
                neVar.b(Integer.MIN_VALUE);
            }
            if (neVar.g()) {
                return -4;
            }
            aVar.a = this.k[iD];
            aVar.b = this.j[iD];
            aVar.c = this.n[iD];
            this.s++;
            return -4;
        }
        a(this.o[iD], lfVar);
        return -5;
    }

    private synchronized boolean b(le leVar) {
        try {
            if (leVar == null) {
                this.x = true;
                return false;
            }
            this.x = false;
            if (yw.a(leVar, this.y)) {
                return false;
            }
            if (yw.a(leVar, this.z)) {
                this.y = this.z;
                return true;
            }
            this.y = leVar;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized long b(long j, boolean z, boolean z2) {
        if (this.p != 0 && j >= this.m[this.r]) {
            int iA = a(this.r, (!z2 || this.s == this.p) ? this.p : this.s + 1, j, z);
            if (iA == -1) {
                return -1L;
            }
            return b(iA);
        }
        return -1L;
    }

    private synchronized long m() {
        if (this.p == 0) {
            return -1L;
        }
        return b(this.p);
    }

    private void n() {
        nl<?> nlVar = this.g;
        if (nlVar != null) {
            nlVar.i();
            this.g = null;
            this.f = null;
        }
    }

    private synchronized void a(long j, int i, long j2, int i2, op.a aVar) {
        if (this.w) {
            if ((i & 1) == 0) {
                return;
            } else {
                this.w = false;
            }
        }
        xu.b(!this.x);
        this.v = (536870912 & i) != 0;
        this.u = Math.max(this.u, j);
        int iD = d(this.p);
        this.m[iD] = j;
        this.j[iD] = j2;
        this.k[iD] = i2;
        this.l[iD] = i;
        this.n[iD] = aVar;
        this.o[iD] = this.y;
        this.i[iD] = this.A;
        this.z = this.y;
        int i3 = this.p + 1;
        this.p = i3;
        if (i3 == this.h) {
            int i4 = this.h + 1000;
            int[] iArr = new int[i4];
            long[] jArr = new long[i4];
            long[] jArr2 = new long[i4];
            int[] iArr2 = new int[i4];
            int[] iArr3 = new int[i4];
            op.a[] aVarArr = new op.a[i4];
            le[] leVarArr = new le[i4];
            int i5 = this.h - this.r;
            System.arraycopy(this.j, this.r, jArr, 0, i5);
            System.arraycopy(this.m, this.r, jArr2, 0, i5);
            System.arraycopy(this.l, this.r, iArr2, 0, i5);
            System.arraycopy(this.k, this.r, iArr3, 0, i5);
            System.arraycopy(this.n, this.r, aVarArr, 0, i5);
            System.arraycopy(this.o, this.r, leVarArr, 0, i5);
            System.arraycopy(this.i, this.r, iArr, 0, i5);
            int i6 = this.r;
            System.arraycopy(this.j, 0, jArr, i5, i6);
            System.arraycopy(this.m, 0, jArr2, i5, i6);
            System.arraycopy(this.l, 0, iArr2, i5, i6);
            System.arraycopy(this.k, 0, iArr3, i5, i6);
            System.arraycopy(this.n, 0, aVarArr, i5, i6);
            System.arraycopy(this.o, 0, leVarArr, i5, i6);
            System.arraycopy(this.i, 0, iArr, i5, i6);
            this.j = jArr;
            this.m = jArr2;
            this.l = iArr2;
            this.k = iArr3;
            this.n = aVarArr;
            this.o = leVarArr;
            this.i = iArr;
            this.r = 0;
            this.h = i4;
        }
    }

    private synchronized boolean b(long j) {
        boolean z = false;
        if (this.p == 0) {
            return j > this.t;
        }
        if (Math.max(this.t, c(this.s)) >= j) {
            return false;
        }
        int i = this.p;
        int iD = d(this.p - 1);
        while (i > this.s && this.m[iD] >= j) {
            i--;
            iD--;
            if (iD == -1) {
                iD = this.h - 1;
            }
        }
        int iC = c() - (this.q + i);
        xu.a(iC >= 0 && iC <= this.p - this.s);
        int i2 = this.p - iC;
        this.p = i2;
        this.u = Math.max(this.t, c(i2));
        if (iC == 0 && this.v) {
            z = true;
        }
        this.v = z;
        return true;
    }

    private boolean o() {
        return this.s != this.p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(le leVar, lf lfVar) {
        nl nlVarA;
        lfVar.c = leVar;
        boolean z = this.f == null;
        nk nkVar = z ? null : this.f.l;
        this.f = leVar;
        if (this.c == nm.b) {
            return;
        }
        nk nkVar2 = leVar.l;
        lfVar.a = true;
        lfVar.b = this.g;
        if (z || !yw.a(nkVar, nkVar2)) {
            nl<?> nlVar = this.g;
            if (nkVar2 != null) {
                nlVarA = this.c.a(this.e, nkVar2);
            } else {
                nlVarA = this.c.a(this.e, yh.f(leVar.i));
            }
            this.g = nlVarA;
            lfVar.b = nlVarA;
            if (nlVar != null) {
                nlVar.i();
            }
        }
    }

    private boolean a(int i) {
        nl<?> nlVar;
        return this.c == nm.b || (nlVar = this.g) == null || nlVar.c() == 4 || ((this.l[i] & 1073741824) == 0 && this.g.d());
    }

    private int a(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2 && this.m[i] <= j; i4++) {
            if (!z || (this.l[i] & 1) != 0) {
                i3 = i4;
            }
            i++;
            if (i == this.h) {
                i = 0;
            }
        }
        return i3;
    }

    private long b(int i) {
        this.t = Math.max(this.t, c(i));
        this.p -= i;
        this.q += i;
        int i2 = this.r + i;
        this.r = i2;
        int i3 = this.h;
        if (i2 >= i3) {
            this.r = i2 - i3;
        }
        int i4 = this.s - i;
        this.s = i4;
        if (i4 < 0) {
            this.s = 0;
        }
        if (this.p == 0) {
            int i5 = this.r;
            if (i5 == 0) {
                i5 = this.h;
            }
            int i6 = i5 - 1;
            return this.j[i6] + ((long) this.k[i6]);
        }
        return this.j[this.r];
    }

    private long c(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iD = d(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.m[iD]);
            if ((this.l[iD] & 1) != 0) {
                break;
            }
            iD--;
            if (iD == -1) {
                iD = this.h - 1;
            }
        }
        return jMax;
    }

    private int d(int i) {
        int i2 = this.r + i;
        int i3 = this.h;
        return i2 < i3 ? i2 : i2 - i3;
    }

    static final class a {
        public int a;
        public long b;
        public op.a c;

        a() {
        }
    }

    @Override // com.yandex.mobile.ads.impl.op
    public final void a(le leVar) {
        le leVarA = (this.D == 0 || leVar.m == Long.MAX_VALUE) ? leVar : leVar.a(leVar.m + this.D);
        this.B = false;
        this.C = leVar;
        boolean zB = b(leVarA);
        b bVar = this.d;
        if (bVar == null || !zB) {
            return;
        }
        bVar.j();
    }
}
