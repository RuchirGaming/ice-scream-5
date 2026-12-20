package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgdp<T> implements zzgeb, zzgdk {
    private static final Object zza = new Object();
    private volatile zzgeb<T> zzb;
    private volatile Object zzc = zza;

    private zzgdp(zzgeb<T> zzgebVar) {
        this.zzb = zzgebVar;
    }

    public static <P extends zzgeb<T>, T> zzgeb<T> zza(P p) {
        if (p != null) {
            return p instanceof zzgdp ? p : new zzgdp(p);
        }
        throw null;
    }

    public static <P extends zzgeb<T>, T> zzgdk<T> zzc(P p) {
        if (p instanceof zzgdk) {
            return (zzgdk) p;
        }
        if (p != null) {
            return new zzgdp(p);
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final T zzb() {
        T tZzb = (T) this.zzc;
        if (tZzb == zza) {
            synchronized (this) {
                tZzb = (T) this.zzc;
                if (tZzb == zza) {
                    tZzb = this.zzb.zzb();
                    Object obj = this.zzc;
                    if (obj != zza && !(obj instanceof zzgdv) && obj != tZzb) {
                        String strValueOf = String.valueOf(obj);
                        String strValueOf2 = String.valueOf(tZzb);
                        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 118 + String.valueOf(strValueOf2).length());
                        sb.append("Scoped provider was invoked recursively returning different results: ");
                        sb.append(strValueOf);
                        sb.append(" & ");
                        sb.append(strValueOf2);
                        sb.append(". This is likely due to a circular dependency.");
                        throw new IllegalStateException(sb.toString());
                    }
                    this.zzc = tZzb;
                    this.zzb = null;
                }
            }
        }
        return tZzb;
    }
}
