package com.google.android.gms.internal.ads;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzark {
    public final List<byte[]> zza;
    public final int zzb;
    public final float zzc;

    private zzark(List<byte[]> list, int i, int i2, int i3, float f) {
        this.zza = list;
        this.zzb = i;
        this.zzc = f;
    }

    public static zzark zza(zzarc zzarcVar) throws zzajw {
        int i;
        int i2;
        float f;
        int iZzd;
        int i3;
        try {
            zzarcVar.zzj(4);
            int i4 = 1;
            int iZzl = (zzarcVar.zzl() & 3) + 1;
            if (iZzl == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iZzl2 = zzarcVar.zzl() & 31;
            for (int i5 = 0; i5 < iZzl2; i5++) {
                arrayList.add(zzb(zzarcVar));
            }
            int iZzl3 = zzarcVar.zzl();
            for (int i6 = 0; i6 < iZzl3; i6++) {
                arrayList.add(zzb(zzarcVar));
            }
            float f2 = 1.0f;
            if (iZzl2 > 0) {
                zzard zzardVar = new zzard((byte[]) arrayList.get(0), iZzl, ((byte[]) arrayList.get(0)).length);
                zzardVar.zza(8);
                int iZzc = zzardVar.zzc(8);
                zzardVar.zza(16);
                zzardVar.zzd();
                if (iZzc == 100 || iZzc == 110 || iZzc == 122 || iZzc == 244 || iZzc == 44 || iZzc == 83 || iZzc == 86 || iZzc == 118 || iZzc == 128 || iZzc == 138) {
                    iZzd = zzardVar.zzd();
                    if (iZzd == 3) {
                        zzardVar.zzb();
                        i3 = 3;
                    } else {
                        i3 = iZzd;
                    }
                    zzardVar.zzd();
                    zzardVar.zzd();
                    zzardVar.zza(1);
                    if (zzardVar.zzb()) {
                        int i7 = i3 != 3 ? 8 : 12;
                        int i8 = 0;
                        while (i8 < i7) {
                            if (zzardVar.zzb()) {
                                int i9 = i8 < 6 ? 16 : 64;
                                int iZze = 8;
                                int i10 = 8;
                                for (int i11 = 0; i11 < i9; i11++) {
                                    if (iZze != 0) {
                                        iZze = ((zzardVar.zze() + i10) + 256) % 256;
                                    }
                                    if (iZze != 0) {
                                        i10 = iZze;
                                    }
                                }
                            }
                            i8++;
                        }
                    }
                } else {
                    iZzd = 1;
                }
                zzardVar.zzd();
                int iZzd2 = zzardVar.zzd();
                if (iZzd2 == 0) {
                    zzardVar.zzd();
                } else if (iZzd2 == 1) {
                    zzardVar.zzb();
                    zzardVar.zze();
                    zzardVar.zze();
                    long jZzd = zzardVar.zzd();
                    for (int i12 = 0; i12 < jZzd; i12++) {
                        zzardVar.zzd();
                    }
                }
                zzardVar.zzd();
                zzardVar.zza(1);
                int iZzd3 = zzardVar.zzd() + 1;
                int iZzd4 = zzardVar.zzd() + 1;
                boolean zZzb = zzardVar.zzb();
                int i13 = 2 - (zZzb ? 1 : 0);
                int i14 = iZzd4 * i13;
                if (!zZzb) {
                    zzardVar.zza(1);
                }
                zzardVar.zza(1);
                int i15 = iZzd3 * 16;
                int i16 = i14 * 16;
                if (zzardVar.zzb()) {
                    int iZzd5 = zzardVar.zzd();
                    int iZzd6 = zzardVar.zzd();
                    int iZzd7 = zzardVar.zzd();
                    int iZzd8 = zzardVar.zzd();
                    if (iZzd != 0) {
                        int i17 = iZzd == 3 ? 1 : 2;
                        i13 *= iZzd == 1 ? 2 : 1;
                        i4 = i17;
                    }
                    i15 -= (iZzd5 + iZzd6) * i4;
                    i16 -= (iZzd7 + iZzd8) * i13;
                }
                if (zzardVar.zzb() && zzardVar.zzb()) {
                    int iZzc2 = zzardVar.zzc(8);
                    if (iZzc2 == 255) {
                        int iZzc3 = zzardVar.zzc(16);
                        int iZzc4 = zzardVar.zzc(16);
                        if (iZzc3 != 0 && iZzc4 != 0) {
                            f2 = iZzc3 / iZzc4;
                        }
                    } else if (iZzc2 < 17) {
                        f2 = zzara.zzb[iZzc2];
                    } else {
                        StringBuilder sb = new StringBuilder(46);
                        sb.append("Unexpected aspect_ratio_idc value: ");
                        sb.append(iZzc2);
                        Log.w("NalUnitUtil", sb.toString());
                    }
                }
                f = f2;
                i2 = i16;
                i = i15;
            } else {
                i = -1;
                i2 = -1;
                f = 1.0f;
            }
            return new zzark(arrayList, iZzl, i, i2, f);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new zzajw("Error parsing AVC config", e);
        }
    }

    private static byte[] zzb(zzarc zzarcVar) {
        int iZzm = zzarcVar.zzm();
        int iZzg = zzarcVar.zzg();
        zzarcVar.zzj(iZzm);
        return zzaqv.zzb(zzarcVar.zza, iZzg, iZzm);
    }
}
