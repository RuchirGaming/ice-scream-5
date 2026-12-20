package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzahv {
    public final List<byte[]> zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final float zze;
    public final String zzf;

    private zzahv(List<byte[]> list, int i, int i2, int i3, float f, String str) {
        this.zza = list;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = f;
        this.zzf = str;
    }

    public static zzahv zza(zzahd zzahdVar) throws zzkr {
        String strZza;
        int i;
        int i2;
        float f;
        try {
            zzahdVar.zzk(4);
            int iZzn = (zzahdVar.zzn() & 3) + 1;
            if (iZzn == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iZzn2 = zzahdVar.zzn() & 31;
            for (int i3 = 0; i3 < iZzn2; i3++) {
                arrayList.add(zzb(zzahdVar));
            }
            int iZzn3 = zzahdVar.zzn();
            for (int i4 = 0; i4 < iZzn3; i4++) {
                arrayList.add(zzb(zzahdVar));
            }
            if (iZzn2 > 0) {
                zzagu zzaguVarZzb = zzagv.zzb((byte[]) arrayList.get(0), iZzn, ((byte[]) arrayList.get(0)).length);
                int i5 = zzaguVarZzb.zze;
                int i6 = zzaguVarZzb.zzf;
                float f2 = zzaguVarZzb.zzg;
                strZza = zzafu.zza(zzaguVarZzb.zza, zzaguVarZzb.zzb, zzaguVarZzb.zzc);
                i = i5;
                i2 = i6;
                f = f2;
            } else {
                strZza = null;
                i = -1;
                i2 = -1;
                f = 1.0f;
            }
            return new zzahv(arrayList, iZzn, i, i2, f, strZza);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new zzkr("Error parsing AVC config", e);
        }
    }

    private static byte[] zzb(zzahd zzahdVar) {
        int iZzo = zzahdVar.zzo();
        int iZzg = zzahdVar.zzg();
        zzahdVar.zzk(iZzo);
        return zzafu.zzc(zzahdVar.zzi(), iZzg, iZzo);
    }
}
