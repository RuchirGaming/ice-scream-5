package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaqs {
    private final ExecutorService zza = zzarj.zzb("Loader:ExtractorMediaPeriod");
    private zzaqp<? extends zzaqq> zzb;
    private IOException zzc;

    public zzaqs(String str) {
    }

    public final <T extends zzaqq> long zza(T t, zzaqo<T> zzaqoVar, int i) {
        Looper looperMyLooper = Looper.myLooper();
        zzaqu.zzd(looperMyLooper != null);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new zzaqp(this, looperMyLooper, t, zzaqoVar, i, jElapsedRealtime).zzb(0L);
        return jElapsedRealtime;
    }

    public final boolean zzb() {
        return this.zzb != null;
    }

    public final void zzc() {
        this.zzb.zzc(false);
    }

    public final void zzd(Runnable runnable) {
        zzaqp<? extends zzaqq> zzaqpVar = this.zzb;
        if (zzaqpVar != null) {
            zzaqpVar.zzc(true);
        }
        this.zza.execute(runnable);
        this.zza.shutdown();
    }

    public final void zze(int i) throws IOException {
        IOException iOException = this.zzc;
        if (iOException != null) {
            throw iOException;
        }
        zzaqp<? extends zzaqq> zzaqpVar = this.zzb;
        if (zzaqpVar != null) {
            zzaqpVar.zza(zzaqpVar.zza);
        }
    }
}
