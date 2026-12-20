package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeyl implements zzgdq<zzeyk> {
    private final zzgeb<zzebo> zza;
    private final zzgeb<zzcct> zzb;
    private final zzgeb<String> zzc;
    private final zzgeb<String> zzd;
    private final zzgeb<Context> zze;
    private final zzgeb<zzetf> zzf;
    private final zzgeb<Clock> zzg;
    private final zzgeb<zzfb> zzh;

    public zzeyl(zzgeb<zzebo> zzgebVar, zzgeb<zzcct> zzgebVar2, zzgeb<String> zzgebVar3, zzgeb<String> zzgebVar4, zzgeb<Context> zzgebVar5, zzgeb<zzetf> zzgebVar6, zzgeb<Clock> zzgebVar7, zzgeb<zzfb> zzgebVar8) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
        this.zzf = zzgebVar6;
        this.zzg = zzgebVar7;
        this.zzh = zzgebVar8;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeyk(this.zza.zzb(), ((zzckn) this.zzb).zza(), ((zzcvw) this.zzc).zzb(), this.zzd.zzb(), this.zze.zzb(), ((zzcvx) this.zzf).zza(), this.zzg.zzb(), this.zzh.zzb());
    }
}
