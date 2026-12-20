package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzckc {
    private final zzcct zza;
    private final Context zzb;
    private final WeakReference<Context> zzc;

    /* synthetic */ zzckc(zzckb zzckbVar, zzcka zzckaVar) {
        this.zza = zzckbVar.zza;
        this.zzb = zzckbVar.zzb;
        this.zzc = zzckbVar.zzc;
    }

    final Context zza() {
        return this.zzb;
    }

    final WeakReference<Context> zzb() {
        return this.zzc;
    }

    final zzcct zzc() {
        return this.zza;
    }

    final String zzd() {
        return com.google.android.gms.ads.internal.zzs.zzc().zze(this.zzb, this.zza.zza);
    }

    public final zzfb zze() {
        return new zzfb(new com.google.android.gms.ads.internal.zzi(this.zzb, this.zza));
    }
}
