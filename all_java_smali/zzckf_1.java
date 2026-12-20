package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzckf implements zzgdq<WeakReference<Context>> {
    private final zzckc zza;

    public zzckf(zzckc zzckcVar) {
        this.zza = zzckcVar;
    }

    public final WeakReference<Context> zza() {
        WeakReference<Context> weakReferenceZzb = this.zza.zzb();
        zzgdw.zzb(weakReferenceZzb);
        return weakReferenceZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        WeakReference<Context> weakReferenceZzb = this.zza.zzb();
        zzgdw.zzb(weakReferenceZzb);
        return weakReferenceZzb;
    }
}
