package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
abstract class zzgdm<K, V, V2> implements zzgdq<Map<K, V2>> {
    private final Map<K, zzgeb<V>> zza;

    zzgdm(Map<K, zzgeb<V>> map) {
        this.zza = Collections.unmodifiableMap(map);
    }

    final Map<K, zzgeb<V>> zza() {
        return this.zza;
    }
}
