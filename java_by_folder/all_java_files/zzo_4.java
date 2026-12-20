package com.google.android.gms.internal.ads;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzo extends Thread {
    private static final boolean zza = zzao.zzb;
    private final BlockingQueue<zzac<?>> zzb;
    private final BlockingQueue<zzac<?>> zzc;
    private final zzm zzd;
    private volatile boolean zze = false;
    private final zzap zzf;
    private final zzt zzg;

    /* JADX WARN: Multi-variable type inference failed */
    public zzo(BlockingQueue blockingQueue, BlockingQueue<zzac<?>> blockingQueue2, BlockingQueue<zzac<?>> blockingQueue3, zzm zzmVar, zzt zztVar) {
        this.zzb = blockingQueue;
        this.zzc = blockingQueue2;
        this.zzd = blockingQueue3;
        this.zzg = zzmVar;
        this.zzf = new zzap(this, blockingQueue2, zzmVar, null);
    }

    private void zzc() throws InterruptedException {
        zzac<?> zzacVarTake = this.zzb.take();
        zzacVarTake.zzc("cache-queue-take");
        zzacVarTake.zze(1);
        try {
            zzacVarTake.zzl();
            zzl zzlVarZza = this.zzd.zza(zzacVarTake.zzi());
            if (zzlVarZza == null) {
                zzacVarTake.zzc("cache-miss");
                if (!this.zzf.zzc(zzacVarTake)) {
                    this.zzc.put(zzacVarTake);
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (zzlVarZza.zza(jCurrentTimeMillis)) {
                zzacVarTake.zzc("cache-hit-expired");
                zzacVarTake.zzj(zzlVarZza);
                if (!this.zzf.zzc(zzacVarTake)) {
                    this.zzc.put(zzacVarTake);
                }
                return;
            }
            zzacVarTake.zzc("cache-hit");
            zzai<?> zzaiVarZzr = zzacVarTake.zzr(new zzy(zzlVarZza.zza, zzlVarZza.zzg));
            zzacVarTake.zzc("cache-hit-parsed");
            if (!zzaiVarZzr.zzc()) {
                zzacVarTake.zzc("cache-parsing-failed");
                this.zzd.zzd(zzacVarTake.zzi(), true);
                zzacVarTake.zzj(null);
                if (!this.zzf.zzc(zzacVarTake)) {
                    this.zzc.put(zzacVarTake);
                }
                return;
            }
            if (zzlVarZza.zzf < jCurrentTimeMillis) {
                zzacVarTake.zzc("cache-hit-refresh-needed");
                zzacVarTake.zzj(zzlVarZza);
                zzaiVarZzr.zzd = true;
                if (this.zzf.zzc(zzacVarTake)) {
                    this.zzg.zza(zzacVarTake, zzaiVarZzr, null);
                } else {
                    this.zzg.zza(zzacVarTake, zzaiVarZzr, new zzn(this, zzacVarTake));
                }
            } else {
                this.zzg.zza(zzacVarTake, zzaiVarZzr, null);
            }
        } finally {
            zzacVarTake.zze(2);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (zza) {
            zzao.zza("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.zzd.zzc();
        while (true) {
            try {
                zzc();
            } catch (InterruptedException unused) {
                if (this.zze) {
                    Thread.currentThread().interrupt();
                    return;
                }
                zzao.zzc("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    public final void zza() {
        this.zze = true;
        interrupt();
    }
}
