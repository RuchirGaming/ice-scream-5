package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgdo<T> implements zzgdq<T> {
    private zzgeb<T> zza;

    public static <T> void zza(zzgeb<T> zzgebVar, zzgeb<T> zzgebVar2) {
        zzgdo zzgdoVar = (zzgdo) zzgebVar;
        if (zzgdoVar.zza != null) {
            throw new IllegalStateException();
        }
        zzgdoVar.zza = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final T zzb() {
        zzgeb<T> zzgebVar = this.zza;
        if (zzgebVar != null) {
            return zzgebVar.zzb();
        }
        throw new IllegalStateException();
    }
}
