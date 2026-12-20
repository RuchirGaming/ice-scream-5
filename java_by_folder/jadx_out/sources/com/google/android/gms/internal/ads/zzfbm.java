package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfbm {
    private final Context zza;
    private final Looper zzb;

    public zzfbm(Context context, Looper looper) {
        this.zza = context;
        this.zzb = looper;
    }

    public final void zza(String str) {
        zzfcc zzfccVarZza = zzfcg.zza();
        zzfccVarZza.zzb(this.zza.getPackageName());
        zzfccVarZza.zza(zzfcf.BLOCKED_IMPRESSION);
        zzfbz zzfbzVarZza = zzfca.zza();
        zzfbzVarZza.zzb(str);
        zzfbzVarZza.zza(zzfby.BLOCKED_REASON_BACKGROUND);
        zzfccVarZza.zzc(zzfbzVarZza);
        new zzfbn(this.zza, this.zzb, zzfccVarZza.zzah()).zza();
    }
}
