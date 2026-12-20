package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdou implements zzgdq<Set<zzdcx<zzexm>>> {
    private final zzgeb<String> zza;
    private final zzgeb<Context> zzb;
    private final zzgeb<Executor> zzc;
    private final zzgeb<Map<zzexf, zzdow>> zzd;

    public zzdou(zzgeb<String> zzgebVar, zzgeb<Context> zzgebVar2, zzgeb<Executor> zzgebVar3, zzgeb<Map<zzexf, zzdow>> zzgebVar4) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setEmptySet;
        final String strZza = ((zzenf) this.zza).zza();
        Context contextZza = ((zzcke) this.zzb).zza();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        Map mapZzb = ((zzgdu) this.zzd).zzb();
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzde)).booleanValue()) {
            zzavg zzavgVar = new zzavg(new zzavm(contextZza));
            zzavgVar.zzc(new zzavf(strZza) { // from class: com.google.android.gms.internal.ads.zzdov
                private final String zza;

                {
                    this.zza = strZza;
                }

                @Override // com.google.android.gms.internal.ads.zzavf
                public final void zza(zzawz zzawzVar) {
                    zzawzVar.zzb(this.zza);
                }
            });
            setEmptySet = Collections.singleton(new zzdcx(new zzdox(zzavgVar, mapZzb), zzflbVar));
        } else {
            setEmptySet = Collections.emptySet();
        }
        zzgdw.zzb(setEmptySet);
        return setEmptySet;
    }
}
