package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.ClientLibraryUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzccz {
    public static final zzflb zza;
    public static final zzflb zzb;
    public static final zzflb zzc;
    public static final ScheduledExecutorService zzd;
    public static final zzflb zze;
    public static final zzflb zzf;

    static {
        Executor threadPoolExecutor;
        ExecutorService executorServiceZza;
        ExecutorService executorServiceZzc;
        if (ClientLibraryUtils.isPackageSide()) {
            zzfdw.zza();
            threadPoolExecutor = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new zzccw("Default")));
        } else {
            threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new zzccw("Default"));
        }
        zzccv zzccvVar = null;
        zza = new zzccy(threadPoolExecutor, zzccvVar);
        if (ClientLibraryUtils.isPackageSide()) {
            executorServiceZza = zzfdw.zza().zza(5, new zzccw("Loader"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(5, 5, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzccw("Loader"));
            threadPoolExecutor2.allowCoreThreadTimeOut(true);
            executorServiceZza = threadPoolExecutor2;
        }
        zzb = new zzccy(executorServiceZza, zzccvVar);
        if (ClientLibraryUtils.isPackageSide()) {
            executorServiceZzc = zzfdw.zza().zzc(new zzccw("Activeview"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzccw("Activeview"));
            threadPoolExecutor3.allowCoreThreadTimeOut(true);
            executorServiceZzc = threadPoolExecutor3;
        }
        zzc = new zzccy(executorServiceZzc, zzccvVar);
        zzd = new zzccv(3, new zzccw("Schedule"));
        zze = new zzccy(new zzccx(), zzccvVar);
        zzf = new zzccy(zzflh.zza(), zzccvVar);
    }
}
