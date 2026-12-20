package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class oz extends oy {
    private final yk b;
    private final yk c;
    private int d;
    private boolean e;
    private boolean f;
    private int g;

    public oz(op opVar) {
        super(opVar);
        this.b = new yk(yi.a);
        this.c = new yk(4);
    }

    @Override // com.yandex.mobile.ads.impl.oy
    protected final boolean a(yk ykVar) throws oy.a {
        int iG = ykVar.g();
        int i = (iG >> 4) & 15;
        int i2 = iG & 15;
        if (i2 != 7) {
            throw new oy.a("Video format not supported: ".concat(String.valueOf(i2)));
        }
        this.g = i;
        return i != 5;
    }

    @Override // com.yandex.mobile.ads.impl.oy
    protected final boolean a(yk ykVar, long j) throws lk {
        int iG = ykVar.g();
        long jL = j + (((long) ykVar.l()) * 1000);
        if (iG == 0 && !this.e) {
            yk ykVar2 = new yk(new byte[ykVar.b()]);
            ykVar.a(ykVar2.a, 0, ykVar.b());
            yy yyVarA = yy.a(ykVar2);
            this.d = yyVarA.b;
            this.a.a(le.a(null, MimeTypes.VIDEO_H264, null, yyVarA.c, yyVarA.d, yyVarA.a, yyVarA.e));
            this.e = true;
            return false;
        }
        if (iG != 1 || !this.e) {
            return false;
        }
        int i = this.g == 1 ? 1 : 0;
        if (!this.f && i == 0) {
            return false;
        }
        byte[] bArr = this.c.a;
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        int i2 = 4 - this.d;
        int i3 = 0;
        while (ykVar.b() > 0) {
            ykVar.a(this.c.a, i2, this.d);
            this.c.c(0);
            int iU = this.c.u();
            this.b.c(0);
            this.a.a(this.b, 4);
            this.a.a(ykVar, iU);
            i3 = i3 + 4 + iU;
        }
        this.a.a(jL, i, i3, 0, null);
        this.f = true;
        return true;
    }
}
