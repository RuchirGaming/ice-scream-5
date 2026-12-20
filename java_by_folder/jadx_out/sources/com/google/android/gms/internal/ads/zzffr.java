package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class zzffr implements Iterator {
    final Iterator zza;
    final Collection zzb;
    final /* synthetic */ zzffs zzc;

    zzffr(zzffs zzffsVar) {
        this.zzc = zzffsVar;
        this.zzb = this.zzc.zzb;
        Collection collection = zzffsVar.zzb;
        this.zza = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    zzffr(zzffs zzffsVar, Iterator it) {
        this.zzc = zzffsVar;
        this.zzb = this.zzc.zzb;
        this.zza = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zza();
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        zza();
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zza.remove();
        zzffv.zzo(this.zzc.zze);
        this.zzc.zzb();
    }

    final void zza() {
        this.zzc.zza();
        if (this.zzc.zzb != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }
}
