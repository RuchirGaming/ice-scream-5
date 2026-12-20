package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzaho implements zzagf {
    private static final List<zzahn> zza = new ArrayList(50);
    private final Handler zzb;

    public zzaho(Handler handler) {
        this.zzb = handler;
    }

    static /* synthetic */ void zzk(zzahn zzahnVar) {
        synchronized (zza) {
            if (zza.size() < 50) {
                zza.add(zzahnVar);
            }
        }
    }

    private static zzahn zzl() {
        zzahn zzahnVar;
        synchronized (zza) {
            zzahnVar = zza.isEmpty() ? new zzahn(null) : zza.remove(zza.size() - 1);
        }
        return zzahnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzagf
    public final boolean zza(int i) {
        return this.zzb.hasMessages(0);
    }

    @Override // com.google.android.gms.internal.ads.zzagf
    public final zzage zzb(int i) {
        zzahn zzahnVarZzl = zzl();
        zzahnVarZzl.zzb(this.zzb.obtainMessage(i), this);
        return zzahnVarZzl;
    }

    @Override // com.google.android.gms.internal.ads.zzagf
    public final zzage zzc(int i, Object obj) {
        zzahn zzahnVarZzl = zzl();
        zzahnVarZzl.zzb(this.zzb.obtainMessage(i, obj), this);
        return zzahnVarZzl;
    }

    @Override // com.google.android.gms.internal.ads.zzagf
    public final zzage zzd(int i, int i2, int i3) {
        zzahn zzahnVarZzl = zzl();
        zzahnVarZzl.zzb(this.zzb.obtainMessage(1, i2, 0), this);
        return zzahnVarZzl;
    }

    @Override // com.google.android.gms.internal.ads.zzagf
    public final boolean zze(zzage zzageVar) {
        return ((zzahn) zzageVar).zzc(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzagf
    public final boolean zzf(int i) {
        return this.zzb.sendEmptyMessage(i);
    }

    @Override // com.google.android.gms.internal.ads.zzagf
    public final boolean zzg(int i, long j) {
        return this.zzb.sendEmptyMessageAtTime(2, j);
    }

    @Override // com.google.android.gms.internal.ads.zzagf
    public final void zzh(int i) {
        this.zzb.removeMessages(2);
    }

    @Override // com.google.android.gms.internal.ads.zzagf
    public final void zzi(Object obj) {
        this.zzb.removeCallbacksAndMessages(null);
    }

    @Override // com.google.android.gms.internal.ads.zzagf
    public final boolean zzj(Runnable runnable) {
        return this.zzb.post(runnable);
    }
}
