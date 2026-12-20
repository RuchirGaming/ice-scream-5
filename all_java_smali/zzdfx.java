package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzdfx implements zzblp<Object> {
    private final WeakReference<zzdfz> zza;

    /* synthetic */ zzdfx(zzdfz zzdfzVar, zzdfv zzdfvVar) {
        this.zza = new WeakReference<>(zzdfzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object obj, Map<String, String> map) {
        zzdfz zzdfzVar = this.zza.get();
        if (zzdfzVar == null) {
            return;
        }
        zzdfzVar.zzh.onAdClicked();
    }
}
