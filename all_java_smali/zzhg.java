package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzhg implements Callable {
    protected final String zza = getClass().getSimpleName();
    protected final zzfy zzb;
    protected final String zzc;
    protected final String zzd;
    protected final zzcn zze;
    protected Method zzf;
    protected final int zzg;
    protected final int zzh;

    public zzhg(zzfy zzfyVar, String str, String str2, zzcn zzcnVar, int i, int i2) {
        this.zzb = zzfyVar;
        this.zzc = str;
        this.zzd = str2;
        this.zze = zzcnVar;
        this.zzg = i;
        this.zzh = i2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        zzb();
        return null;
    }

    protected abstract void zza() throws IllegalAccessException, InvocationTargetException;

    public Void zzb() throws Exception {
        int i;
        try {
            long jNanoTime = System.nanoTime();
            Method methodZzp = this.zzb.zzp(this.zzc, this.zzd);
            this.zzf = methodZzp;
            if (methodZzp == null) {
                return null;
            }
            zza();
            zzew zzewVarZzi = this.zzb.zzi();
            if (zzewVarZzi != null && (i = this.zzg) != Integer.MIN_VALUE) {
                zzewVarZzi.zza(this.zzh, i, (System.nanoTime() - jNanoTime) / 1000, null, null);
            }
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
        return null;
    }
}
