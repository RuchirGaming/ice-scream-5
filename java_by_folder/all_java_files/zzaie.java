package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaie {
    public final List<byte[]> zza;
    public final int zzb;
    public final String zzc;

    private zzaie(List<byte[]> list, int i, String str) {
        this.zza = list;
        this.zzb = i;
        this.zzc = str;
    }

    public static zzaie zza(zzahd zzahdVar) throws zzkr {
        try {
            zzahdVar.zzk(21);
            int iZzn = zzahdVar.zzn() & 3;
            int iZzn2 = zzahdVar.zzn();
            int iZzg = zzahdVar.zzg();
            int i = 0;
            for (int i2 = 0; i2 < iZzn2; i2++) {
                zzahdVar.zzk(1);
                int iZzo = zzahdVar.zzo();
                for (int i3 = 0; i3 < iZzo; i3++) {
                    int iZzo2 = zzahdVar.zzo();
                    i += iZzo2 + 4;
                    zzahdVar.zzk(iZzo2);
                }
            }
            zzahdVar.zzh(iZzg);
            byte[] bArr = new byte[i];
            String strZzb = null;
            int i4 = 0;
            for (int i5 = 0; i5 < iZzn2; i5++) {
                int iZzn3 = zzahdVar.zzn() & 127;
                int iZzo3 = zzahdVar.zzo();
                int i6 = 0;
                while (i6 < iZzo3) {
                    int iZzo4 = zzahdVar.zzo();
                    System.arraycopy(zzagv.zza, 0, bArr, i4, 4);
                    int i7 = i4 + 4;
                    System.arraycopy(zzahdVar.zzi(), zzahdVar.zzg(), bArr, i7, iZzo4);
                    if (iZzn3 == 33 && i6 == 0) {
                        strZzb = zzafu.zzb(new zzahe(bArr, i7, i7 + iZzo4));
                        i6 = 0;
                    }
                    i4 = i7 + iZzo4;
                    zzahdVar.zzk(iZzo4);
                    i6++;
                }
            }
            return new zzaie(i == 0 ? null : Collections.singletonList(bArr), iZzn + 1, strZzb);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new zzkr("Error parsing HEVC config", e);
        }
    }
}
