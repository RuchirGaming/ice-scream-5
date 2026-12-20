package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzang {
    private static final int[] zza = {zzarj.zzl("isom"), zzarj.zzl("iso2"), zzarj.zzl("iso3"), zzarj.zzl("iso4"), zzarj.zzl("iso5"), zzarj.zzl("iso6"), zzarj.zzl("avc1"), zzarj.zzl("hvc1"), zzarj.zzl("hev1"), zzarj.zzl("mp41"), zzarj.zzl("mp42"), zzarj.zzl("3g2a"), zzarj.zzl("3g2b"), zzarj.zzl("3gr6"), zzarj.zzl("3gs6"), zzarj.zzl("3ge6"), zzarj.zzl("3gg6"), zzarj.zzl("M4V "), zzarj.zzl("M4A "), zzarj.zzl("f4v "), zzarj.zzl("kddi"), zzarj.zzl("M4VP"), zzarj.zzl("qt  "), zzarj.zzl("MSNV")};

    public static boolean zza(zzalt zzaltVar) throws InterruptedException, IOException {
        return zzc(zzaltVar, true);
    }

    public static boolean zzb(zzalt zzaltVar) throws InterruptedException, IOException {
        return zzc(zzaltVar, false);
    }

    private static boolean zzc(zzalt zzaltVar, boolean z) throws InterruptedException, IOException {
        boolean z2;
        long jZzi = zzaltVar.zzi();
        if (jZzi == -1 || jZzi > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            jZzi = 4096;
        }
        int i = (int) jZzi;
        zzarc zzarcVar = new zzarc(64);
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            if (i2 < i) {
                zzarcVar.zza(8);
                zzaltVar.zze(zzarcVar.zza, 0, 8, false);
                long jZzp = zzarcVar.zzp();
                int iZzr = zzarcVar.zzr();
                int i3 = 16;
                if (jZzp == 1) {
                    zzaltVar.zze(zzarcVar.zza, 8, 8, false);
                    zzarcVar.zzf(16);
                    jZzp = zzarcVar.zzv();
                } else {
                    i3 = 8;
                }
                long j = i3;
                if (jZzp < j) {
                    return false;
                }
                i2 += i3;
                if (iZzr != zzamp.zzE) {
                    if (iZzr == zzamp.zzN || iZzr == zzamp.zzP) {
                        z2 = true;
                        return !z3 && z == z2;
                    }
                    if ((((long) i2) + jZzp) - j < i) {
                        int i4 = (int) (jZzp - j);
                        i2 += i4;
                        if (iZzr == zzamp.zzd) {
                            if (i4 < 8) {
                                return false;
                            }
                            zzarcVar.zza(i4);
                            zzaltVar.zze(zzarcVar.zza, 0, i4, false);
                            int i5 = i4 >> 2;
                            for (int i6 = 0; i6 < i5; i6++) {
                                if (i6 != 1) {
                                    int iZzr2 = zzarcVar.zzr();
                                    if ((iZzr2 >>> 8) != zzarj.zzl("3gp")) {
                                        int[] iArr = zza;
                                        int length = iArr.length;
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 >= 24) {
                                                continue;
                                            } else if (iArr[i7] != iZzr2) {
                                                i7++;
                                            }
                                        }
                                    }
                                    z3 = true;
                                    break;
                                }
                                zzarcVar.zzj(4);
                            }
                            if (!z3) {
                                return false;
                            }
                        } else if (i4 != 0) {
                            zzaltVar.zzf(i4, false);
                        }
                    }
                }
            }
            z2 = false;
            if (z3) {
            }
        }
    }
}
