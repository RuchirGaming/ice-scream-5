package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qy implements qs {
    private final yk a;
    private final ol b;
    private final String c;
    private String d;
    private op e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private long j;
    private int k;
    private long l;

    @Override // com.yandex.mobile.ads.impl.qs
    public final void b() {
    }

    public qy() {
        this(null);
    }

    public qy(String str) {
        this.f = 0;
        yk ykVar = new yk(4);
        this.a = ykVar;
        ykVar.a[0] = -1;
        this.b = new ol();
        this.c = str;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a() {
        this.f = 0;
        this.g = 0;
        this.i = false;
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
        while (ykVar.b() > 0) {
            int i = this.f;
            if (i == 0) {
                byte[] bArr = ykVar.a;
                int iD = ykVar.d();
                int iC = ykVar.c();
                while (true) {
                    if (iD < iC) {
                        boolean z = (bArr[iD] & 255) == 255;
                        boolean z2 = this.i && (bArr[iD] & 224) == 224;
                        this.i = z;
                        if (z2) {
                            ykVar.c(iD + 1);
                            this.i = false;
                            this.a.a[1] = bArr[iD];
                            this.g = 2;
                            this.f = 1;
                            break;
                        }
                        iD++;
                    } else {
                        ykVar.c(iC);
                        break;
                    }
                }
            } else if (i == 1) {
                int iMin = Math.min(ykVar.b(), 4 - this.g);
                ykVar.a(this.a.a, this.g, iMin);
                int i2 = this.g + iMin;
                this.g = i2;
                if (i2 >= 4) {
                    this.a.c(0);
                    if (!ol.a(this.a.o(), this.b)) {
                        this.g = 0;
                        this.f = 1;
                    } else {
                        this.k = this.b.c;
                        if (!this.h) {
                            this.j = (((long) this.b.g) * 1000000) / ((long) this.b.d);
                            this.e.a(le.a(this.d, this.b.b, -1, 4096, this.b.e, this.b.d, null, null, this.c));
                            this.h = true;
                        }
                        this.a.c(0);
                        this.e.a(this.a, 4);
                        this.f = 2;
                    }
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(ykVar.b(), this.k - this.g);
                this.e.a(ykVar, iMin2);
                int i3 = this.g + iMin2;
                this.g = i3;
                int i4 = this.k;
                if (i3 >= i4) {
                    this.e.a(this.l, 1, i4, 0, null);
                    this.l += this.j;
                    this.g = 0;
                    this.f = 0;
                }
            }
        }
    }
}
