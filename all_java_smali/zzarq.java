package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzarq {
    public final List<byte[]> zza;
    public final int zzb;

    private zzarq(List<byte[]> list, int i) {
        this.zza = list;
        this.zzb = i;
    }

    public static zzarq zza(zzarc zzarcVar) throws zzajw {
        try {
            zzarcVar.zzj(21);
            int iZzl = zzarcVar.zzl() & 3;
            int iZzl2 = zzarcVar.zzl();
            int iZzg = zzarcVar.zzg();
            int i = 0;
            for (int i2 = 0; i2 < iZzl2; i2++) {
                zzarcVar.zzj(1);
                int iZzm = zzarcVar.zzm();
                for (int i3 = 0; i3 < iZzm; i3++) {
                    int iZzm2 = zzarcVar.zzm();
                    i += iZzm2 + 4;
                    zzarcVar.zzj(iZzm2);
                }
            }
            zzarcVar.zzi(iZzg);
            byte[] bArr = new byte[i];
            int i4 = 0;
            for (int i5 = 0; i5 < iZzl2; i5++) {
                zzarcVar.zzj(1);
                int iZzm3 = zzarcVar.zzm();
                for (int i6 = 0; i6 < iZzm3; i6++) {
                    int iZzm4 = zzarcVar.zzm();
                    System.arraycopy(zzara.zza, 0, bArr, i4, 4);
                    int i7 = i4 + 4;
                    System.arraycopy(zzarcVar.zza, zzarcVar.zzg(), bArr, i7, iZzm4);
                    i4 = i7 + iZzm4;
                    zzarcVar.zzj(iZzm4);
                }
            }
            return new zzarq(i == 0 ? null : Collections.singletonList(bArr), iZzl + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new zzajw("Error parsing HEVC config", e);
        }
    }
}
