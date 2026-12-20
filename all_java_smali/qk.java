package com.yandex.mobile.ads.impl;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qk implements qs {
    private final yj a;
    private final yk b;
    private final String c;
    private String d;
    private op e;
    private int f;
    private int g;
    private boolean h;
    private long i;
    private le j;
    private int k;
    private long l;

    @Override // com.yandex.mobile.ads.impl.qs
    public final void b() {
    }

    public qk() {
        this(null);
    }

    public qk(String str) {
        yj yjVar = new yj(new byte[128]);
        this.a = yjVar;
        this.b = new yk(yjVar.a);
        this.f = 0;
        this.c = str;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a() {
        this.f = 0;
        this.g = 0;
        this.h = false;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(od odVar, rl.d dVar) {
        dVar.a();
        this.d = dVar.c();
        this.e = odVar.a(dVar.b());
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(long j, int i) {
        this.l = j;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(yk ykVar) {
        boolean z;
        while (ykVar.b() > 0) {
            int i = this.f;
            if (i == 0) {
                while (true) {
                    if (ykVar.b() <= 0) {
                        z = false;
                        break;
                    }
                    if (!this.h) {
                        this.h = ykVar.g() == 11;
                    } else {
                        int iG = ykVar.g();
                        if (iG == 119) {
                            this.h = false;
                            z = true;
                            break;
                        }
                        this.h = iG == 11;
                    }
                }
                if (z) {
                    this.f = 1;
                    this.b.a[0] = Ascii.VT;
                    this.b.a[1] = 119;
                    this.g = 2;
                }
            } else if (i == 1) {
                byte[] bArr = this.b.a;
                int iMin = Math.min(ykVar.b(), 128 - this.g);
                ykVar.a(bArr, this.g, iMin);
                int i2 = this.g + iMin;
                this.g = i2;
                if (i2 == 128) {
                    this.a.a(0);
                    ma.a aVarA = ma.a(this.a);
                    if (this.j == null || aVarA.d != this.j.v || aVarA.c != this.j.w || aVarA.a != this.j.i) {
                        le leVarA = le.a(this.d, aVarA.a, -1, -1, aVarA.d, aVarA.c, null, null, this.c);
                        this.j = leVarA;
                        this.e.a(leVarA);
                    }
                    this.k = aVarA.e;
                    this.i = (((long) aVarA.f) * 1000000) / ((long) this.j.w);
                    this.b.c(0);
                    this.e.a(this.b, 128);
                    this.f = 2;
                }
            } else if (i == 2) {
                int iMin2 = Math.min(ykVar.b(), this.k - this.g);
                this.e.a(ykVar, iMin2);
                int i3 = this.g + iMin2;
                this.g = i3;
                int i4 = this.k;
                if (i3 == i4) {
                    this.e.a(this.l, 1, i4, 0, null);
                    this.l += this.i;
                    this.f = 0;
                }
            }
        }
    }
}
