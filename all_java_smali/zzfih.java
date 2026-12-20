package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfih<K, V> extends zzffe<K, V> {
    final transient zzffb<? extends List<V>> zza;

    zzfih(Map<K, Collection<V>> map, zzffb<? extends List<V>> zzffbVar) {
        super(map);
        this.zza = zzffbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzffe, com.google.android.gms.internal.ads.zzffv
    protected final /* bridge */ /* synthetic */ Collection zzc() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzffv, com.google.android.gms.internal.ads.zzffy
    final Set<K> zzh() {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzffv, com.google.android.gms.internal.ads.zzffy
    final Map<K, Collection<V>> zzl() {
        return zzm();
    }
}
