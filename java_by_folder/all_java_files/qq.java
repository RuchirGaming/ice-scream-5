package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qq implements qs {
    private final String b;
    private String c;
    private op d;
    private int f;
    private int g;
    private long h;
    private le i;
    private int j;
    private long k;
    private final yk a = new yk(new byte[18]);
    private int e = 0;

    @Override // com.yandex.mobile.ads.impl.qs
    public final void b() {
    }

    public qq(String str) {
        this.b = str;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a() {
        this.e = 0;
        this.f = 0;
        this.g = 0;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(od odVar, rl.d dVar) {
        dVar.a();
        this.c = dVar.c();
        this.d = odVar.a(dVar.b());
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(long j, int i) {
        this.k = j;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(yk ykVar) {
        while (ykVar.b() > 0) {
            int i = this.e;
            boolean z = false;
            if (i == 0) {
                while (ykVar.b() > 0) {
                    int i2 = this.g << 8;
                    this.g = i2;
                    int iG = i2 | ykVar.g();
                    this.g = iG;
                    if (mo.a(iG)) {
                        this.a.a[0] = (byte) ((this.g >> 24) & 255);
                        this.a.a[1] = (byte) ((this.g >> 16) & 255);
                        this.a.a[2] = (byte) ((this.g >> 8) & 255);
                        this.a.a[3] = (byte) (this.g & 255);
                        this.f = 4;
                        this.g = 0;
                        z = true;
                        break;
                    }
                }
                if (z) {
                    this.e = 1;
                }
            } else if (i == 1) {
                byte[] bArr = this.a.a;
                int iMin = Math.min(ykVar.b(), 18 - this.f);
                ykVar.a(bArr, this.f, iMin);
                int i3 = this.f + iMin;
                this.f = i3;
                if (i3 == 18) {
                    byte[] bArr2 = this.a.a;
                    if (this.i == null) {
                        le leVarA = mo.a(bArr2, this.c, this.b);
                        this.i = leVarA;
                        this.d.a(leVarA);
                    }
                    this.j = mo.b(bArr2);
                    this.h = (int) ((((long) mo.a(bArr2)) * 1000000) / ((long) this.i.w));
                    this.a.c(0);
                    this.d.a(this.a, 18);
                    this.e = 2;
                }
            } else if (i == 2) {
                int iMin2 = Math.min(ykVar.b(), this.j - this.f);
                this.d.a(ykVar, iMin2);
                int i4 = this.f + iMin2;
                this.f = i4;
                int i5 = this.j;
                if (i4 == i5) {
                    this.d.a(this.k, 1, i5, 0, null);
                    this.k += this.h;
                    this.e = 0;
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }
}
