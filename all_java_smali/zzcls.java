package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcls implements zzeph {
    final /* synthetic */ zzcmk zza;
    private final Context zzb;
    private final zzazx zzc;
    private final String zzd;
    private final zzgeb<Context> zze;
    private final zzgeb<zzazx> zzf;
    private final zzgeb<zzefe> zzg;
    private final zzgeb<zzefi> zzh = zzgdp.zza(zzefk.zza());
    private final zzgeb<zzepe> zzi;

    /* synthetic */ zzcls(zzcmk zzcmkVar, Context context, String str, zzazx zzazxVar, zzckz zzckzVar) {
        this.zza = zzcmkVar;
        this.zzb = context;
        this.zzc = zzazxVar;
        this.zzd = str;
        this.zze = zzgdr.zza(context);
        this.zzf = zzgdr.zza(zzazxVar);
        this.zzg = zzgdp.zza(new zzeff(this.zza.zzn));
        this.zzi = zzgdp.zza(new zzepf(this.zze, this.zza.zzo, this.zzf, this.zza.zzM, this.zzg, this.zzh, zzetm.zza()));
    }

    @Override // com.google.android.gms.internal.ads.zzeph
    public final zzeem zza() {
        return new zzeem(this.zzb, this.zzc, this.zzd, this.zzi.zzb(), this.zzg.zzb());
    }
}
