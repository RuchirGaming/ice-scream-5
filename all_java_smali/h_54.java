package com.fyber.inneractive.sdk.player.c.d.d;

import android.support.v4.media.session.PlaybackStateCompat;
import com.fyber.inneractive.sdk.player.c.k.t;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class h {
    private static final int[] a = {t.e("isom"), t.e("iso2"), t.e("iso3"), t.e("iso4"), t.e("iso5"), t.e("iso6"), t.e("avc1"), t.e("hvc1"), t.e("hev1"), t.e("mp41"), t.e("mp42"), t.e("3g2a"), t.e("3g2b"), t.e("3gr6"), t.e("3gs6"), t.e("3ge6"), t.e("3gg6"), t.e("M4V "), t.e("M4A "), t.e("f4v "), t.e("kddi"), t.e("M4VP"), t.e("qt  "), t.e("MSNV")};

    public static boolean a(com.fyber.inneractive.sdk.player.c.d.g gVar) throws InterruptedException, IOException {
        return a(gVar, true);
    }

    public static boolean b(com.fyber.inneractive.sdk.player.c.d.g gVar) throws InterruptedException, IOException {
        return a(gVar, false);
    }

    private static boolean a(com.fyber.inneractive.sdk.player.c.d.g gVar, boolean z) throws InterruptedException, IOException {
        boolean z2;
        boolean z3;
        long jD = gVar.d();
        if (jD == -1 || jD > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            jD = 4096;
        }
        int i = (int) jD;
        com.fyber.inneractive.sdk.player.c.k.k kVar = new com.fyber.inneractive.sdk.player.c.k.k(64);
        int i2 = 0;
        boolean z4 = false;
        while (true) {
            if (i2 < i) {
                kVar.a(8);
                gVar.c(kVar.a, 0, 8);
                long jH = kVar.h();
                int iJ = kVar.j();
                int i3 = 16;
                if (jH == 1) {
                    gVar.c(kVar.a, 8, 8);
                    kVar.b(16);
                    jH = kVar.p();
                } else {
                    i3 = 8;
                }
                long j = i3;
                if (jH < j) {
                    return false;
                }
                i2 += i3;
                if (iJ != a.B) {
                    if (iJ == a.K || iJ == a.M) {
                        z2 = true;
                        return !z4 && z == z2;
                    }
                    if ((((long) i2) + jH) - j < i) {
                        int i4 = (int) (jH - j);
                        i2 += i4;
                        if (iJ == a.a) {
                            if (i4 < 8) {
                                return false;
                            }
                            kVar.a(i4);
                            gVar.c(kVar.a, 0, i4);
                            int i5 = i4 / 4;
                            for (int i6 = 0; i6 < i5; i6++) {
                                if (i6 == 1) {
                                    kVar.d(4);
                                } else {
                                    int iJ2 = kVar.j();
                                    if ((iJ2 >>> 8) == t.e("3gp")) {
                                        z3 = true;
                                        break;
                                    }
                                    int[] iArr = a;
                                    int length = iArr.length;
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 >= length) {
                                            z3 = false;
                                            break;
                                        }
                                        if (iArr[i7] == iJ2) {
                                            z3 = true;
                                            break;
                                        }
                                        i7++;
                                    }
                                    if (z3) {
                                        z4 = true;
                                        break;
                                    }
                                }
                            }
                            if (!z4) {
                                return false;
                            }
                        } else if (i4 != 0) {
                            gVar.c(i4);
                        }
                    }
                }
            }
            z2 = false;
            if (z4) {
            }
        }
    }
}
