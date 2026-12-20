package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzetv implements zzgdq<zzetu> {
    private final zzgeb<zzdxo> zza;
    private final zzgeb<zzeyn> zzb;
    private final zzgeb<zzess> zzc;
    private final zzgeb<zzesv> zzd;

    public zzetv(zzgeb<zzdxo> zzgebVar, zzgeb<zzeyn> zzgebVar2, zzgeb<zzess> zzgebVar3, zzgeb<zzesv> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzetu(this.zza.zzb(), this.zzb.zzb(), ((zzctd) this.zzc).zza(), ((zzctf) this.zzd).zza());
    }
}
