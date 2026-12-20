package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzckh implements zzgdq<Set<zzdcx<zzdcl>>> {
    private final zzgeb<zzdwa> zza;
    private final zzgeb<Executor> zzb;

    public zzckh(zzgeb<zzdwa> zzgebVar, zzgeb<Executor> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x003b  */
    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setEmptySet;
        zzdwa zzdwaVarZzb = this.zza.zzb();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzbn)).booleanValue()) {
            if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfN)).booleanValue()) {
                setEmptySet = Collections.singleton(new zzdcx(zzdwaVarZzb, zzflbVar));
            } else {
                setEmptySet = Collections.emptySet();
            }
        } else {
            setEmptySet = Collections.emptySet();
        }
        zzgdw.zzb(setEmptySet);
        return setEmptySet;
    }
}
