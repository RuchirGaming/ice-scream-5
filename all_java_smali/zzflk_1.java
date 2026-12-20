package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzflk<V> implements Runnable {

    @NullableDecl
    zzflm<V> zza;

    zzflk(zzflm<V> zzflmVar) {
        this.zza = zzflmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfla<? extends V> zzflaVar;
        zzflm<V> zzflmVar = this.zza;
        if (zzflmVar == null || (zzflaVar = ((zzflm) zzflmVar).zza) == null) {
            return;
        }
        this.zza = null;
        if (zzflaVar.isDone()) {
            zzflmVar.zzj(zzflaVar);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = ((zzflm) zzflmVar).zzb;
            zzflm.zzy(zzflmVar, null);
            String string = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        StringBuilder sb = new StringBuilder(75);
                        sb.append("Timed out");
                        sb.append(" (timeout delayed by ");
                        sb.append(jAbs);
                        sb.append(" ms after scheduled time)");
                        string = sb.toString();
                    }
                } catch (Throwable th) {
                    zzflmVar.zzi(new zzfll(string, null));
                    throw th;
                }
            }
            String strValueOf = String.valueOf(string);
            String strValueOf2 = String.valueOf(zzflaVar);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 2 + String.valueOf(strValueOf2).length());
            sb2.append(strValueOf);
            sb2.append(": ");
            sb2.append(strValueOf2);
            zzflmVar.zzi(new zzfll(sb2.toString(), null));
            zzflaVar.cancel(true);
        } catch (Throwable th2) {
            zzflaVar.cancel(true);
            throw th2;
        }
    }
}
