package com.fyber.inneractive.sdk.player.c.d.e;

import com.fyber.inneractive.sdk.player.c.k.t;
import com.fyber.inneractive.sdk.player.c.l;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class e {
    private static final int k = t.e("OggS");
    public int a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final int[] j = new int[255];
    private final com.fyber.inneractive.sdk.player.c.k.k l = new com.fyber.inneractive.sdk.player.c.k.k(255);

    e() {
    }

    public final void a() {
        this.a = 0;
        this.b = 0;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }

    public final boolean a(com.fyber.inneractive.sdk.player.c.d.g gVar, boolean z) throws InterruptedException, IOException {
        this.l.a();
        a();
        if (!(gVar.d() == -1 || gVar.d() - gVar.b() >= 27) || !gVar.b(this.l.a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        }
        if (this.l.h() != k) {
            if (z) {
                return false;
            }
            throw new l("expected OggS capture pattern at begin of page");
        }
        int iD = this.l.d();
        this.a = iD;
        if (iD != 0) {
            if (z) {
                return false;
            }
            throw new l("unsupported bit stream revision");
        }
        this.b = this.l.d();
        com.fyber.inneractive.sdk.player.c.k.k kVar = this.l;
        byte[] bArr = kVar.a;
        int i = kVar.b;
        kVar.b = i + 1;
        long j = ((long) bArr[i]) & 255;
        byte[] bArr2 = kVar.a;
        int i2 = kVar.b;
        kVar.b = i2 + 1;
        long j2 = j | ((((long) bArr2[i2]) & 255) << 8);
        byte[] bArr3 = kVar.a;
        int i3 = kVar.b;
        kVar.b = i3 + 1;
        long j3 = j2 | ((((long) bArr3[i3]) & 255) << 16);
        byte[] bArr4 = kVar.a;
        int i4 = kVar.b;
        kVar.b = i4 + 1;
        long j4 = j3 | ((((long) bArr4[i4]) & 255) << 24);
        byte[] bArr5 = kVar.a;
        int i5 = kVar.b;
        kVar.b = i5 + 1;
        long j5 = j4 | ((((long) bArr5[i5]) & 255) << 32);
        byte[] bArr6 = kVar.a;
        int i6 = kVar.b;
        kVar.b = i6 + 1;
        long j6 = j5 | ((((long) bArr6[i6]) & 255) << 40);
        byte[] bArr7 = kVar.a;
        int i7 = kVar.b;
        kVar.b = i7 + 1;
        long j7 = j6 | ((((long) bArr7[i7]) & 255) << 48);
        byte[] bArr8 = kVar.a;
        int i8 = kVar.b;
        kVar.b = i8 + 1;
        this.c = j7 | ((255 & ((long) bArr8[i8])) << 56);
        this.d = this.l.i();
        this.e = this.l.i();
        this.f = this.l.i();
        int iD2 = this.l.d();
        this.g = iD2;
        this.h = iD2 + 27;
        this.l.a();
        gVar.c(this.l.a, 0, this.g);
        for (int i9 = 0; i9 < this.g; i9++) {
            this.j[i9] = this.l.d();
            this.i += this.j[i9];
        }
        return true;
    }
}
