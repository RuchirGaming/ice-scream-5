package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfib extends zzfif {
    final /* synthetic */ Comparator zza;

    zzfib(Comparator comparator) {
        this.zza = comparator;
    }

    @Override // com.google.android.gms.internal.ads.zzfif
    final <K, V> Map<K, Collection<V>> zza() {
        return new TreeMap(this.zza);
    }
}
