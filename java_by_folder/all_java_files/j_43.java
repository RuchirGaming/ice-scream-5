package com.fyber.inneractive.sdk.player.c.d.e;

import com.fyber.inneractive.sdk.player.c.l;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class j extends h {
    private a a;
    private int d;
    private boolean e;
    private k.d f;
    private k.b g;

    j() {
    }

    public static boolean b(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        try {
            return k.a(1, kVar, true);
        } catch (l unused) {
            return false;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.e.h
    protected final void a(boolean z) {
        super.a(z);
        if (z) {
            this.a = null;
            this.f = null;
            this.g = null;
        }
        this.d = 0;
        this.e = false;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.e.h
    protected final void c(long j) {
        super.c(j);
        this.e = j != 0;
        k.d dVar = this.f;
        this.d = dVar != null ? dVar.g : 0;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.e.h
    protected final long a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        int i;
        if ((kVar.a[0] & 1) == 1) {
            return -1L;
        }
        byte b = kVar.a[0];
        a aVar = this.a;
        if (!aVar.d[(b >> 1) & (255 >>> (8 - aVar.e))].a) {
            i = aVar.a.g;
        } else {
            i = aVar.a.h;
        }
        long j = this.e ? (this.d + i) / 4 : 0;
        kVar.b(kVar.c + 4);
        kVar.a[kVar.c - 4] = (byte) (j & 255);
        kVar.a[kVar.c - 3] = (byte) ((j >>> 8) & 255);
        kVar.a[kVar.c - 2] = (byte) ((j >>> 16) & 255);
        kVar.a[kVar.c - 1] = (byte) ((j >>> 24) & 255);
        this.e = true;
        this.d = i;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0226 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x0228  */
    @Override // com.fyber.inneractive.sdk.player.c.d.e.h
    protected final boolean a(com.fyber.inneractive.sdk.player.c.k.k kVar, long j, h.a aVar) throws InterruptedException, IOException {
        a aVar2;
        long jFloor;
        if (this.a != null) {
            return false;
        }
        if (this.f != null) {
            if (this.g != null) {
                byte[] bArr = new byte[kVar.c];
                System.arraycopy(kVar.a, 0, bArr, 0, kVar.c);
                int i = this.f.b;
                k.a(5, kVar, false);
                int iD = kVar.d() + 1;
                i iVar = new i(kVar.a);
                iVar.b(kVar.b * 8);
                int i2 = 0;
                while (i2 < iD) {
                    if (iVar.a(24) != 5653314) {
                        throw new l("expected code book to start with [0x56, 0x43, 0x42] at " + ((iVar.a * 8) + iVar.b));
                    }
                    int iA = iVar.a(16);
                    int iA2 = iVar.a(24);
                    long[] jArr = new long[iA2];
                    boolean zA = iVar.a();
                    long j2 = 0;
                    if (!zA) {
                        boolean zA2 = iVar.a();
                        int i3 = 0;
                        while (i3 < iA2) {
                            if (zA2 && !iVar.a()) {
                                jArr[i3] = j2;
                            } else {
                                jArr[i3] = iVar.a(5) + 1;
                            }
                            i3++;
                            j2 = 0;
                        }
                    } else {
                        int iA3 = iVar.a(5) + 1;
                        int i4 = 0;
                        while (i4 < iA2) {
                            int iA4 = iVar.a(k.a(iA2 - i4));
                            int i5 = i4;
                            int i6 = 0;
                            while (i6 < iA4 && i5 < iA2) {
                                jArr[i5] = iA3;
                                i5++;
                                i6++;
                                iD = iD;
                            }
                            iA3++;
                            i4 = i5;
                            iD = iD;
                        }
                    }
                    int i7 = iD;
                    int iA5 = iVar.a(4);
                    if (iA5 > 2) {
                        throw new l("lookup type greater than 2 not decodable: " + iA5);
                    }
                    if (iA5 == 1 || iA5 == 2) {
                        iVar.b(32);
                        iVar.b(32);
                        int iA6 = iVar.a(4) + 1;
                        iVar.b(1);
                        if (iA5 != 1) {
                            jFloor = iA2 * iA;
                        } else if (iA != 0) {
                            double d = iA;
                            Double.isNaN(d);
                            jFloor = (long) Math.floor(Math.pow(iA2, 1.0d / d));
                        } else {
                            jFloor = 0;
                        }
                        iVar.b((int) (jFloor * ((long) iA6)));
                    }
                    new k.a(iA, iA2, jArr, iA5, zA);
                    i2++;
                    iD = i7;
                }
                int iA7 = iVar.a(6) + 1;
                for (int i8 = 0; i8 < iA7; i8++) {
                    if (iVar.a(16) != 0) {
                        throw new l("placeholder of time domain transforms not zeroed out");
                    }
                }
                k.c(iVar);
                k.b(iVar);
                k.a(i, iVar);
                k.c[] cVarArrA = k.a(iVar);
                if (iVar.a()) {
                    aVar2 = new a(this.f, this.g, bArr, cVarArrA, k.a(cVarArrA.length - 1));
                } else {
                    throw new l("framing bit after modes not set as expected");
                }
            } else {
                k.a(3, kVar, false);
                String strE = kVar.e((int) kVar.i());
                int length = strE.length() + 11;
                long jI = kVar.i();
                String[] strArr = new String[(int) jI];
                int length2 = length + 4;
                for (int i9 = 0; i9 < jI; i9++) {
                    strArr[i9] = kVar.e((int) kVar.i());
                    length2 = length2 + 4 + strArr[i9].length();
                }
                if ((kVar.d() & 1) != 0) {
                    this.g = new k.b(strE, strArr, length2 + 1);
                } else {
                    throw new l("framing bit expected to be set");
                }
            }
            this.a = aVar2;
            if (aVar2 == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.a.a.j);
            arrayList.add(this.a.c);
            aVar.a = com.fyber.inneractive.sdk.player.c.h.a(null, MimeTypes.AUDIO_VORBIS, this.a.a.e, -1, this.a.a.b, (int) this.a.a.c, arrayList, null, null);
            return true;
        }
        k.a(1, kVar, false);
        long jI2 = kVar.i();
        int iD2 = kVar.d();
        long jI3 = kVar.i();
        int iK = kVar.k();
        int iK2 = kVar.k();
        int iK3 = kVar.k();
        int iD3 = kVar.d();
        this.f = new k.d(jI2, iD2, jI3, iK, iK2, iK3, (int) Math.pow(2.0d, iD3 & 15), (int) Math.pow(2.0d, (iD3 & PsExtractor.VIDEO_STREAM_MASK) >> 4), (kVar.d() & 1) > 0, Arrays.copyOf(kVar.a, kVar.c));
        aVar2 = null;
        this.a = aVar2;
        if (aVar2 == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.a.a.j);
        arrayList2.add(this.a.c);
        aVar.a = com.fyber.inneractive.sdk.player.c.h.a(null, MimeTypes.AUDIO_VORBIS, this.a.a.e, -1, this.a.a.b, (int) this.a.a.c, arrayList2, null, null);
        return true;
    }

    static final class a {
        public final k.d a;
        public final k.b b;
        public final byte[] c;
        public final k.c[] d;
        public final int e;

        public a(k.d dVar, k.b bVar, byte[] bArr, k.c[] cVarArr, int i) {
            this.a = dVar;
            this.b = bVar;
            this.c = bArr;
            this.d = cVarArr;
            this.e = i;
        }
    }
}
