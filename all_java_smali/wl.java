package com.yandex.mobile.ads.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class wl implements wb {
    private final boolean a;
    private final int b;
    private final byte[] c;
    private final wa[] d;
    private int e;
    private int f;
    private int g;
    private wa[] h;

    public wl() {
        this((byte) 0);
    }

    private wl(byte b) {
        xu.a(true);
        xu.a(true);
        this.a = true;
        this.b = 65536;
        this.g = 0;
        this.h = new wa[100];
        this.c = null;
        this.d = new wa[1];
    }

    public final synchronized void d() {
        if (this.a) {
            a(0);
        }
    }

    public final synchronized void a(int i) {
        boolean z = i < this.e;
        this.e = i;
        if (z) {
            b();
        }
    }

    @Override // com.yandex.mobile.ads.impl.wb
    public final synchronized wa a() {
        wa waVar;
        this.f++;
        if (this.g > 0) {
            wa[] waVarArr = this.h;
            int i = this.g - 1;
            this.g = i;
            waVar = waVarArr[i];
            this.h[i] = null;
        } else {
            waVar = new wa(new byte[this.b]);
        }
        return waVar;
    }

    @Override // com.yandex.mobile.ads.impl.wb
    public final synchronized void a(wa waVar) {
        this.d[0] = waVar;
        a(this.d);
    }

    @Override // com.yandex.mobile.ads.impl.wb
    public final synchronized void a(wa[] waVarArr) {
        if (this.g + waVarArr.length >= this.h.length) {
            this.h = (wa[]) Arrays.copyOf(this.h, Math.max(this.h.length * 2, this.g + waVarArr.length));
        }
        for (wa waVar : waVarArr) {
            wa[] waVarArr2 = this.h;
            int i = this.g;
            this.g = i + 1;
            waVarArr2[i] = waVar;
        }
        this.f -= waVarArr.length;
        notifyAll();
    }

    @Override // com.yandex.mobile.ads.impl.wb
    public final synchronized void b() {
        int i = 0;
        int iMax = Math.max(0, yw.a(this.e, this.b) - this.f);
        if (iMax >= this.g) {
            return;
        }
        if (this.c != null) {
            int i2 = this.g - 1;
            while (i <= i2) {
                wa waVar = this.h[i];
                if (waVar.a == this.c) {
                    i++;
                } else {
                    wa waVar2 = this.h[i2];
                    if (waVar2.a != this.c) {
                        i2--;
                    } else {
                        this.h[i] = waVar2;
                        this.h[i2] = waVar;
                        i2--;
                        i++;
                    }
                }
            }
            iMax = Math.max(iMax, i);
            if (iMax >= this.g) {
                return;
            }
        }
        Arrays.fill(this.h, iMax, this.g, (Object) null);
        this.g = iMax;
    }

    public final synchronized int e() {
        return this.f * this.b;
    }

    @Override // com.yandex.mobile.ads.impl.wb
    public final int c() {
        return this.b;
    }
}
