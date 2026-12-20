package com.fyber.inneractive.sdk.player.c.d.f;

import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class n {
    boolean a;
    public byte[] b;
    public int c;
    private final int d;
    private boolean e;

    public n(int i) {
        this.d = i;
        byte[] bArr = new byte[131];
        this.b = bArr;
        bArr[2] = 1;
    }

    public final void a() {
        this.e = false;
        this.a = false;
    }

    public final void a(int i) {
        com.fyber.inneractive.sdk.player.c.k.a.b(!this.e);
        boolean z = i == this.d;
        this.e = z;
        if (z) {
            this.c = 3;
            this.a = false;
        }
    }

    public final void a(byte[] bArr, int i, int i2) {
        if (this.e) {
            int i3 = i2 - i;
            byte[] bArr2 = this.b;
            int length = bArr2.length;
            int i4 = this.c;
            if (length < i4 + i3) {
                this.b = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.b, this.c, i3);
            this.c += i3;
        }
    }

    public final boolean b(int i) {
        if (!this.e) {
            return false;
        }
        this.c -= i;
        this.e = false;
        this.a = true;
        return true;
    }
}
