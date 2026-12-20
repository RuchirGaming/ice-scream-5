package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgdz<T> implements zzgdq<Set<T>> {
    private static final zzgdq<Set<Object>> zza = zzgdr.zza(Collections.emptySet());
    private final List<zzgeb<T>> zzb;
    private final List<zzgeb<Collection<T>>> zzc;

    /* synthetic */ zzgdz(List list, List list2, zzgdx zzgdxVar) {
        this.zzb = list;
        this.zzc = list2;
    }

    public static <T> zzgdy<T> zza(int i, int i2) {
        return new zzgdy<>(i, i2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final Set<T> zzb() {
        int size = this.zzb.size();
        ArrayList arrayList = new ArrayList(this.zzc.size());
        int size2 = this.zzc.size();
        for (int i = 0; i < size2; i++) {
            Collection<T> collectionZzb = this.zzc.get(i).zzb();
            size += collectionZzb.size();
            arrayList.add(collectionZzb);
        }
        HashSet hashSetZzb = zzgdn.zzb(size);
        int size3 = this.zzb.size();
        for (int i2 = 0; i2 < size3; i2++) {
            T tZzb = this.zzb.get(i2).zzb();
            if (tZzb == null) {
                throw null;
            }
            hashSetZzb.add(tZzb);
        }
        int size4 = arrayList.size();
        for (int i3 = 0; i3 < size4; i3++) {
            for (Object obj : (Collection) arrayList.get(i3)) {
                if (obj == null) {
                    throw null;
                }
                hashSetZzb.add(obj);
            }
        }
        return Collections.unmodifiableSet(hashSetZzb);
    }
}
