package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzekx implements zzgdq<zzekw> {
    private final zzgeb<zzeqp> zza;

    public zzekx(zzgeb<zzeqp> zzgebVar) {
        this.zza = zzgebVar;
    }

    public static zzekw zza(zzeqp zzeqpVar) {
        return new zzekw(zzeqpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzekw(this.zza.zzb());
    }
}
