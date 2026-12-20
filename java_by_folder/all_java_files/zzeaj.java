package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeaj implements zzgdq<zzeai> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzcct> zzb;
    private final zzgeb<zzder> zzc;
    private final zzgeb<Executor> zzd;

    public zzeaj(zzgeb<Context> zzgebVar, zzgeb<zzcct> zzgebVar2, zzgeb<zzder> zzgebVar3, zzgeb<Executor> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context contextZzb = this.zza.zzb();
        zzcct zzcctVarZza = ((zzckn) this.zzb).zza();
        zzder zzderVarZzb = this.zzc.zzb();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzeai(contextZzb, zzcctVarZza, zzderVarZzb, zzflbVar);
    }
}
