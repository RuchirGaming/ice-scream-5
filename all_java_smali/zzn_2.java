package com.google.android.gms.ads.internal.util;

import android.content.Context;
import com.google.android.gms.internal.ads.zzccf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzn implements zzccf {
    final /* synthetic */ Context zza;
    final /* synthetic */ String zzb;

    zzn(zzr zzrVar, Context context, String str) {
        this.zza = context;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzccf
    public final void zza(String str) {
        com.google.android.gms.ads.internal.zzs.zzc();
        zzr.zzM(this.zza, this.zzb, str);
    }
}
