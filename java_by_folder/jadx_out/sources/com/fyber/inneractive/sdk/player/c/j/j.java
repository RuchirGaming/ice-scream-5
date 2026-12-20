package com.fyber.inneractive.sdk.player.c.j;

import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class j implements b {
    private final boolean a;
    private final int b;
    private final byte[] c;
    private final a[] d;
    private int e;
    private int f;
    private int g;
    private a[] h;

    public j() {
        this((byte) 0);
    }

    private j(byte b) {
        com.fyber.inneractive.sdk.player.c.k.a.a(true);
        com.fyber.inneractive.sdk.player.c.k.a.a(true);
        this.a = true;
        this.b = 65536;
        this.g = 0;
        this.h = new a[100];
        this.c = null;
        this.d = new a[1];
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

    @Override // com.fyber.inneractive.sdk.player.c.j.b
    public final synchronized a a() {
        a aVar;
        this.f++;
        if (this.g > 0) {
            a[] aVarArr = this.h;
            int i = this.g - 1;
            this.g = i;
            aVar = aVarArr[i];
            this.h[i] = null;
        } else {
            aVar = new a(new byte[this.b]);
        }
        return aVar;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.b
    public final synchronized void a(a aVar) {
        this.d[0] = aVar;
        a(this.d);
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.b
    public final synchronized void a(a[] aVarArr) {
        if (this.g + aVarArr.length >= this.h.length) {
            this.h = (a[]) Arrays.copyOf(this.h, Math.max(this.h.length * 2, this.g + aVarArr.length));
        }
        for (a aVar : aVarArr) {
            com.fyber.inneractive.sdk.player.c.k.a.a(aVar.a == this.c || aVar.a.length == this.b);
            a[] aVarArr2 = this.h;
            int i = this.g;
            this.g = i + 1;
            aVarArr2[i] = aVar;
        }
        this.f -= aVarArr.length;
        notifyAll();
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.b
    public final synchronized void b() {
        int i = 0;
        int iMax = Math.max(0, com.fyber.inneractive.sdk.player.c.k.t.a(this.e, this.b) - this.f);
        if (iMax >= this.g) {
            return;
        }
        if (this.c != null) {
            int i2 = this.g - 1;
            while (i <= i2) {
                a aVar = this.h[i];
                if (aVar.a == this.c) {
                    i++;
                } else {
                    a aVar2 = this.h[i2];
                    if (aVar2.a != this.c) {
                        i2--;
                    } else {
                        this.h[i] = aVar2;
                        this.h[i2] = aVar;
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

    @Override // com.fyber.inneractive.sdk.player.c.j.b
    public final int c() {
        return this.b;
    }
}
