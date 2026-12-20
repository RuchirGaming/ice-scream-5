package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdqt implements zzgdq<zzdqs> {
    private final zzgeb<zzdqv> zza;
    private final zzgeb<zzdqq> zzb;

    public zzdqt(zzgeb<zzdqv> zzgebVar, zzgeb<zzdqq> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdqs(this.zza.zzb(), ((zzdqr) this.zzb).zzb());
    }
}
