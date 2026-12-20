package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzfif<K0> {
    zzfif() {
    }

    abstract <K extends K0, V> Map<K, Collection<V>> zza();

    public final zzfid<K0, Object> zzb(int i) {
        return new zzfie(this, 2);
    }
}
