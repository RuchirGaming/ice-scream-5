package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcpf implements zzgdq<Set<zzdcx<com.google.android.gms.ads.internal.overlay.zzo>>> {
    private final zzgeb<zzcox> zza;
    private final zzgeb<Executor> zzb;
    private final zzgeb<JSONObject> zzc;

    public zzcpf(zzgeb<zzcox> zzgebVar, zzgeb<Executor> zzgebVar2, zzgeb<JSONObject> zzgebVar3) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcox zzcoxVarZzb = this.zza.zzb();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        Set setEmptySet = this.zzc.zzb() == null ? Collections.emptySet() : Collections.singleton(new zzdcx(zzcoxVarZzb, zzflbVar));
        zzgdw.zzb(setEmptySet);
        return setEmptySet;
    }
}
