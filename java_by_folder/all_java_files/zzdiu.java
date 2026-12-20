package com.google.android.gms.internal.ads;

import androidx.collection.ArrayMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdiu implements zzcwz {
    private final zzdgz zza;
    private final zzdhe zzb;

    public zzdiu(zzdgz zzdgzVar, zzdhe zzdheVar) {
        this.zza = zzdgzVar;
        this.zzb = zzdheVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcwz
    public final void zzbz() {
        if (this.zza.zzU() == null) {
            return;
        }
        zzcib zzcibVarZzT = this.zza.zzT();
        zzcib zzcibVarZzR = this.zza.zzR();
        if (zzcibVarZzT == null) {
            zzcibVarZzT = zzcibVarZzR != null ? zzcibVarZzR : null;
        }
        if (!this.zzb.zzd() || zzcibVarZzT == null) {
            return;
        }
        zzcibVarZzT.zze("onSdkImpression", new ArrayMap());
    }
}
