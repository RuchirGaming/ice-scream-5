package com.google.android.gms.internal.ads;

import android.webkit.ValueCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzate implements ValueCallback<String> {
    final /* synthetic */ zzatf zza;

    zzate(zzatf zzatfVar) {
        this.zza = zzatfVar;
    }

    @Override // android.webkit.ValueCallback
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final void onReceiveValue(String str) {
        zzatf zzatfVar = this.zza;
        zzatfVar.zze.zzd(zzatfVar.zzb, zzatfVar.zzc, str, zzatfVar.zzd);
    }
}
