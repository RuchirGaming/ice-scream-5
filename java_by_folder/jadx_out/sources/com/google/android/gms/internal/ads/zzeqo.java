package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeqo implements zzgdq<zzeqj<zzdmg, zzdmb>> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzeur> zzb;
    private final zzgeb<zzevj> zzc;

    public zzeqo(zzgeb<Context> zzgebVar, zzgeb<zzeur> zzgebVar2, zzgeb<zzevj> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeqj<zzdmg, zzdmb> zzb() {
        Context contextZzb = this.zza.zzb();
        zzeur zzeurVarZzb = this.zzb.zzb();
        zzevj zzevjVarZzb = this.zzc.zzb();
        if (((Integer) zzbba.zzc().zzb(zzbfq.zzey)).intValue() <= 0) {
            return new zzepz();
        }
        zzevi zzeviVarZza = zzevjVarZzb.zza(zzeuz.Rewarded, contextZzb, zzeurVarZzb, new zzepo(new zzepk()));
        return new zzepq(new zzeqa(new zzepz()), new zzepw(zzeviVarZza.zza, zzccz.zza), zzeviVarZza.zzb, zzccz.zza);
    }
}
