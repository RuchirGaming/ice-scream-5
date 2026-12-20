package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdof implements zzgdq<Set<zzdcx<zzexm>>> {
    private final zzgeb<Executor> zza;
    private final zzgeb<zzdox> zzb;

    public zzdof(zzgeb<Executor> zzgebVar, zzgeb<zzdox> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        Set setSingleton = ((Boolean) zzbba.zzc().zzb(zzbfq.zzde)).booleanValue() ? Collections.singleton(new zzdcx(((zzdoy) this.zzb).zzb(), zzflbVar)) : Collections.emptySet();
        zzgdw.zzb(setSingleton);
        return setSingleton;
    }
}
