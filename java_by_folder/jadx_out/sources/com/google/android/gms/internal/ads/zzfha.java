package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfha<K, V> extends zzfhf<K, V> {
    public final zzfha<K, V> zza(K k, V... vArr) {
        List listAsList = Arrays.asList(vArr);
        Collection collection = this.zza.get(k);
        if (collection != null) {
            for (Object obj : listAsList) {
                zzfga.zza(k, obj);
                collection.add(obj);
            }
        } else {
            Iterator it = listAsList.iterator();
            if (it.hasNext()) {
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    Object next = it.next();
                    zzfga.zza(k, next);
                    arrayList.add(next);
                }
                this.zza.put(k, arrayList);
            }
        }
        return this;
    }

    public final zzfhb<K, V> zzb() {
        Set<Map.Entry<K, Collection<V>>> setEntrySet = this.zza.entrySet();
        if (setEntrySet.isEmpty()) {
            return zzfgp.zza;
        }
        zzfhc zzfhcVar = new zzfhc(setEntrySet.size());
        int size = 0;
        for (Map.Entry<K, Collection<V>> entry : setEntrySet) {
            K key = entry.getKey();
            zzfgz zzfgzVarZzp = zzfgz.zzp(entry.getValue());
            if (!zzfgzVarZzp.isEmpty()) {
                zzfhcVar.zza(key, zzfgzVarZzp);
                size += zzfgzVarZzp.size();
            }
        }
        return new zzfhb<>(zzfhcVar.zzc(), size);
    }
}
