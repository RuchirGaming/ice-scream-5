package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzflh {
    public static Executor zza() {
        return zzfkg.INSTANCE;
    }

    public static zzflb zzb(ExecutorService executorService) {
        if (executorService instanceof zzflb) {
            return (zzflb) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new zzflg((ScheduledExecutorService) executorService) : new zzfld(executorService);
    }

    static Executor zzc(Executor executor, zzfjl<?> zzfjlVar) {
        if (executor != null) {
            return executor == zzfkg.INSTANCE ? executor : new zzflc(executor, zzfjlVar);
        }
        throw null;
    }
}
