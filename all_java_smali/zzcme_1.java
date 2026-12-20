package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcme implements zzesm {
    final /* synthetic */ zzcmk zza;
    private final zzgeb<Context> zzb;
    private final zzgeb<zzeqj<zzdmg, zzdmb>> zzc;
    private final zzgeb<zzerw> zzd;
    private final zzgeb<zzetf> zze;
    private final zzgeb<zzesf> zzf;
    private final zzgeb<zzesp> zzg;
    private final zzgeb<String> zzh;
    private final zzgeb<zzesj> zzi;

    /* synthetic */ zzcme(zzcmk zzcmkVar, Context context, String str, zzckz zzckzVar) {
        this.zza = zzcmkVar;
        zzgdq zzgdqVarZza = zzgdr.zza(context);
        this.zzb = zzgdqVarZza;
        this.zzc = new zzeqo(zzgdqVarZza, this.zza.zzaq, this.zza.zzar);
        this.zzd = zzgdp.zza(new zzerx(this.zza.zzaq));
        this.zze = zzgdp.zza(zzeth.zza());
        zzgeb<zzesf> zzgebVarZza = zzgdp.zza(new zzesg(this.zzb, this.zza.zzo, this.zza.zzM, this.zzc, this.zzd, zzetm.zza(), this.zze));
        this.zzf = zzgebVarZza;
        this.zzg = zzgdp.zza(new zzesq(zzgebVarZza, this.zzd, this.zze));
        zzgdq zzgdqVarZzc = zzgdr.zzc(str);
        this.zzh = zzgdqVarZzc;
        this.zzi = zzgdp.zza(new zzesk(zzgdqVarZzc, this.zzf, this.zzb, this.zzd, this.zze));
    }

    @Override // com.google.android.gms.internal.ads.zzesm
    public final zzesp zza() {
        return this.zzg.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzesm
    public final zzesj zzb() {
        return this.zzi.zzb();
    }
}
