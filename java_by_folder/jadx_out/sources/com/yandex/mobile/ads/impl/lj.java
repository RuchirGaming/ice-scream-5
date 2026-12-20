package com.yandex.mobile.ads.impl;

import android.util.Pair;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class lj {
    private long c;
    private int e;
    private boolean f;
    private lh g;
    private lh h;
    private lh i;
    private int j;
    private Object k;
    private long l;
    private final lv.a a = new lv.a();
    private final lv.b b = new lv.b();
    private lv d = lv.a;

    public final void a(lv lvVar) {
        this.d = lvVar;
    }

    public final boolean a(int i) {
        this.e = i;
        return h();
    }

    public final boolean a(boolean z) {
        this.f = z;
        return h();
    }

    public final boolean a(tj tjVar) {
        lh lhVar = this.i;
        return lhVar != null && lhVar.a == tjVar;
    }

    public final void a() {
        lh lhVar = this.i;
        if (lhVar != null) {
            lhVar.g();
        }
    }

    public final boolean b() {
        lh lhVar = this.i;
        if (lhVar != null) {
            return !lhVar.f.g && this.i.d() && this.i.f.e != C.TIME_UNSET && this.j < 100;
        }
        return true;
    }

    public final li a(long j, ll llVar) {
        lh lhVar = this.i;
        if (lhVar != null) {
            return a(lhVar, j);
        }
        return a(llVar.b, llVar.d, llVar.c);
    }

    public final lh a(lq[] lqVarArr, vy vyVar, wb wbVar, tk tkVar, li liVar, vz vzVar) {
        long jA;
        lh lhVar = this.i;
        if (lhVar == null) {
            jA = (!liVar.a.a() || liVar.c == C.TIME_UNSET) ? 0L : liVar.c;
        } else {
            jA = (lhVar.a() + this.i.f.e) - liVar.b;
        }
        lh lhVar2 = new lh(lqVarArr, jA, vyVar, wbVar, tkVar, liVar, vzVar);
        lh lhVar3 = this.i;
        if (lhVar3 != null) {
            lhVar3.a(lhVar2);
        } else {
            this.g = lhVar2;
            this.h = lhVar2;
        }
        this.k = null;
        this.i = lhVar2;
        this.j++;
        return lhVar2;
    }

    public final lh c() {
        return this.i;
    }

    public final lh d() {
        return this.g;
    }

    public final lh e() {
        return this.h;
    }

    public final lh f() {
        lh lhVar = this.h;
        xu.b((lhVar == null || lhVar.i() == null) ? false : true);
        lh lhVarI = this.h.i();
        this.h = lhVarI;
        return lhVarI;
    }

    public final lh g() {
        lh lhVar = this.g;
        if (lhVar == null) {
            return null;
        }
        if (lhVar == this.h) {
            this.h = lhVar.i();
        }
        this.g.h();
        int i = this.j - 1;
        this.j = i;
        if (i == 0) {
            this.i = null;
            this.k = this.g.b;
            this.l = this.g.f.a.d;
        }
        lh lhVarI = this.g.i();
        this.g = lhVarI;
        return lhVarI;
    }

    public final boolean a(lh lhVar) {
        boolean z = false;
        xu.b(lhVar != null);
        this.i = lhVar;
        while (lhVar.i() != null) {
            lhVar = lhVar.i();
            if (lhVar == this.h) {
                this.h = this.g;
                z = true;
            }
            lhVar.h();
            this.j--;
        }
        this.i.a((lh) null);
        return z;
    }

    public final void b(boolean z) {
        lh lhVar = this.g;
        if (lhVar != null) {
            this.k = z ? lhVar.b : null;
            this.l = lhVar.f.a.d;
            a(lhVar);
            lhVar.h();
        } else if (!z) {
            this.k = null;
        }
        this.g = null;
        this.i = null;
        this.h = null;
        this.j = 0;
    }

    public final boolean a(long j, long j2) {
        li liVarA;
        lh lhVarI = this.g;
        lh lhVar = null;
        while (lhVarI != null) {
            li liVar = lhVarI.f;
            if (lhVar == null) {
                liVarA = a(liVar);
            } else {
                li liVarA2 = a(lhVar, j);
                if (liVarA2 == null) {
                    return !a(lhVar);
                }
                if (!(liVar.b == liVarA2.b && liVar.a.equals(liVarA2.a))) {
                    return !a(lhVar);
                }
                liVarA = liVarA2;
            }
            long j3 = liVar.c;
            lhVarI.f = j3 == liVarA.c ? liVarA : new li(liVarA.a, liVarA.b, j3, liVarA.d, liVarA.e, liVarA.f, liVarA.g);
            long j4 = liVar.e;
            if (!(j4 == C.TIME_UNSET || j4 == liVarA.e)) {
                return (a(lhVarI) || (lhVarI == this.h && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((liVarA.e > C.TIME_UNSET ? 1 : (liVarA.e == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : lhVarI.a(liVarA.e)) ? 1 : (j2 == ((liVarA.e > C.TIME_UNSET ? 1 : (liVarA.e == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : lhVarI.a(liVarA.e)) ? 0 : -1)) >= 0))) ? false : true;
            }
            lhVar = lhVarI;
            lhVarI = lhVarI.i();
        }
        return true;
    }

    public final li a(li liVar) {
        long jC;
        tk.a aVar = liVar.a;
        boolean zA = a(aVar);
        boolean zA2 = a(aVar, zA);
        this.d.a(liVar.a.a, this.a);
        if (aVar.a()) {
            jC = this.a.c(aVar.b, aVar.c);
        } else if (liVar.d != C.TIME_UNSET && liVar.d != Long.MIN_VALUE) {
            jC = liVar.d;
        } else {
            jC = this.a.d;
        }
        return new li(aVar, liVar.b, liVar.c, liVar.d, jC, zA, zA2);
    }

    private tk.a a(Object obj, long j, long j2) {
        this.d.a(obj, this.a);
        int iA = this.a.a(j);
        if (iA == -1) {
            return new tk.a(obj, j2, this.a.b(j));
        }
        return new tk.a(obj, iA, this.a.b(iA), j2);
    }

    private boolean h() {
        lh lhVarI = this.g;
        if (lhVarI == null) {
            return true;
        }
        int iA = this.d.a(lhVarI.b);
        while (true) {
            iA = this.d.a(iA, this.a, this.b, this.e);
            while (lhVarI.i() != null && !lhVarI.f.f) {
                lhVarI = lhVarI.i();
            }
            lh lhVarI2 = lhVarI.i();
            if (iA == -1 || lhVarI2 == null || this.d.a(lhVarI2.b) != iA) {
                break;
            }
            lhVarI = lhVarI2;
        }
        boolean zA = a(lhVarI);
        lhVarI.f = a(lhVarI.f);
        return !zA;
    }

    private li a(lh lhVar, long j) {
        long jLongValue;
        Object obj;
        long j2;
        long j3;
        long j4;
        li liVar = lhVar.f;
        long jA = (lhVar.a() + liVar.e) - j;
        long j5 = 0;
        if (liVar.f) {
            int iA = this.d.a(this.d.a(liVar.a.a), this.a, this.b, this.e);
            if (iA == -1) {
                return null;
            }
            int i = this.d.a(iA, this.a, true).c;
            Object obj2 = this.a.b;
            long j6 = liVar.a.d;
            if (this.d.a(i, this.b, 0L).j == iA) {
                Pair<Object, Long> pairA = this.d.a(this.b, this.a, i, C.TIME_UNSET, Math.max(0L, jA));
                if (pairA == null) {
                    return null;
                }
                Object obj3 = pairA.first;
                long jLongValue2 = ((Long) pairA.second).longValue();
                lh lhVarI = lhVar.i();
                if (lhVarI != null && lhVarI.b.equals(obj3)) {
                    j4 = lhVarI.f.a.d;
                } else {
                    j4 = this.c;
                    this.c = 1 + j4;
                }
                j5 = -9223372036854775807L;
                j2 = jLongValue2;
                j3 = j4;
                obj = obj3;
            } else {
                obj = obj2;
                j2 = 0;
                j3 = j6;
            }
            return a(a(obj, j2, j3), j5, j2);
        }
        tk.a aVar = liVar.a;
        this.d.a(aVar.a, this.a);
        if (aVar.a()) {
            int i2 = aVar.b;
            int iC = this.a.c(i2);
            if (iC == -1) {
                return null;
            }
            int iA2 = this.a.a(i2, aVar.c);
            if (iA2 < iC) {
                if (this.a.b(i2, iA2)) {
                    return a(aVar.a, i2, iA2, liVar.c, aVar.d);
                }
                return null;
            }
            long j7 = liVar.c;
            if (j7 == C.TIME_UNSET) {
                lv lvVar = this.d;
                lv.b bVar = this.b;
                lv.a aVar2 = this.a;
                Pair<Object, Long> pairA2 = lvVar.a(bVar, aVar2, aVar2.c, C.TIME_UNSET, Math.max(0L, jA));
                if (pairA2 == null) {
                    return null;
                }
                jLongValue = ((Long) pairA2.second).longValue();
            } else {
                jLongValue = j7;
            }
            return b(aVar.a, jLongValue, aVar.d);
        }
        int iA3 = this.a.a(liVar.d);
        if (iA3 == -1) {
            return b(aVar.a, liVar.e, aVar.d);
        }
        int iB = this.a.b(iA3);
        if (this.a.b(iA3, iB)) {
            return a(aVar.a, iA3, iB, liVar.e, aVar.d);
        }
        return null;
    }

    private li a(tk.a aVar, long j, long j2) {
        this.d.a(aVar.a, this.a);
        if (aVar.a()) {
            if (this.a.b(aVar.b, aVar.c)) {
                return a(aVar.a, aVar.b, aVar.c, j, aVar.d);
            }
            return null;
        }
        return b(aVar.a, j2, aVar.d);
    }

    private li a(Object obj, int i, int i2, long j, long j2) {
        tk.a aVar = new tk.a(obj, i, i2, j2);
        return new li(aVar, i2 == this.a.b(i) ? this.a.c() : 0L, j, C.TIME_UNSET, this.d.a(aVar.a, this.a).c(aVar.b, aVar.c), false, false);
    }

    private li b(Object obj, long j, long j2) {
        int iB = this.a.b(j);
        tk.a aVar = new tk.a(obj, j2, iB);
        boolean zA = a(aVar);
        boolean zA2 = a(aVar, zA);
        long jA = iB != -1 ? this.a.a(iB) : -9223372036854775807L;
        return new li(aVar, j, C.TIME_UNSET, jA, (jA == C.TIME_UNSET || jA == Long.MIN_VALUE) ? this.a.d : jA, zA, zA2);
    }

    private static boolean a(tk.a aVar) {
        return !aVar.a() && aVar.e == -1;
    }

    private boolean a(tk.a aVar, boolean z) {
        int iA = this.d.a(aVar.a);
        return !this.d.a(this.d.a(iA, this.a, false).c, this.b, 0L).h && this.d.b(iA, this.a, this.b, this.e) && z;
    }

    public final tk.a a(Object obj, long j) {
        long j2;
        int iA;
        int i = this.d.a(obj, this.a).c;
        Object obj2 = this.k;
        if (obj2 != null && (iA = this.d.a(obj2)) != -1 && this.d.a(iA, this.a, false).c == i) {
            j2 = this.l;
        } else {
            for (lh lhVarI = this.g; lhVarI != null; lhVarI = lhVarI.i()) {
                if (lhVarI.b.equals(obj)) {
                    j2 = lhVarI.f.a.d;
                }
            }
            for (lh lhVarI2 = this.g; lhVarI2 != null; lhVarI2 = lhVarI2.i()) {
                int iA2 = this.d.a(lhVarI2.b);
                if (iA2 != -1 && this.d.a(iA2, this.a, false).c == i) {
                    j2 = lhVarI2.f.a.d;
                }
            }
            j2 = this.c;
            this.c = 1 + j2;
            if (this.g == null) {
                this.k = obj;
                this.l = j2;
            }
        }
        return a(obj, j, j2);
    }
}
