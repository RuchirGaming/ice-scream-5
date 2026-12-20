package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdbi implements zzgdq<zzcwj> {
    private final zzdbh zza;
    private final zzgeb<Set<zzdcx<zzcwk>>> zzb;

    public zzdbi(zzdbh zzdbhVar, zzgeb<Set<zzdcx<zzcwk>>> zzgebVar) {
        this.zza = zzdbhVar;
        this.zzb = zzgebVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcwj zzcwjVarZzo = this.zza.zzo(((zzgdz) this.zzb).zzb());
        zzgdw.zzb(zzcwjVarZzo);
        return zzcwjVarZzo;
    }
}
