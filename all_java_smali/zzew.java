package com.google.android.gms.internal.ads;

import android.os.Build;
import android.os.ConditionVariable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzew {
    protected volatile Boolean zzb;
    private final zzfy zzc;
    private static final ConditionVariable zzd = new ConditionVariable();
    protected static volatile zzfdh zza = null;
    private static volatile Random zze = null;

    public zzew(zzfy zzfyVar) {
        this.zzc = zzfyVar;
        zzfyVar.zzd().execute(new zzev(this));
    }

    public static final int zzd() {
        try {
            return Build.VERSION.SDK_INT >= 21 ? ThreadLocalRandom.current().nextInt() : zze().nextInt();
        } catch (RuntimeException unused) {
            return zze().nextInt();
        }
    }

    private static Random zze() {
        if (zze == null) {
            synchronized (zzew.class) {
                if (zze == null) {
                    zze = new Random();
                }
            }
        }
        return zze;
    }

    public final void zza(int i, int i2, long j, String str, Exception exc) {
        try {
            zzd.block();
            if (!this.zzb.booleanValue() || zza == null) {
                return;
            }
            zzbv zzbvVarZza = zzcb.zza();
            zzbvVarZza.zza(this.zzc.zza.getPackageName());
            zzbvVarZza.zzb(j);
            if (str != null) {
                zzbvVarZza.zze(str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                zzfwq.zzc(exc, new PrintWriter(stringWriter));
                zzbvVarZza.zzc(stringWriter.toString());
                zzbvVarZza.zzd(exc.getClass().getName());
            }
            zzfdg zzfdgVarZza = zza.zza(zzbvVarZza.zzah().zzao());
            zzfdgVarZza.zzc(i);
            if (i2 != -1) {
                zzfdgVarZza.zzb(i2);
            }
            zzfdgVarZza.zza();
        } catch (Exception unused) {
        }
    }
}
