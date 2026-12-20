package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
abstract class zzffv<K, V> extends zzffy<K, V> implements Serializable {
    private final transient Map<K, Collection<V>> zza;
    private transient int zzb;

    protected zzffv(Map<K, Collection<V>> map) {
        if (!map.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.zza = map;
    }

    static /* synthetic */ int zzo(zzffv zzffvVar) {
        int i = zzffvVar.zzb;
        zzffvVar.zzb = i - 1;
        return i;
    }

    static /* synthetic */ int zzp(zzffv zzffvVar) {
        int i = zzffvVar.zzb;
        zzffvVar.zzb = i + 1;
        return i;
    }

    static /* synthetic */ int zzq(zzffv zzffvVar, int i) {
        int i2 = zzffvVar.zzb + i;
        zzffvVar.zzb = i2;
        return i2;
    }

    static /* synthetic */ int zzr(zzffv zzffvVar, int i) {
        int i2 = zzffvVar.zzb - i;
        zzffvVar.zzb = i2;
        return i2;
    }

    static /* synthetic */ void zzs(zzffv zzffvVar, Object obj) {
        Collection<V> collectionRemove;
        try {
            collectionRemove = zzffvVar.zza.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            collectionRemove = null;
        }
        Collection<V> collection = collectionRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            zzffvVar.zzb -= size;
        }
    }

    <E> Collection<E> zza(Collection<E> collection) {
        throw null;
    }

    Collection<V> zzb(@NullableDecl K k, Collection<V> collection) {
        throw null;
    }

    abstract Collection<V> zzc();

    @Override // com.google.android.gms.internal.ads.zzfhz
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzffy, com.google.android.gms.internal.ads.zzfhz
    public final boolean zze(@NullableDecl K k, @NullableDecl V v) {
        Collection<V> collection = this.zza.get(k);
        if (collection != null) {
            if (!collection.add(v)) {
                return false;
            }
            this.zzb++;
            return true;
        }
        Collection<V> collectionZzc = zzc();
        if (!collectionZzc.add(v)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.zzb++;
        this.zza.put(k, collectionZzc);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzfhz
    public final void zzf() {
        Iterator<Collection<V>> it = this.zza.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.zza.clear();
        this.zzb = 0;
    }

    final List<V> zzg(@NullableDecl K k, List<V> list, @NullableDecl zzffs zzffsVar) {
        return list instanceof RandomAccess ? new zzffo(this, k, list, zzffsVar) : new zzffu(this, k, list, zzffsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzffy
    Set<K> zzh() {
        throw null;
    }

    final Set<K> zzi() {
        Map<K, Collection<V>> map = this.zza;
        if (map instanceof NavigableMap) {
            return new zzffn(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new zzffq(this, (SortedMap) map) : new zzffl(this, map);
    }

    @Override // com.google.android.gms.internal.ads.zzffy
    final Collection<V> zzj() {
        return new zzffx(this);
    }

    @Override // com.google.android.gms.internal.ads.zzffy
    final Iterator<V> zzk() {
        return new zzfff(this);
    }

    @Override // com.google.android.gms.internal.ads.zzffy
    Map<K, Collection<V>> zzl() {
        throw null;
    }

    final Map<K, Collection<V>> zzm() {
        Map<K, Collection<V>> map = this.zza;
        if (map instanceof NavigableMap) {
            return new zzffm(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new zzffp(this, (SortedMap) map) : new zzffi(this, map);
    }
}
