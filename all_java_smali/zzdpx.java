package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdpx implements zzgdq<zzdpw> {
    private final zzgeb<String> zza;
    private final zzgeb<zzdps> zzb;

    public zzdpx(zzgeb<String> zzgebVar, zzgeb<zzdps> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdpw(this.zza.zzb(), this.zzb.zzb());
    }
}
