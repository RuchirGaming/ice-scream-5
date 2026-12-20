package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzclu implements zzdqu {
    final /* synthetic */ zzcmk zza;
    private Context zzb;
    private zzbmk zzc;

    /* synthetic */ zzclu(zzcmk zzcmkVar, zzckz zzckzVar) {
        this.zza = zzcmkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdqu
    public final zzdqv zza() {
        zzgdw.zzc(this.zzb, Context.class);
        zzgdw.zzc(this.zzc, zzbmk.class);
        return new zzclx(this.zza, this.zzb, this.zzc, null);
    }

    @Override // com.google.android.gms.internal.ads.zzdqu
    public final /* bridge */ /* synthetic */ zzdqu zzb(zzbmk zzbmkVar) {
        if (zzbmkVar == null) {
            throw null;
        }
        this.zzc = zzbmkVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdqu
    public final /* bridge */ /* synthetic */ zzdqu zzc(Context context) {
        if (context == null) {
            throw null;
        }
        this.zzb = context;
        return this;
    }
}
