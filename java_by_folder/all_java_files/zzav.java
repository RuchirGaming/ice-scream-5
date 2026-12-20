package com.google.android.gms.ads.internal.util;

import android.content.Context;
import com.google.android.gms.internal.ads.zzazm;
import com.google.android.gms.internal.ads.zzbcw;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzav extends zzbcw {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzay zzb;

    zzav(zzay zzayVar, Context context) {
        this.zzb = zzayVar;
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzbcx
    public final void zze(zzazm zzazmVar) {
        if (zzazmVar == null) {
            return;
        }
        this.zzb.zzn(this.zza, zzazmVar.zzb, true, true);
    }
}
