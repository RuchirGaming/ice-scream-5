package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzclw implements zzdqn {
    final /* synthetic */ zzclx zza;
    private final Long zzb;
    private final String zzc;

    /* synthetic */ zzclw(zzclx zzclxVar, Long l, String str, zzckz zzckzVar) {
        this.zza = zzclxVar;
        this.zzb = l;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzdqn
    public final zzdqx zza() {
        return zzdqy.zza(this.zzb.longValue(), this.zza.zzb, zzdqr.zzc(this.zza.zzc), this.zza.zza, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzdqn
    public final zzdrb zzb() {
        return zzdrc.zza(this.zzb.longValue(), this.zza.zzb, zzdqr.zzc(this.zza.zzc), this.zza.zza, this.zzc);
    }
}
