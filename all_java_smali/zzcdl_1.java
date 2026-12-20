package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
@Deprecated
public class zzcdl<T> {
    private final zzcde<T> zza = new zzcde<>();
    private final AtomicInteger zzb = new AtomicInteger(0);

    public zzcdl() {
        zzfks.zzp(this.zza, new zzcdj(this), zzccz.zzf);
    }

    @Deprecated
    public final void zze(zzcdi<T> zzcdiVar, zzcdg zzcdgVar) {
        zzfks.zzp(this.zza, new zzcdk(this, zzcdiVar, zzcdgVar), zzccz.zzf);
    }

    @Deprecated
    public final void zzf(T t) {
        this.zza.zzc(t);
    }

    @Deprecated
    public final void zzg() {
        this.zza.zzd(new Exception());
    }

    @Deprecated
    public final int zzh() {
        return this.zzb.get();
    }
}
