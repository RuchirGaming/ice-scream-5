package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzexq implements zzgdq<zzbqe> {
    private final zzexp zza;
    private final zzgeb<Context> zzb;
    private final zzgeb<zzcct> zzc;

    public zzexq(zzexp zzexpVar, zzgeb<Context> zzgebVar, zzgeb<zzcct> zzgebVar2) {
        this.zza = zzexpVar;
        this.zzb = zzgebVar;
        this.zzc = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbqe zzbqeVarZzb = new zzbpv().zzb(((zzcke) this.zzb).zza(), ((zzckn) this.zzc).zza());
        zzgdw.zzb(zzbqeVarZzb);
        return zzbqeVarZzb;
    }
}
