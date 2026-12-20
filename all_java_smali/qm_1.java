package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qm implements qs {
    private final yj a;
    private final yk b;
    private final String c;
    private String d;
    private op e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private long j;
    private le k;
    private int l;
    private long m;

    @Override // com.yandex.mobile.ads.impl.qs
    public final void b() {
    }

    public qm() {
        this(null);
    }

    public qm(String str) {
        yj yjVar = new yj(new byte[16]);
        this.a = yjVar;
        this.b = new yk(yjVar.a);
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.i = false;
        this.c = str;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a() {
        this.f = 0;
        this.g = 0;
        this.h = false;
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
        this.m = j;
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
                        this.h = ykVar.g() == 172;
                    } else {
                        int iG = ykVar.g();
                        this.h = iG == 172;
                        if (iG == 64 || iG == 65) {
                            this.i = iG == 65;
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    this.f = 1;
                    this.b.a[0] = -84;
                    this.b.a[1] = (byte) (this.i ? 65 : 64);
                    this.g = 2;
                }
            } else if (i == 1) {
                byte[] bArr = this.b.a;
                int iMin = Math.min(ykVar.b(), 16 - this.g);
                ykVar.a(bArr, this.g, iMin);
                int i2 = this.g + iMin;
                this.g = i2;
                if (i2 == 16) {
                    this.a.a(0);
                    mb.a aVarA = mb.a(this.a);
                    if (this.k == null || aVarA.c != this.k.v || aVarA.b != this.k.w || !MimeTypes.AUDIO_AC4.equals(this.k.i)) {
                        le leVarA = le.a(this.d, MimeTypes.AUDIO_AC4, -1, -1, aVarA.c, aVarA.b, null, null, this.c);
                        this.k = leVarA;
                        this.e.a(leVarA);
                    }
                    this.l = aVarA.d;
                    this.j = (((long) aVarA.e) * 1000000) / ((long) this.k.w);
                    this.b.c(0);
                    this.e.a(this.b, 16);
                    this.f = 2;
                }
            } else if (i == 2) {
                int iMin2 = Math.min(ykVar.b(), this.l - this.g);
                this.e.a(ykVar, iMin2);
                int i3 = this.g + iMin2;
                this.g = i3;
                int i4 = this.l;
                if (i3 == i4) {
                    this.e.a(this.m, 1, i4, 0, null);
                    this.m += this.j;
                    this.f = 0;
                }
            }
        }
    }
}
