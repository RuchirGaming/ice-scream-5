package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgo implements Callable {
    private final zzfy zza;
    private final zzcn zzb;

    public zzgo(zzfy zzfyVar, zzcn zzcnVar) {
        this.zza = zzfyVar;
        this.zzb = zzcnVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        if (this.zza.zzn() != null) {
            this.zza.zzn().get();
        }
        zzdc zzdcVarZzm = this.zza.zzm();
        if (zzdcVarZzm == null) {
            return null;
        }
        try {
            synchronized (this.zzb) {
                try {
                    zzcn zzcnVar = this.zzb;
                    byte[] bArrZzao = zzdcVarZzm.zzao();
                    zzcnVar.zzaj(bArrZzao, 0, bArrZzao.length, zzfxy.zza());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        } catch (zzfyy | NullPointerException unused) {
            return null;
        }
    }
}
