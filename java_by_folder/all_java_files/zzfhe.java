package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfhe extends zzfja {
    final Iterator<? extends zzfgu> zza;
    Iterator zzb = zzfhl.zza;
    final /* synthetic */ zzfhh zzc;

    zzfhe(zzfhh zzfhhVar) {
        this.zzc = zzfhhVar;
        this.zza = ((zzfgz) this.zzc.zzb.values()).listIterator(0);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb.hasNext() || this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.zzb.hasNext()) {
            this.zzb = this.zza.next().iterator();
        }
        return this.zzb.next();
    }
}
