package com.google.android.gms.internal.ads;

import android.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzsu implements zzss {
    private final int zza;
    private final int zzb;
    private final zzahd zzc;

    public zzsu(zzsp zzspVar, zzjq zzjqVar) {
        zzahd zzahdVar = zzspVar.zza;
        this.zzc = zzahdVar;
        zzahdVar.zzh(12);
        int iZzB = this.zzc.zzB();
        if (MimeTypes.AUDIO_RAW.equals(zzjqVar.zzl)) {
            int iZzR = zzaht.zzR(zzjqVar.zzA, zzjqVar.zzy);
            if (iZzB == 0 || iZzB % iZzR != 0) {
                StringBuilder sb = new StringBuilder(88);
                sb.append("Audio sample size mismatch. stsd sample size: ");
                sb.append(iZzR);
                sb.append(", stsz sample size: ");
                sb.append(iZzB);
                Log.w("AtomParsers", sb.toString());
                iZzB = iZzR;
            }
        }
        this.zza = iZzB == 0 ? -1 : iZzB;
        this.zzb = this.zzc.zzB();
    }

    @Override // com.google.android.gms.internal.ads.zzss
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzss
    public final int zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzss
    public final int zzc() {
        int i = this.zza;
        return i == -1 ? this.zzc.zzB() : i;
    }
}
