package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcvt {
    private final Context zza;
    private final zzetk zzb;
    private final Bundle zzc;
    private final zzetf zzd;

    /* synthetic */ zzcvt(zzcvs zzcvsVar, zzcvr zzcvrVar) {
        this.zza = zzcvsVar.zza;
        this.zzb = zzcvsVar.zzb;
        this.zzc = zzcvsVar.zzc;
        this.zzd = zzcvsVar.zzd;
    }

    final zzcvs zza() {
        zzcvs zzcvsVar = new zzcvs();
        zzcvsVar.zza(this.zza);
        zzcvsVar.zzb(this.zzb);
        zzcvsVar.zzc(this.zzc);
        return zzcvsVar;
    }

    final zzetk zzb() {
        return this.zzb;
    }

    final zzetf zzc() {
        return this.zzd;
    }

    final Bundle zzd() {
        return this.zzc;
    }

    final Context zze(Context context) {
        return this.zza;
    }
}
