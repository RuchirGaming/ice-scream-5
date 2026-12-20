package com.yandex.mobile.ads.impl;

import android.util.Pair;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qx implements qs {
    private final String a;
    private final yk b;
    private final yj c;
    private op d;
    private le e;
    private String f;
    private int g;
    private int h;
    private int i;
    private int j;
    private long k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private long q;
    private int r;
    private long s;
    private int t;

    @Override // com.yandex.mobile.ads.impl.qs
    public final void b() {
    }

    public qx(String str) {
        this.a = str;
        yk ykVar = new yk(1024);
        this.b = ykVar;
        this.c = new yj(ykVar.a);
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a() {
        this.g = 0;
        this.l = false;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(od odVar, rl.d dVar) {
        dVar.a();
        this.d = odVar.a(dVar.b());
        this.f = dVar.c();
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(long j, int i) {
        this.k = j;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(yk ykVar) throws lk {
        boolean zE;
        while (ykVar.b() > 0) {
            int i = this.g;
            if (i != 0) {
                if (i == 1) {
                    int iG = ykVar.g();
                    if ((iG & 224) == 224) {
                        this.j = iG;
                        this.g = 2;
                    } else if (iG != 86) {
                        this.g = 0;
                    }
                } else if (i == 2) {
                    int iG2 = ((this.j & (-225)) << 8) | ykVar.g();
                    this.i = iG2;
                    if (iG2 > this.b.a.length) {
                        this.b.a(this.i);
                        this.c.a(this.b.a);
                    }
                    this.h = 0;
                    this.g = 3;
                } else if (i == 3) {
                    int iMin = Math.min(ykVar.b(), this.i - this.h);
                    ykVar.a(this.c.a, this.h, iMin);
                    int i2 = this.h + iMin;
                    this.h = i2;
                    if (i2 == this.i) {
                        this.c.a(0);
                        yj yjVar = this.c;
                        if (!yjVar.e()) {
                            this.l = true;
                            int iC = yjVar.c(1);
                            int iC2 = iC == 1 ? yjVar.c(1) : 0;
                            this.m = iC2;
                            if (iC2 == 0) {
                                if (iC == 1) {
                                    c(yjVar);
                                }
                                if (!yjVar.e()) {
                                    throw new lk();
                                }
                                this.n = yjVar.c(6);
                                int iC3 = yjVar.c(4);
                                int iC4 = yjVar.c(3);
                                if (iC3 != 0 || iC4 != 0) {
                                    throw new lk();
                                }
                                if (iC == 0) {
                                    int iB = yjVar.b();
                                    int iA = a(yjVar);
                                    yjVar.a(iB);
                                    byte[] bArr = new byte[(iA + 7) / 8];
                                    yjVar.b(bArr, iA);
                                    le leVarA = le.a(this.f, MimeTypes.AUDIO_AAC, -1, -1, this.t, this.r, Collections.singletonList(bArr), null, this.a);
                                    if (!leVarA.equals(this.e)) {
                                        this.e = leVarA;
                                        this.s = 1024000000 / ((long) leVarA.w);
                                        this.d.a(leVarA);
                                    }
                                } else {
                                    yjVar.b(((int) c(yjVar)) - a(yjVar));
                                }
                                int iC5 = yjVar.c(3);
                                this.o = iC5;
                                if (iC5 == 0) {
                                    yjVar.b(8);
                                } else if (iC5 == 1) {
                                    yjVar.b(9);
                                } else if (iC5 == 3 || iC5 == 4 || iC5 == 5) {
                                    yjVar.b(6);
                                } else if (iC5 == 6 || iC5 == 7) {
                                    yjVar.b(1);
                                } else {
                                    throw new IllegalStateException();
                                }
                                boolean zE2 = yjVar.e();
                                this.p = zE2;
                                this.q = 0L;
                                if (zE2) {
                                    if (iC == 1) {
                                        this.q = c(yjVar);
                                    } else {
                                        do {
                                            zE = yjVar.e();
                                            this.q = (this.q << 8) + ((long) yjVar.c(8));
                                        } while (zE);
                                    }
                                }
                                if (yjVar.e()) {
                                    yjVar.b(8);
                                }
                            } else {
                                throw new lk();
                            }
                        } else {
                            if (this.l) {
                            }
                            this.g = 0;
                        }
                        if (this.m == 0) {
                            if (this.n != 0) {
                                throw new lk();
                            }
                            int iB2 = b(yjVar);
                            int iB3 = yjVar.b();
                            if ((iB3 & 7) == 0) {
                                this.b.c(iB3 >> 3);
                            } else {
                                yjVar.b(this.b.a, iB2 * 8);
                                this.b.c(0);
                            }
                            this.d.a(this.b, iB2);
                            this.d.a(this.k, 1, iB2, 0, null);
                            this.k += this.s;
                            if (this.p) {
                                yjVar.b((int) this.q);
                            }
                            this.g = 0;
                        } else {
                            throw new lk();
                        }
                    } else {
                        continue;
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else if (ykVar.g() == 86) {
                this.g = 1;
            }
        }
    }

    private int a(yj yjVar) throws lk {
        int iA = yjVar.a();
        Pair<Integer, Integer> pairA = xx.a(yjVar, true);
        this.r = ((Integer) pairA.first).intValue();
        this.t = ((Integer) pairA.second).intValue();
        return iA - yjVar.a();
    }

    private int b(yj yjVar) throws lk {
        int iC;
        if (this.o != 0) {
            throw new lk();
        }
        int i = 0;
        do {
            iC = yjVar.c(8);
            i += iC;
        } while (iC == 255);
        return i;
    }

    private static long c(yj yjVar) {
        return yjVar.c((yjVar.c(2) + 1) * 8);
    }
}
