package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzfbb {
    public static final /* synthetic */ int zza = 0;
    private static volatile zzca zzf = zzca.UNKNOWN;
    private final Context zzb;
    private final Executor zzc;
    private final Task<zzfdh> zzd;
    private final boolean zze;

    zzfbb(Context context, Executor executor, Task<zzfdh> task, boolean z) {
        this.zzb = context;
        this.zzc = executor;
        this.zzd = task;
        this.zze = z;
    }

    static void zza(zzca zzcaVar) {
        zzf = zzcaVar;
    }

    public static zzfbb zzb(final Context context, Executor executor, boolean z) {
        return new zzfbb(context, executor, Tasks.call(executor, new Callable(context) { // from class: com.google.android.gms.internal.ads.zzfay
            private final Context zza;

            {
                this.zza = context;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new zzfdh(this.zza, "GLAS", null);
            }
        }), z);
    }

    private final Task<Boolean> zzh(final int i, long j, Exception exc, String str, Map<String, String> map, String str2) {
        if (!this.zze) {
            return this.zzd.continueWith(this.zzc, zzfaz.zza);
        }
        final zzbv zzbvVarZza = zzcb.zza();
        zzbvVarZza.zza(this.zzb.getPackageName());
        zzbvVarZza.zzb(j);
        zzbvVarZza.zzg(zzf);
        if (exc != null) {
            zzbvVarZza.zzc(zzffc.zzb(exc));
            zzbvVarZza.zzd(exc.getClass().getName());
        }
        if (str2 != null) {
            zzbvVarZza.zze(str2);
        }
        if (str != null) {
            zzbvVarZza.zzf(str);
        }
        return this.zzd.continueWith(this.zzc, new Continuation(zzbvVarZza, i) { // from class: com.google.android.gms.internal.ads.zzfba
            private final zzbv zza;
            private final int zzb;

            {
                this.zza = zzbvVarZza;
                this.zzb = i;
            }

            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                zzbv zzbvVar = this.zza;
                int i2 = this.zzb;
                int i3 = zzfbb.zza;
                if (!task.isSuccessful()) {
                    return false;
                }
                zzfdg zzfdgVarZza = ((zzfdh) task.getResult()).zza(zzbvVar.zzah().zzao());
                zzfdgVarZza.zzc(i2);
                zzfdgVarZza.zza();
                return true;
            }
        });
    }

    public final Task<Boolean> zzc(int i, long j) {
        return zzh(i, j, null, null, null, null);
    }

    public final Task<Boolean> zzd(int i, long j, Exception exc) {
        return zzh(i, j, exc, null, null, null);
    }

    public final Task<Boolean> zze(int i, long j, String str, Map<String, String> map) {
        return zzh(i, j, null, str, null, null);
    }

    public final Task<Boolean> zzf(int i, String str) {
        return zzh(i, 0L, null, null, null, str);
    }

    public final Task<Boolean> zzg(int i, long j, String str) {
        return zzh(i, j, null, null, null, str);
    }
}
