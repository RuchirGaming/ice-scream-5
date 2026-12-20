package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdsh implements zzgdq<zzdsa> {
    private final zzgeb<zzdro> zza;
    private final zzgeb<zzdni> zzb;

    public zzdsh(zzgeb<zzdro> zzgebVar, zzgeb<zzdni> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdsa(this.zza.zzb(), this.zzb.zzb());
    }
}
