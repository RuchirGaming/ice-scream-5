package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Constants;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgdt<K, V> extends zzgdl<K, V, V> {
    /* synthetic */ zzgdt(int i, zzgds zzgdsVar) {
        super(i);
    }

    public final zzgdt<K, V> zza(K k, zzgeb<V> zzgebVar) {
        LinkedHashMap<K, zzgeb<V>> linkedHashMap = this.zza;
        zzgdw.zza(k, Constants.ParametersKeys.KEY);
        zzgdw.zza(zzgebVar, IronSourceConstants.EVENTS_PROVIDER);
        linkedHashMap.put(k, zzgebVar);
        return this;
    }

    public final zzgdu<K, V> zzb() {
        return new zzgdu<>(this.zza, null);
    }
}
