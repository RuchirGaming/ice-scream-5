package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdwp implements zzgdq<zzdwo> {
    private final zzgeb<zzdwk> zza;
    private final zzgeb<zzflb> zzb;

    public zzdwp(zzgeb<zzdwk> zzgebVar, zzgeb<zzflb> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdwo zzb() {
        return new zzdwo(((zzdwl) this.zza).zzb(), this.zzb.zzb());
    }
}
