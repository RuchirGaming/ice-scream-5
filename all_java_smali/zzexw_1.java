package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzexw implements zzgdq<zzexv> {
    private final zzgeb<zzeyb> zza;
    private final zzgeb<zzeyi> zzb;
    private final zzgeb<ScheduledExecutorService> zzc;

    public zzexw(zzgeb<zzeyb> zzgebVar, zzgeb<zzeyi> zzgebVar2, zzgeb<ScheduledExecutorService> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgdk zzgdkVarZzc = zzgdp.zzc(this.zza);
        zzgdk zzgdkVarZzc2 = zzgdp.zzc(this.zzb);
        Object zzexyVar = ((Boolean) zzbba.zzc().zzb(zzbfq.zzfO)).booleanValue() ? new zzexy((zzexv) zzgdkVarZzc.zzb(), this.zzc.zzb()) : (zzexv) zzgdkVarZzc2.zzb();
        zzgdw.zzb(zzexyVar);
        return zzexyVar;
    }
}
