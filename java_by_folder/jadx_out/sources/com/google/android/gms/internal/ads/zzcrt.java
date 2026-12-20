package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcrt implements zzgdq<Boolean> {
    private final zzgeb<zzetk> zza;

    public zzcrt(zzgeb<zzetk> zzgebVar) {
        this.zza = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Boolean zzb() {
        boolean z = true;
        if (((zzcvy) this.zza).zza().zza() == null) {
            if (!((Boolean) zzbba.zzc().zzb(zzbfq.zzdK)).booleanValue()) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
