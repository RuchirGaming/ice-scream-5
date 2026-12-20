package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfgx<E> extends zzffd<E> {
    private final zzfgz<E> zza;

    zzfgx(zzfgz<E> zzfgzVar, int i) {
        super(zzfgzVar.size(), i);
        this.zza = zzfgzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzffd
    protected final E zza(int i) {
        return this.zza.get(i);
    }
}
