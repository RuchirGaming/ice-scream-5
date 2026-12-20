package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.mp4.Sniffer;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class pv {
    private static final int[] a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, Sniffer.BRAND_QUICKTIME, 1297305174, 1684175153};

    public static boolean a(oc ocVar) throws InterruptedException, IOException {
        return a(ocVar, true);
    }

    public static boolean b(oc ocVar) throws InterruptedException, IOException {
        return a(ocVar, false);
    }

    private static boolean a(oc ocVar, boolean z) throws InterruptedException, IOException {
        boolean z2;
        long jD = ocVar.d();
        long j = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        long j2 = -1;
        if (jD != -1 && jD <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j = jD;
        }
        int i = (int) j;
        yk ykVar = new yk(64);
        boolean z3 = false;
        int i2 = 0;
        boolean z4 = false;
        while (true) {
            if (i2 < i) {
                ykVar.a(8);
                ocVar.d(ykVar.a, z3 ? 1 : 0, 8);
                long jM = ykVar.m();
                int iO = ykVar.o();
                int i3 = 16;
                if (jM == 1) {
                    ocVar.d(ykVar.a, 8, 8);
                    ykVar.b(16);
                    jM = ykVar.q();
                } else {
                    if (jM == 0) {
                        long jD2 = ocVar.d();
                        if (jD2 != j2) {
                            jM = 8 + (jD2 - ocVar.b());
                        }
                    }
                    i3 = 8;
                }
                long j3 = i3;
                if (jM < j3) {
                    return z3;
                }
                i2 += i3;
                if (iO == 1836019574) {
                    i += (int) jM;
                    if (jD != -1 && i > jD) {
                        i = (int) jD;
                    }
                    j2 = -1;
                } else {
                    if (iO == 1836019558 || iO == 1836475768) {
                        z2 = true;
                        return z4 && z == z2;
                    }
                    long j4 = jD;
                    if ((((long) i2) + jM) - j3 < i) {
                        int i4 = (int) (jM - j3);
                        i2 += i4;
                        if (iO == 1718909296) {
                            if (i4 < 8) {
                                return false;
                            }
                            ykVar.a(i4);
                            ocVar.d(ykVar.a, 0, i4);
                            int i5 = i4 / 4;
                            for (int i6 = 0; i6 < i5; i6++) {
                                if (i6 == 1) {
                                    ykVar.d(4);
                                } else if (a(ykVar.o())) {
                                    z4 = true;
                                    break;
                                }
                            }
                            if (!z4) {
                                return false;
                            }
                        } else if (i4 != 0) {
                            ocVar.c(i4);
                        }
                        j2 = -1;
                        jD = j4;
                        z3 = false;
                    }
                }
            }
            z2 = false;
            if (z4) {
                return false;
            }
        }
    }

    private static boolean a(int i) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        for (int i2 : a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
