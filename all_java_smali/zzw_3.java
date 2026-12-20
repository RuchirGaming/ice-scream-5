package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzw extends Thread {
    private final BlockingQueue<zzac<?>> zza;
    private final zzv zzb;
    private final zzm zzc;
    private volatile boolean zzd = false;
    private final zzt zze;

    /* JADX WARN: Multi-variable type inference failed */
    public zzw(BlockingQueue blockingQueue, BlockingQueue<zzac<?>> blockingQueue2, zzv zzvVar, zzm zzmVar, zzt zztVar) {
        this.zza = blockingQueue;
        this.zzb = blockingQueue2;
        this.zzc = zzvVar;
        this.zze = zzmVar;
    }

    private void zzb() throws InterruptedException {
        zzac<?> zzacVarTake = this.zza.take();
        SystemClock.elapsedRealtime();
        zzacVarTake.zze(3);
        try {
            zzacVarTake.zzc("network-queue-take");
            zzacVarTake.zzl();
            TrafficStats.setThreadStatsTag(zzacVarTake.zzb());
            zzy zzyVarZza = this.zzb.zza(zzacVarTake);
            zzacVarTake.zzc("network-http-complete");
            if (zzyVarZza.zze && zzacVarTake.zzq()) {
                zzacVarTake.zzd("not-modified");
                zzacVarTake.zzw();
                return;
            }
            zzai<?> zzaiVarZzr = zzacVarTake.zzr(zzyVarZza);
            zzacVarTake.zzc("network-parse-complete");
            if (zzaiVarZzr.zzb != null) {
                this.zzc.zzb(zzacVarTake.zzi(), zzaiVarZzr.zzb);
                zzacVarTake.zzc("network-cache-written");
            }
            zzacVarTake.zzp();
            this.zze.zza(zzacVarTake, zzaiVarZzr, null);
            zzacVarTake.zzv(zzaiVarZzr);
        } catch (zzal e) {
            SystemClock.elapsedRealtime();
            this.zze.zzb(zzacVarTake, e);
            zzacVarTake.zzw();
        } catch (Exception e2) {
            zzao.zzd(e2, "Unhandled exception %s", e2.toString());
            zzal zzalVar = new zzal(e2);
            SystemClock.elapsedRealtime();
            this.zze.zzb(zzacVarTake, zzalVar);
            zzacVarTake.zzw();
        } finally {
            zzacVarTake.zze(4);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                zzb();
            } catch (InterruptedException unused) {
                if (this.zzd) {
                    Thread.currentThread().interrupt();
                    return;
                }
                zzao.zzc("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    public final void zza() {
        this.zzd = true;
        interrupt();
    }
}
