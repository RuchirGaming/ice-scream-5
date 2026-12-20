package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcoz implements zzgdq<zzcos> {
    private final zzgeb<zzase> zza;
    private final zzgeb<zzbqn> zzb;
    private final zzgeb<Executor> zzc;

    public zzcoz(zzgeb<zzase> zzgebVar, zzgeb<zzbqn> zzgebVar2, zzgeb<Executor> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzase zzaseVarZzb = this.zza.zzb();
        zzbqn zzbqnVarZzb = this.zzb.zzb();
        zzflb zzflbVarZza = zzevz.zza();
        zzgdw.zzb(zzflbVarZza);
        return new zzcos(zzaseVarZzb.zzd(), zzbqnVarZzb, zzflbVarZza);
    }
}
