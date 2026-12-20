package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ou implements ob {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$ou$ptBeC3X3blDxOaZpJAbqqQEl5fU
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return ou.b();
        }
    };
    private final byte[] b;
    private final yk c;
    private final boolean d;
    private final og.a e;
    private od f;
    private op g;
    private int h;
    private rx i;
    private yc j;
    private int k;
    private int l;
    private ot m;
    private int n;
    private long o;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] b() {
        return new ob[]{new ou()};
    }

    public ou() {
        this((byte) 0);
    }

    private ou(byte b) {
        this.b = new byte[42];
        this.c = new yk(new byte[32768], 0);
        this.d = false;
        this.e = new og.a();
        this.h = 0;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws Throwable {
        oh.a(ocVar, false);
        yk ykVar = new yk(4);
        ocVar.d(ykVar.a, 0, 4);
        return ykVar.m() == 1716281667;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.f = odVar;
        this.g = odVar.a(0);
        odVar.a();
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws Throwable {
        on bVar;
        boolean z;
        int i = this.h;
        if (i == 0) {
            boolean z2 = !this.d;
            ocVar.a();
            long jB = ocVar.b();
            rx rxVarA = oh.a(ocVar, z2);
            ocVar.b((int) (ocVar.b() - jB));
            this.i = rxVarA;
            this.h = 1;
            return 0;
        }
        if (i == 1) {
            byte[] bArr = this.b;
            ocVar.d(bArr, 0, bArr.length);
            ocVar.a();
            this.h = 2;
            return 0;
        }
        if (i == 2) {
            yk ykVar = new yk(4);
            ocVar.b(ykVar.a, 0, 4);
            if (ykVar.m() == 1716281667) {
                this.h = 3;
                return 0;
            }
            throw new lk("Failed to read FLAC stream marker.");
        }
        if (i == 3) {
            oh.a aVar = new oh.a(this.j);
            boolean z3 = false;
            while (!z3) {
                ocVar.a();
                yj yjVar = new yj(new byte[4]);
                ocVar.d(yjVar.a, 0, 4);
                boolean zE = yjVar.e();
                int iC = yjVar.c(7);
                int iC2 = yjVar.c(24) + 4;
                if (iC != 0) {
                    yc ycVar = aVar.a;
                    if (ycVar == null) {
                        throw new IllegalArgumentException();
                    }
                    if (iC == 3) {
                        yk ykVar2 = new yk(iC2);
                        ocVar.b(ykVar2.a, 0, iC2);
                        aVar.a = ycVar.a(oh.a(ykVar2));
                    } else if (iC == 4) {
                        yk ykVar3 = new yk(iC2);
                        ocVar.b(ykVar3.a, 0, iC2);
                        ykVar3.d(4);
                        aVar.a = ycVar.a(Arrays.asList(or.a(ykVar3, false, false).b));
                    } else if (iC != 6) {
                        ocVar.b(iC2);
                    } else {
                        yk ykVar4 = new yk(iC2);
                        ocVar.b(ykVar4.a, 0, iC2);
                        ykVar4.d(4);
                        int iO = ykVar4.o();
                        String strA = ykVar4.a(ykVar4.o(), Charset.forName(C.ASCII_NAME));
                        String strE = ykVar4.e(ykVar4.o());
                        int iO2 = ykVar4.o();
                        int iO3 = ykVar4.o();
                        int iO4 = ykVar4.o();
                        int iO5 = ykVar4.o();
                        int iO6 = ykVar4.o();
                        byte[] bArr2 = new byte[iO6];
                        ykVar4.a(bArr2, 0, iO6);
                        aVar.a = ycVar.b(Collections.singletonList(new sg(iO, strA, strE, iO2, iO3, iO4, iO5, bArr2)));
                    }
                } else {
                    byte[] bArr3 = new byte[38];
                    ocVar.b(bArr3, 0, 38);
                    aVar.a = new yc(bArr3, 4);
                }
                this.j = (yc) yw.a(aVar.a);
                z3 = zE;
            }
            xu.b(this.j);
            this.k = Math.max(this.j.c, 6);
            ((op) yw.a(this.g)).a(this.j.a(this.b, this.i));
            this.h = 4;
            return 0;
        }
        if (i == 4) {
            ocVar.a();
            yk ykVar5 = new yk(2);
            ocVar.d(ykVar5.a, 0, 2);
            int iH = ykVar5.h();
            if ((iH >> 2) != 16382) {
                ocVar.a();
                throw new lk("First frame does not start with sync code.");
            }
            ocVar.a();
            this.l = iH;
            od odVar = (od) yw.a(this.f);
            long jC = ocVar.c();
            long jD = ocVar.d();
            xu.b(this.j);
            if (this.j.k != null) {
                bVar = new oi(this.j, jC);
            } else if (jD != -1 && this.j.j > 0) {
                ot otVar = new ot(this.j, this.l, jC, jD);
                this.m = otVar;
                bVar = otVar.a();
            } else {
                bVar = new on.b(this.j.a());
            }
            odVar.a(bVar);
            this.h = 5;
            return 0;
        }
        if (i != 5) {
            throw new IllegalStateException();
        }
        xu.b(this.g);
        xu.b(this.j);
        ot otVar2 = this.m;
        if (otVar2 != null && otVar2.b()) {
            return this.m.a(ocVar, omVar);
        }
        if (this.o == -1) {
            this.o = og.a(ocVar, this.j);
        } else {
            int iC3 = this.c.c();
            if (iC3 < 32768) {
                int iA = ocVar.a(this.c.a, iC3, 32768 - iC3);
                z = iA == -1;
                if (!z) {
                    this.c.b(iC3 + iA);
                } else if (this.c.b() == 0) {
                    a();
                    return -1;
                }
            } else {
                z = false;
            }
            int iD = this.c.d();
            int i2 = this.n;
            int i3 = this.k;
            if (i2 < i3) {
                yk ykVar6 = this.c;
                ykVar6.d(Math.min(i3 - i2, ykVar6.b()));
            }
            long jA = a(this.c, z);
            int iD2 = this.c.d() - iD;
            this.c.c(iD);
            this.g.a(this.c, iD2);
            this.n += iD2;
            if (jA != -1) {
                a();
                this.n = 0;
                this.o = jA;
            }
            if (this.c.b() < 16) {
                System.arraycopy(this.c.a, this.c.d(), this.c.a, 0, this.c.b());
                yk ykVar7 = this.c;
                ykVar7.a(ykVar7.b());
            }
        }
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        if (j == 0) {
            this.h = 0;
        } else {
            ot otVar = this.m;
            if (otVar != null) {
                otVar.a(j2);
            }
        }
        this.o = j2 != 0 ? -1L : 0L;
        this.n = 0;
        this.c.a();
    }

    private long a(yk ykVar, boolean z) {
        boolean zA;
        xu.b(this.j);
        int iD = ykVar.d();
        while (iD <= ykVar.c() - 16) {
            ykVar.c(iD);
            if (og.a(ykVar, this.j, this.l, this.e)) {
                ykVar.c(iD);
                return this.e.a;
            }
            iD++;
        }
        if (z) {
            while (iD <= ykVar.c() - this.k) {
                ykVar.c(iD);
                try {
                    zA = og.a(ykVar, this.j, this.l, this.e);
                } catch (IndexOutOfBoundsException unused) {
                    zA = false;
                }
                if (ykVar.d() <= ykVar.c() ? zA : false) {
                    ykVar.c(iD);
                    return this.e.a;
                }
                iD++;
            }
            ykVar.c(ykVar.c());
            return -1L;
        }
        ykVar.c(iD);
        return -1L;
    }

    private void a() {
        ((op) yw.a(this.g)).a((this.o * 1000000) / ((long) ((yc) yw.a(this.j)).e), 1, this.n, 0, null);
    }
}
