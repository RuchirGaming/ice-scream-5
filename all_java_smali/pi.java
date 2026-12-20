package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class pi implements ob {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$pi$GBvVDydQnmeLGsTj7bpR-2_woCM
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return pi.b();
        }
    };
    private static final sr.a b = new sr.a() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$pi$zdkLG7uAXvkCJiJsQ-ylOeeNHFI
        @Override // com.yandex.mobile.ads.impl.sr.a
        public final boolean evaluate(int i, int i2, int i3, int i4, int i5) {
            return pi.a(i, i2, i3, i4, i5);
        }
    };
    private final int c;
    private final long d;
    private final yk e;
    private final ol f;
    private final oj g;
    private final ok h;
    private od i;
    private op j;
    private int k;
    private rx l;
    private pj m;
    private boolean n;
    private long o;
    private long p;
    private long q;
    private int r;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    private static boolean a(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] b() {
        return new ob[]{new pi()};
    }

    public pi() {
        this(0);
    }

    public pi(int i) {
        this(i, (byte) 0);
    }

    private pi(int i, byte b2) {
        this.c = i;
        this.d = C.TIME_UNSET;
        this.e = new yk(10);
        this.f = new ol();
        this.g = new oj();
        this.o = C.TIME_UNSET;
        this.h = new ok();
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        return a(ocVar, true);
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.i = odVar;
        this.j = odVar.a(0);
        this.i.a();
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        this.k = 0;
        this.o = C.TIME_UNSET;
        this.p = 0L;
        this.r = 0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws Throwable {
        int i;
        int i2;
        pj pjVarC;
        ph phVarA;
        if (this.k == 0) {
            try {
                a(ocVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.m == null) {
            yk ykVar = new yk(this.f.c);
            ocVar.d(ykVar.a, 0, this.f.c);
            if ((this.f.a & 1) != 0) {
                if (this.f.e != 1) {
                    i = 36;
                } else {
                    i = 21;
                }
            } else if (this.f.e != 1) {
                i = 21;
            } else {
                i = 13;
            }
            if (ykVar.c() >= i + 4) {
                ykVar.c(i);
                int iO = ykVar.o();
                if (iO == 1483304551 || iO == 1231971951) {
                    i2 = iO;
                } else if (ykVar.c() >= 40) {
                    ykVar.c(36);
                    if (ykVar.o() == 1447187017) {
                        i2 = 1447187017;
                    } else {
                        i2 = 0;
                    }
                } else {
                    i2 = 0;
                }
            } else if (ykVar.c() >= 40) {
                ykVar.c(36);
                if (ykVar.o() == 1447187017) {
                    i2 = 1447187017;
                } else {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            if (i2 == 1483304551 || i2 == 1231971951) {
                pl plVarA = pl.a(ocVar.d(), ocVar.c(), this.f, ykVar);
                if (plVarA != null && !this.g.a()) {
                    ocVar.a();
                    ocVar.c(i + 141);
                    ocVar.d(this.e.a, 0, 3);
                    this.e.c(0);
                    oj ojVar = this.g;
                    int iK = this.e.k();
                    int i3 = iK >> 12;
                    int i4 = iK & 4095;
                    if (i3 > 0 || i4 > 0) {
                        ojVar.a = i3;
                        ojVar.b = i4;
                    }
                }
                ocVar.b(this.f.c);
                pjVarC = (plVarA == null || plVarA.a() || i2 != 1231971951) ? plVarA : c(ocVar);
            } else if (i2 == 1447187017) {
                pjVarC = pk.a(ocVar.d(), ocVar.c(), this.f, ykVar);
                ocVar.b(this.f.c);
            } else {
                ocVar.a();
                pjVarC = null;
            }
            rx rxVar = this.l;
            long jC = ocVar.c();
            if (rxVar == null) {
                phVarA = null;
                break;
            }
            int iA = rxVar.a();
            int i5 = 0;
            while (true) {
                if (i5 >= iA) {
                    phVarA = null;
                    break;
                }
                rx.a aVarA = rxVar.a(i5);
                if (aVarA instanceof su) {
                    phVarA = ph.a(jC, (su) aVarA);
                    break;
                }
                i5++;
            }
            if (this.n) {
                this.m = new pj.a();
            } else {
                if (phVarA != null) {
                    this.m = phVarA;
                } else if (pjVarC != null) {
                    this.m = pjVarC;
                }
                pj pjVar = this.m;
                if (pjVar == null || (!pjVar.a() && (this.c & 1) != 0)) {
                    this.m = c(ocVar);
                }
            }
            this.i.a(this.m);
            this.j.a(le.a(null, this.f.b, -1, 4096, this.f.e, this.f.d, -1, this.g.a, this.g.b, null, null, 0, null, (this.c & 2) != 0 ? null : this.l));
            this.q = ocVar.c();
        } else if (this.q != 0) {
            long jC2 = ocVar.c();
            long j = this.q;
            if (jC2 < j) {
                ocVar.b((int) (j - jC2));
            }
        }
        if (this.r == 0) {
            ocVar.a();
            if (b(ocVar)) {
                return -1;
            }
            this.e.c(0);
            int iO2 = this.e.o();
            if (!a(iO2, this.k) || ol.a(iO2) == -1) {
                ocVar.b(1);
                this.k = 0;
                return 0;
            }
            ol.a(iO2, this.f);
            if (this.o == C.TIME_UNSET) {
                this.o = this.m.c(ocVar.c());
                if (this.d != C.TIME_UNSET) {
                    this.o += this.d - this.m.c(0L);
                }
            }
            this.r = this.f.c;
        }
        int iA2 = this.j.a(ocVar, this.r, true);
        if (iA2 == -1) {
            return -1;
        }
        int i6 = this.r - iA2;
        this.r = i6;
        if (i6 > 0) {
            return 0;
        }
        this.j.a(this.o + ((this.p * 1000000) / ((long) this.f.d)), 1, this.f.c, 0, null);
        this.p += (long) this.f.g;
        this.r = 0;
        return 0;
    }

    public final void a() {
        this.n = true;
    }

    private boolean a(oc ocVar, boolean z) throws Throwable {
        int i;
        int iB;
        int iA;
        int i2 = z ? 16384 : 131072;
        ocVar.a();
        if (ocVar.c() == 0) {
            rx rxVarA = this.h.a(ocVar, (this.c & 2) == 0 ? null : b);
            this.l = rxVarA;
            if (rxVarA != null) {
                this.g.a(rxVarA);
            }
            iB = (int) ocVar.b();
            if (!z) {
                ocVar.b(iB);
            }
            i = 0;
        } else {
            i = 0;
            iB = 0;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (b(ocVar)) {
                if (i3 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.e.c(0);
            int iO = this.e.o();
            if ((i == 0 || a(iO, i)) && (iA = ol.a(iO)) != -1) {
                i3++;
                if (i3 != 1) {
                    if (i3 == 4) {
                        break;
                    }
                } else {
                    ol.a(iO, this.f);
                    i = iO;
                }
                ocVar.c(iA - 4);
            } else {
                int i5 = i4 + 1;
                if (i4 == i2) {
                    if (z) {
                        return false;
                    }
                    throw new lk("Searched too many bytes.");
                }
                if (z) {
                    ocVar.a();
                    ocVar.c(iB + i5);
                } else {
                    ocVar.b(1);
                }
                i4 = i5;
                i = 0;
                i3 = 0;
            }
        }
        if (z) {
            ocVar.b(iB + i4);
        } else {
            ocVar.a();
        }
        this.k = i;
        return true;
    }

    private boolean b(oc ocVar) throws InterruptedException, IOException {
        pj pjVar = this.m;
        if (pjVar != null) {
            long jC = pjVar.c();
            if (jC != -1 && ocVar.b() > jC - 4) {
                return true;
            }
        }
        try {
            return !ocVar.b(this.e.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private pj c(oc ocVar) throws InterruptedException, IOException {
        ocVar.d(this.e.a, 0, 4);
        this.e.c(0);
        ol.a(this.e.o(), this.f);
        return new pg(ocVar.d(), ocVar.c(), this.f);
    }
}
