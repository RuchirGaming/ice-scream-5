package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcad extends zzcax {
    private final Clock zzb;
    private final zzgeb<Context> zzc;
    private final zzgeb<com.google.android.gms.ads.internal.util.zzg> zzd;
    private final zzgeb<zzcaw> zze;
    private final zzgeb<zzbzv> zzf;
    private final zzgeb<Clock> zzg;
    private final zzgeb<zzbzx> zzh;
    private final zzgeb<zzbzz> zzi;
    private final zzgeb<zzcbc> zzj;

    /* synthetic */ zzcad(Context context, Clock clock, com.google.android.gms.ads.internal.util.zzg zzgVar, zzcaw zzcawVar, zzcab zzcabVar) {
        this.zzb = clock;
        this.zzc = zzgdr.zza(context);
        this.zzd = zzgdr.zza(zzgVar);
        zzgdq zzgdqVarZza = zzgdr.zza(zzcawVar);
        this.zze = zzgdqVarZza;
        this.zzf = zzgdp.zza(new zzbzw(this.zzc, this.zzd, zzgdqVarZza));
        zzgdq zzgdqVarZza2 = zzgdr.zza(clock);
        this.zzg = zzgdqVarZza2;
        zzgeb<zzbzx> zzgebVarZza = zzgdp.zza(new zzbzy(zzgdqVarZza2, this.zzd, this.zze));
        this.zzh = zzgebVarZza;
        zzcaa zzcaaVar = new zzcaa(this.zzg, zzgebVarZza);
        this.zzi = zzcaaVar;
        this.zzj = zzgdp.zza(new zzcbd(this.zzc, zzcaaVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcax
    final zzbzv zza() {
        return this.zzf.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcax
    final zzbzz zzb() {
        return new zzbzz(this.zzb, this.zzh.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzcax
    final zzcbc zzc() {
        return this.zzj.zzb();
    }
}
