package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfaq {
    private final ArrayDeque<zzfap> zzc = new ArrayDeque<>();
    private zzfap zzd = null;
    private final BlockingQueue<Runnable> zza = new LinkedBlockingQueue();
    private final ThreadPoolExecutor zzb = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, this.zza);

    private final void zzc() {
        zzfap zzfapVarPoll = this.zzc.poll();
        this.zzd = zzfapVarPoll;
        if (zzfapVarPoll != null) {
            zzfapVarPoll.executeOnExecutor(this.zzb, new Object[0]);
        }
    }

    public final void zza(zzfap zzfapVar) {
        zzfapVar.zzb(this);
        this.zzc.add(zzfapVar);
        if (this.zzd == null) {
            zzc();
        }
    }

    public final void zzb(zzfap zzfapVar) {
        this.zzd = null;
        zzc();
    }
}
