package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzclx implements zzdqv {
    final /* synthetic */ zzcmk zza;
    private final Context zzb;
    private final zzbmk zzc;
    private final zzgeb<zzdqv> zzd = zzgdr.zza(this);
    private final zzgeb<zzbmk> zze;
    private final zzgeb<zzdqq> zzf;
    private final zzgeb<zzdqs> zzg;

    /* synthetic */ zzclx(zzcmk zzcmkVar, Context context, zzbmk zzbmkVar, zzckz zzckzVar) {
        this.zza = zzcmkVar;
        this.zzb = context;
        this.zzc = zzbmkVar;
        zzgdq zzgdqVarZza = zzgdr.zza(zzbmkVar);
        this.zze = zzgdqVarZza;
        zzdqr zzdqrVar = new zzdqr(zzgdqVarZza);
        this.zzf = zzdqrVar;
        this.zzg = zzgdp.zza(new zzdqt(this.zzd, zzdqrVar));
    }

    @Override // com.google.android.gms.internal.ads.zzdqv
    public final zzdqs zza() {
        return this.zzg.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzdqv
    public final zzdqm zzb() {
        return new zzclv(this, null);
    }
}
