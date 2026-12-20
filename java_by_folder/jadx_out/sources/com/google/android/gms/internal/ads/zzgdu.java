package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgdu<K, V> extends zzgdm<K, V, V> {
    private static final zzgeb<Map<Object, Object>> zza = zzgdr.zza(Collections.emptyMap());

    /* synthetic */ zzgdu(Map map, zzgds zzgdsVar) {
        super(map);
    }

    public static <K, V> zzgdt<K, V> zzc(int i) {
        return new zzgdt<>(i, null);
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final Map<K, V> zzb() {
        LinkedHashMap linkedHashMapZzc = zzgdn.zzc(zza().size());
        for (Map.Entry<K, zzgeb<V>> entry : zza().entrySet()) {
            linkedHashMapZzc.put(entry.getKey(), entry.getValue().zzb());
        }
        return Collections.unmodifiableMap(linkedHashMapZzc);
    }
}
