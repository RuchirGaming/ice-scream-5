package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzejj implements zzgdq<zzejh> {
    private final zzgeb<zzflb> zza;
    private final zzgeb<zzesr> zzb;

    public zzejj(zzgeb<zzflb> zzgebVar, zzgeb<zzesr> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzejh(zzflbVar, this.zzb.zzb());
    }
}
