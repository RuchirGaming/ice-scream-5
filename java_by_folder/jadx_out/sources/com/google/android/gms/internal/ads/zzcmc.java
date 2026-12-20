package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcmc implements zzera {
    final /* synthetic */ zzcmk zza;
    private final zzgeb<Context> zzb;
    private final zzgeb<zzazx> zzc;
    private final zzgeb<String> zzd;
    private final zzgeb<zzefe> zze;
    private final zzgeb<zzerw> zzf;
    private final zzgeb<zzeqx> zzg;
    private final zzgeb<zzefm> zzh;

    /* synthetic */ zzcmc(zzcmk zzcmkVar, Context context, String str, zzazx zzazxVar, zzckz zzckzVar) {
        this.zza = zzcmkVar;
        this.zzb = zzgdr.zza(context);
        this.zzc = zzgdr.zza(zzazxVar);
        this.zzd = zzgdr.zza(str);
        this.zze = zzgdp.zza(new zzeff(this.zza.zzn));
        this.zzf = zzgdp.zza(new zzerx(this.zza.zzaq));
        zzgeb<zzeqx> zzgebVarZza = zzgdp.zza(new zzeqy(this.zzb, this.zza.zzo, this.zza.zzM, this.zze, this.zzf, zzetm.zza()));
        this.zzg = zzgebVarZza;
        this.zzh = zzgdp.zza(new zzefn(this.zzb, this.zzc, this.zzd, zzgebVarZza, this.zze, this.zzf));
    }

    @Override // com.google.android.gms.internal.ads.zzera
    public final zzefm zza() {
        return this.zzh.zzb();
    }
}
