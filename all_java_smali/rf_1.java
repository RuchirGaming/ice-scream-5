package com.yandex.mobile.ads.impl;

import androidx.core.view.InputDeviceCompat;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class rf implements rl {
    private final re a;
    private final yk b = new yk(32);
    private int c;
    private int d;
    private boolean e;
    private boolean f;

    public rf(re reVar) {
        this.a = reVar;
    }

    @Override // com.yandex.mobile.ads.impl.rl
    public final void a(yu yuVar, od odVar, rl.d dVar) {
        this.a.a(yuVar, odVar, dVar);
        this.f = true;
    }

    @Override // com.yandex.mobile.ads.impl.rl
    public final void a() {
        this.f = true;
    }

    @Override // com.yandex.mobile.ads.impl.rl
    public final void a(yk ykVar, int i) {
        int iD;
        boolean z = (i & 1) != 0;
        if (z) {
            iD = ykVar.d() + ykVar.g();
        } else {
            iD = 0;
        }
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            ykVar.c(iD);
            this.d = 0;
        }
        while (ykVar.b() > 0) {
            int i2 = this.d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iG = ykVar.g();
                    ykVar.c(ykVar.d() - 1);
                    if (iG == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(ykVar.b(), 3 - this.d);
                ykVar.a(this.b.a, this.d, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    this.b.a(3);
                    this.b.d(1);
                    int iG2 = this.b.g();
                    int iG3 = this.b.g();
                    this.e = (iG2 & 128) != 0;
                    this.c = (((iG2 & 15) << 8) | iG3) + 3;
                    if (this.b.a.length < this.c) {
                        byte[] bArr = this.b.a;
                        this.b.a(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(this.c, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.b.a, 0, 3);
                    }
                }
            } else {
                int iMin2 = Math.min(ykVar.b(), this.c - this.d);
                ykVar.a(this.b.a, this.d, iMin2);
                int i4 = this.d + iMin2;
                this.d = i4;
                int i5 = this.c;
                if (i4 != i5) {
                    continue;
                } else {
                    if (this.e) {
                        if (yw.b(this.b.a, this.c, -1) != 0) {
                            this.f = true;
                            return;
                        }
                        this.b.a(this.c - 4);
                    } else {
                        this.b.a(i5);
                    }
                    this.a.a(this.b);
                    this.d = 0;
                }
            }
        }
    }
}
