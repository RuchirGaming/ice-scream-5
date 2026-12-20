package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.mp4.Sniffer;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zztl {
    private static final int[] zza = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Atom.TYPE_avc1, Atom.TYPE_hvc1, Atom.TYPE_hev1, Atom.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, Sniffer.BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean zza(zzps zzpsVar) throws IOException {
        return zzc(zzpsVar, true, false);
    }

    public static boolean zzb(zzps zzpsVar, boolean z) throws IOException {
        return zzc(zzpsVar, false, false);
    }

    private static boolean zzc(zzps zzpsVar, boolean z, boolean z2) throws IOException {
        boolean z3;
        long jZzo = zzpsVar.zzo();
        long j = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        long j2 = -1;
        if (jZzo != -1 && jZzo <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j = jZzo;
        }
        int i = (int) j;
        zzahd zzahdVar = new zzahd(64);
        boolean z4 = false;
        int i2 = 0;
        boolean z5 = false;
        while (true) {
            if (i2 < i) {
                zzahdVar.zza(8);
                if (zzpsVar.zzh(zzahdVar.zzi(), z4 ? 1 : 0, 8, true)) {
                    long jZzt = zzahdVar.zzt();
                    int iZzv = zzahdVar.zzv();
                    int i3 = 16;
                    if (jZzt == 1) {
                        zzpsVar.zzi(zzahdVar.zzi(), 8, 8);
                        zzahdVar.zzf(16);
                        jZzt = zzahdVar.zzx();
                    } else {
                        if (jZzt == 0) {
                            long jZzo2 = zzpsVar.zzo();
                            if (jZzo2 != j2) {
                                jZzt = 8 + (jZzo2 - zzpsVar.zzm());
                            }
                        }
                        i3 = 8;
                    }
                    long j3 = i3;
                    if (jZzt < j3) {
                        return z4;
                    }
                    i2 += i3;
                    if (iZzv == 1836019574) {
                        i += (int) jZzt;
                        if (jZzo != -1 && i > jZzo) {
                            i = (int) jZzo;
                        }
                        j2 = -1;
                    } else {
                        if (iZzv == 1836019558 || iZzv == 1836475768) {
                            z3 = true;
                            return z5 && z == z3;
                        }
                        long j4 = jZzo;
                        if ((((long) i2) + jZzt) - j3 < i) {
                            int i4 = (int) (jZzt - j3);
                            i2 += i4;
                            if (iZzv == 1718909296) {
                                if (i4 < 8) {
                                    return false;
                                }
                                zzahdVar.zza(i4);
                                zzpsVar.zzi(zzahdVar.zzi(), 0, i4);
                                int i5 = i4 >> 2;
                                for (int i6 = 0; i6 < i5; i6++) {
                                    if (i6 != 1) {
                                        int iZzv2 = zzahdVar.zzv();
                                        if ((iZzv2 >>> 8) != 3368816) {
                                            if (iZzv2 == 1751476579) {
                                                iZzv2 = Sniffer.BRAND_HEIC;
                                            }
                                            int[] iArr = zza;
                                            int i7 = 0;
                                            while (true) {
                                                if (i7 >= 29) {
                                                    continue;
                                                } else if (iArr[i7] != iZzv2) {
                                                    i7++;
                                                }
                                            }
                                        }
                                        z5 = true;
                                        break;
                                    }
                                    zzahdVar.zzk(4);
                                }
                                if (!z5) {
                                    return false;
                                }
                            } else if (i4 != 0) {
                                zzpsVar.zzk(i4);
                            }
                            j2 = -1;
                            jZzo = j4;
                            z4 = false;
                        }
                    }
                }
            }
            z3 = false;
            if (z5) {
                return false;
            }
        }
    }
}
