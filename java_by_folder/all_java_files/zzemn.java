package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzemn implements zzgdq<zzeml> {
    private final zzgeb<zzauv> zza;
    private final zzgeb<zzflb> zzb;
    private final zzgeb<Context> zzc;

    public zzemn(zzgeb<zzauv> zzgebVar, zzgeb<zzflb> zzgebVar2, zzgeb<Context> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzauv zzauvVar = new zzauv();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return new zzeml(zzauvVar, zzflbVar, ((zzcke) this.zzc).zza(), null);
    }
}
