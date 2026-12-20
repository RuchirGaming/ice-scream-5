package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfjv extends zzfju {
    final AtomicReferenceFieldUpdater<zzfjx, Set<Throwable>> zza;
    final AtomicIntegerFieldUpdater<zzfjx> zzb;

    zzfjv(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        super(null);
        this.zza = atomicReferenceFieldUpdater;
        this.zzb = atomicIntegerFieldUpdater;
    }

    @Override // com.google.android.gms.internal.ads.zzfju
    final void zza(zzfjx zzfjxVar, Set<Throwable> set, Set<Throwable> set2) {
        this.zza.compareAndSet(zzfjxVar, null, set2);
    }

    @Override // com.google.android.gms.internal.ads.zzfju
    final int zzb(zzfjx zzfjxVar) {
        return this.zzb.decrementAndGet(zzfjxVar);
    }
}
