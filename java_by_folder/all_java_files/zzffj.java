package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class zzffj<T> implements Iterator<T> {
    final Iterator<Map.Entry> zza;

    @NullableDecl
    Object zzb = null;

    @NullableDecl
    Collection zzc = null;
    Iterator zzd = zzfhm.INSTANCE;
    final /* synthetic */ zzffv zze;

    zzffj(zzffv zzffvVar) {
        this.zze = zzffvVar;
        this.zza = zzffvVar.zza.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext() || this.zzd.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!this.zzd.hasNext()) {
            Map.Entry next = this.zza.next();
            this.zzb = next.getKey();
            Collection collection = (Collection) next.getValue();
            this.zzc = collection;
            this.zzd = collection.iterator();
        }
        return (T) this.zzd.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zzd.remove();
        if (this.zzc.isEmpty()) {
            this.zza.remove();
        }
        zzffv.zzo(this.zze);
    }
}
