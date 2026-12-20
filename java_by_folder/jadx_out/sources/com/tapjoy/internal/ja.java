package com.tapjoy.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ja {
    final byte[] a;
    int b;
    int c;
    boolean d;
    boolean e;
    ja f;
    ja g;

    ja() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    ja(ja jaVar) {
        this(jaVar.a, jaVar.b, jaVar.c);
        jaVar.d = true;
    }

    ja(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.e = false;
        this.d = true;
    }

    public final ja a() {
        ja jaVar = this.f;
        if (jaVar == this) {
            jaVar = null;
        }
        ja jaVar2 = this.g;
        jaVar2.f = this.f;
        this.f.g = jaVar2;
        this.f = null;
        this.g = null;
        return jaVar;
    }

    public final ja a(ja jaVar) {
        jaVar.g = this;
        jaVar.f = this.f;
        this.f.g = jaVar;
        this.f = jaVar;
        return jaVar;
    }

    public final void a(ja jaVar, int i) {
        if (!jaVar.e) {
            throw new IllegalArgumentException();
        }
        int i2 = jaVar.c;
        if (i2 + i > 8192) {
            if (jaVar.d) {
                throw new IllegalArgumentException();
            }
            int i3 = jaVar.b;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = jaVar.a;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            jaVar.c -= jaVar.b;
            jaVar.b = 0;
        }
        System.arraycopy(this.a, this.b, jaVar.a, jaVar.c, i);
        jaVar.c += i;
        this.b += i;
    }
}
