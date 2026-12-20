package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
abstract class zzffy<K, V> implements zzfhz<K, V> {

    @NullableDecl
    private transient Set<K> zza;

    @NullableDecl
    private transient Collection<V> zzb;

    @NullableDecl
    private transient Map<K, Collection<V>> zzc;

    zzffy() {
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfhz) {
            return zzw().equals(((zzfhz) obj).zzw());
        }
        return false;
    }

    public final int hashCode() {
        return zzw().hashCode();
    }

    public final String toString() {
        return zzw().toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfhz
    public boolean zze(@NullableDecl K k, @NullableDecl V v) {
        throw null;
    }

    abstract Set<K> zzh();

    abstract Collection<V> zzj();

    Iterator<V> zzk() {
        throw null;
    }

    abstract Map<K, Collection<V>> zzl();

    public boolean zzt(@NullableDecl Object obj) {
        Iterator<Collection<V>> it = zzw().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public final Set<K> zzu() {
        Set<K> set = this.zza;
        if (set != null) {
            return set;
        }
        Set<K> setZzh = zzh();
        this.zza = setZzh;
        return setZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzfhz
    public Collection<V> zzv() {
        Collection<V> collection = this.zzb;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionZzj = zzj();
        this.zzb = collectionZzj;
        return collectionZzj;
    }

    @Override // com.google.android.gms.internal.ads.zzfhz
    public Map<K, Collection<V>> zzw() {
        Map<K, Collection<V>> map = this.zzc;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapZzl = zzl();
        this.zzc = mapZzl;
        return mapZzl;
    }
}
