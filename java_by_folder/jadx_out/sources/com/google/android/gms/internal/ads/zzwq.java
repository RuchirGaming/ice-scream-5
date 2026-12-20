package com.google.android.gms.internal.ads;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzwq {
    public static zzwo zza(zzps zzpsVar) throws IOException {
        byte[] bArr;
        zzahd zzahdVar = new zzahd(16);
        if (zzwp.zza(zzpsVar, zzahdVar).zza != 1380533830) {
            return null;
        }
        zzpo zzpoVar = (zzpo) zzpsVar;
        zzpoVar.zzh(zzahdVar.zzi(), 0, 4, false);
        zzahdVar.zzh(0);
        int iZzv = zzahdVar.zzv();
        if (iZzv != 1463899717) {
            StringBuilder sb = new StringBuilder(36);
            sb.append("Unsupported RIFF format: ");
            sb.append(iZzv);
            Log.e("WavHeaderReader", sb.toString());
            return null;
        }
        zzwp zzwpVarZza = zzwp.zza(zzpsVar, zzahdVar);
        while (zzwpVarZza.zza != 1718449184) {
            zzpoVar.zzj((int) zzwpVarZza.zzb, false);
            zzwpVarZza = zzwp.zza(zzpsVar, zzahdVar);
        }
        zzafs.zzd(zzwpVarZza.zzb >= 16);
        zzpoVar.zzh(zzahdVar.zzi(), 0, 16, false);
        zzahdVar.zzh(0);
        int iZzp = zzahdVar.zzp();
        int iZzp2 = zzahdVar.zzp();
        int iZzC = zzahdVar.zzC();
        int iZzC2 = zzahdVar.zzC();
        int iZzp3 = zzahdVar.zzp();
        int iZzp4 = zzahdVar.zzp();
        int i = ((int) zzwpVarZza.zzb) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            zzpoVar.zzh(bArr2, 0, i, false);
            bArr = bArr2;
        } else {
            bArr = zzaht.zzf;
        }
        return new zzwo(iZzp, iZzp2, iZzC, iZzC2, iZzp3, iZzp4, bArr);
    }
}
