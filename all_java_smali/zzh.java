package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzfci;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzh implements zzfci {
    final /* synthetic */ zzi zza;

    zzh(zzi zziVar) {
        this.zza = zziVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    public final void zza(int i, long j) {
        this.zza.zzi.zzc(i, System.currentTimeMillis() - j);
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    public final void zzb(int i, long j, String str) {
        this.zza.zzi.zzg(i, System.currentTimeMillis() - j, str);
    }
}
