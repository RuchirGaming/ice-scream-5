package com.google.android.gms.internal.ads;

import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzfhg<K, V> extends zzfgu<V> {
    private final transient zzfhh<K, V> zza;

    zzfhg(zzfhh<K, V> zzfhhVar) {
        this.zza = zzfhhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfgu, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@NullableDecl Object obj) {
        return this.zza.zzt(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzfgu, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        return new zzfhe(this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.zza.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfgu
    /* JADX INFO: renamed from: zza */
    public final zzfja<V> iterator() {
        return new zzfhe(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfgu
    final boolean zzf() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzfgu
    final int zzg(Object[] objArr, int i) {
        zzfjb zzfjbVarListIterator = ((zzfgz) this.zza.zzb.values()).listIterator(0);
        while (zzfjbVarListIterator.hasNext()) {
            i = ((zzfgu) zzfjbVarListIterator.next()).zzg(objArr, i);
        }
        return i;
    }
}
