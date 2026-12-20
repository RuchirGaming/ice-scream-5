package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class zzffe<K, V> extends zzffv<K, V> implements zzfho<K, V> {
    protected zzffe(Map<K, Collection<V>> map) {
        super(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzffv
    final <E> Collection<E> zza(Collection<E> collection) {
        return Collections.unmodifiableList(collection);
    }

    @Override // com.google.android.gms.internal.ads.zzffv
    final Collection<V> zzb(K k, Collection<V> collection) {
        return zzg(k, (List) collection, null);
    }

    @Override // com.google.android.gms.internal.ads.zzffv
    /* bridge */ /* synthetic */ Collection zzc() {
        throw null;
    }
}
