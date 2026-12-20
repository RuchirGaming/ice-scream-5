package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdmk implements zzgdq<zzavq> {
    private final zzgeb<zzetk> zza;

    public zzdmk(zzgeb<zzetk> zzgebVar) {
        this.zza = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzavq zzavqVar = ((zzcvy) this.zza).zza().zzo.zza == 3 ? zzavq.REWARDED_INTERSTITIAL : zzavq.REWARD_BASED_VIDEO_AD;
        zzgdw.zzb(zzavqVar);
        return zzavqVar;
    }
}
