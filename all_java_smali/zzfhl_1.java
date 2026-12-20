package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfhl<T> extends zzffd<T> {
    static final zzfjb<Object> zza = new zzfhl(new Object[0], 0, 0, 0);
    private final T[] zzb;

    zzfhl(T[] tArr, int i, int i2, int i3) {
        super(0, 0);
        this.zzb = tArr;
    }

    @Override // com.google.android.gms.internal.ads.zzffd
    protected final T zza(int i) {
        return this.zzb[i];
    }
}
