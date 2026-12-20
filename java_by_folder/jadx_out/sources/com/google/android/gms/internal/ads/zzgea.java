package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgea<T> implements zzgeb<T> {
    private static final Object zza = new Object();
    private volatile zzgeb<T> zzb;
    private volatile Object zzc = zza;

    private zzgea(zzgeb<T> zzgebVar) {
        this.zzb = zzgebVar;
    }

    public static <P extends zzgeb<T>, T> zzgeb<T> zza(P p) {
        if ((p instanceof zzgea) || (p instanceof zzgdp)) {
            return p;
        }
        if (p != null) {
            return new zzgea(p);
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final T zzb() {
        T t = (T) this.zzc;
        if (t != zza) {
            return t;
        }
        zzgeb<T> zzgebVar = this.zzb;
        if (zzgebVar == null) {
            return (T) this.zzc;
        }
        T tZzb = zzgebVar.zzb();
        this.zzc = tZzb;
        this.zzb = null;
        return tZzb;
    }
}
