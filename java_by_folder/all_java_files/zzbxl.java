package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbxl implements Callable<zzbxk> {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzbxn zzb;

    zzbxl(zzbxn zzbxnVar, Context context) {
        this.zzb = zzbxnVar;
        this.zza = context;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ zzbxk call() throws Exception {
        zzbxm zzbxmVar = (zzbxm) this.zzb.zza.get(this.zza);
        zzbxk zzbxkVarZza = (zzbxmVar == null || zzbxmVar.zza + zzbgv.zza.zze().longValue() < com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis()) ? new zzbxj(this.zza).zza() : new zzbxj(this.zza, zzbxmVar.zzb).zza();
        this.zzb.zza.put(this.zza, new zzbxm(this.zzb, zzbxkVarZza));
        return zzbxkVarZza;
    }
}
