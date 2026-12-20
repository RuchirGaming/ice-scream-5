package com.fyber.inneractive.sdk.player.c.d;

import com.fyber.inneractive.sdk.player.c.k.t;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class b implements g {
    private static final byte[] a = new byte[4096];
    private final com.fyber.inneractive.sdk.player.c.j.g b;
    private final long c;
    private long d;
    private byte[] e = new byte[65536];
    private int f;
    private int g;

    public b(com.fyber.inneractive.sdk.player.c.j.g gVar, long j, long j2) {
        this.b = gVar;
        this.d = j;
        this.c = j2;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.g
    public final int a(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        int iD = d(bArr, i, i2);
        if (iD == 0) {
            iD = a(bArr, i, i2, 0, true);
        }
        f(iD);
        return iD;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.g
    public final boolean a(byte[] bArr, int i, int i2, boolean z) throws InterruptedException, IOException {
        int iD = d(bArr, i, i2);
        while (iD < i2 && iD != -1) {
            iD = a(bArr, i, i2, iD, z);
        }
        f(iD);
        return iD != -1;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.g
    public final void b(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        a(bArr, i, i2, false);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.g
    public final int a(int i) throws InterruptedException, IOException {
        int iD = d(i);
        if (iD == 0) {
            byte[] bArr = a;
            iD = a(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        f(iD);
        return iD;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.g
    public final boolean b(byte[] bArr, int i, int i2, boolean z) throws InterruptedException, IOException {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.g
    public final void c(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        b(bArr, i, i2, false);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.g
    public final void c(int i) throws InterruptedException, IOException {
        a(i, false);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.g
    public final void a() {
        this.f = 0;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.g
    public final long b() {
        return this.d + ((long) this.f);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.g
    public final long c() {
        return this.d;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.g
    public final long d() {
        return this.c;
    }

    private int d(int i) {
        int iMin = Math.min(this.g, i);
        e(iMin);
        return iMin;
    }

    private int d(byte[] bArr, int i, int i2) {
        int i3 = this.g;
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.e, 0, bArr, i, iMin);
        e(iMin);
        return iMin;
    }

    private void e(int i) {
        int i2 = this.g - i;
        this.g = i2;
        this.f = 0;
        byte[] bArr = this.e;
        if (i2 < bArr.length - 524288) {
            bArr = new byte[i2 + 65536];
        }
        System.arraycopy(this.e, i, bArr, 0, this.g);
        this.e = bArr;
    }

    private int a(byte[] bArr, int i, int i2, int i3, boolean z) throws InterruptedException, IOException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        int iA = this.b.a(bArr, i + i3, i2 - i3);
        if (iA != -1) {
            return i3 + iA;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    private void f(int i) {
        if (i != -1) {
            this.d += (long) i;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.g
    public final void b(int i) throws InterruptedException, IOException {
        int iD = d(i);
        while (iD < i && iD != -1) {
            byte[] bArr = a;
            iD = a(bArr, -iD, Math.min(i, bArr.length + iD), iD, false);
        }
        f(iD);
    }

    private boolean a(int i, boolean z) throws InterruptedException, IOException {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, t.a(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
        int iMin = Math.min(this.g - this.f, i);
        while (iMin < i) {
            iMin = a(this.e, this.f, i, iMin, z);
            if (iMin == -1) {
                return false;
            }
        }
        int i3 = this.f + i;
        this.f = i3;
        this.g = Math.max(this.g, i3);
        return true;
    }
}
