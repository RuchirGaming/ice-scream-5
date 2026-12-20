package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface zzflb extends ExecutorService {
    zzfla<?> zza(Runnable runnable);

    <T> zzfla<T> zzb(Callable<T> callable);
}
