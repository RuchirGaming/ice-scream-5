package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcha extends zzcgs implements zzcek {
    public static final /* synthetic */ int zzd = 0;
    private zzcel zze;
    private String zzf;
    private boolean zzg;
    private boolean zzh;

    public zzcha(zzceu zzceuVar, zzcet zzcetVar) {
        super(zzceuVar);
        Context context = zzceuVar.getContext();
        zzcel zzchrVar = zzcetVar.zzm ? new zzchr(context, zzcetVar, this.zzc.get()) : new zzcgb(context, zzcetVar, this.zzc.get());
        this.zze = zzchrVar;
        zzchrVar.zzr(this);
    }

    protected static final String zzk(String str) {
        String strValueOf = String.valueOf(zzccg.zzd(str));
        return strValueOf.length() != 0 ? "cache:".concat(strValueOf) : new String("cache:");
    }

    @Override // com.google.android.gms.internal.ads.zzcgs, com.google.android.gms.common.api.Releasable
    public final void release() {
        zzcel zzcelVar = this.zze;
        if (zzcelVar != null) {
            zzcelVar.zzr(null);
            this.zze.zzs();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcek
    public final void zzC() {
        com.google.android.gms.ads.internal.util.zze.zzi("Precache onRenderedFirstFrame");
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    public final boolean zza(String str) {
        return zzb(str, new String[]{str});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.google.android.gms.internal.ads.zzceu] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.google.android.gms.internal.ads.zzcgs, com.google.android.gms.internal.ads.zzcha] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.google.android.gms.internal.ads.zzcha] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [long] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.zzcgs] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11, types: [int] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.StringBuilder] */
    @Override // com.google.android.gms.internal.ads.zzcgs
    public final boolean zzb(String str, String[] strArr) throws Throwable {
        ?? r6;
        String str2;
        ?? r5;
        long j;
        ?? r1;
        String str3;
        long j2;
        ?? r2;
        ?? r15 = this;
        ?? r13 = str;
        r15.zzf = r13;
        String strZzk = zzk(str);
        ?? r17 = "error";
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            r15.zze.zzp(uriArr, r15.zzb);
            zzceu zzceuVar = r15.zzc.get();
            if (zzceuVar != 0) {
                zzceuVar.zzu(strZzk, r15);
            }
            Clock clockZzj = com.google.android.gms.ads.internal.zzs.zzj();
            long jCurrentTimeMillis = clockZzj.currentTimeMillis();
            long jLongValue = ((Long) zzbba.zzc().zzb(zzbfq.zzt)).longValue();
            long jLongValue2 = ((Long) zzbba.zzc().zzb(zzbfq.zzs)).longValue() * 1000;
            long jIntValue = ((Integer) zzbba.zzc().zzb(zzbfq.zzr)).intValue();
            boolean zBooleanValue = ((Boolean) zzbba.zzc().zzb(zzbfq.zzbj)).booleanValue();
            ?? r3 = -1;
            long j3 = jIntValue;
            r13 = r13;
            r15 = r15;
            while (true) {
                synchronized (this) {
                    try {
                        if (clockZzj.currentTimeMillis() - jCurrentTimeMillis > jLongValue2) {
                            long j4 = jLongValue2;
                            StringBuilder sb = new StringBuilder(47);
                            sb.append("Timeout reached. Limit: ");
                            sb.append(j4);
                            sb.append(" ms");
                            throw new IOException(sb.toString());
                        }
                        if (r15.zzg) {
                            throw new IOException("Abort requested before buffering finished. ");
                        }
                        if (!r15.zzh) {
                            if (!r15.zze.zzA()) {
                                throw new IOException("ExoPlayer was released during preloading.");
                            }
                            long jZzH = r15.zze.zzH();
                            if (jZzH > 0) {
                                long jZzN = r15.zze.zzN();
                                if (jZzN != r3) {
                                    try {
                                        long j5 = jZzH;
                                        str3 = strZzk;
                                        try {
                                            zzh(str, strZzk, jZzN, j5, jZzN > 0, zBooleanValue ? r15.zze.zzI() : -1L, zBooleanValue ? r15.zze.zzJ() : -1L, zBooleanValue ? r15.zze.zzK() : -1L, zzcel.zzP(), zzcel.zzQ());
                                            r2 = jZzN;
                                            j2 = jZzH;
                                            r6 = j5;
                                        } catch (Throwable th) {
                                            th = th;
                                            r5 = this;
                                            r6 = str;
                                            str2 = str3;
                                            try {
                                                throw th;
                                            } catch (Exception e) {
                                                e = e;
                                                ?? r4 = r17;
                                                String message = e.getMessage();
                                                ?? sb2 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length());
                                                sb2.append("Failed to preload url ");
                                                sb2.append(r6);
                                                sb2.append(" Exception: ");
                                                sb2.append(message);
                                                com.google.android.gms.ads.internal.util.zze.zzi(sb2.toString());
                                                release();
                                                String canonicalName = e.getClass().getCanonicalName();
                                                String message2 = e.getMessage();
                                                ?? sb3 = new StringBuilder(r4.length() + 2 + String.valueOf(canonicalName).length() + String.valueOf(message2).length());
                                                sb3.append(r4);
                                                sb3.append("/");
                                                sb3.append(canonicalName);
                                                sb3.append(":");
                                                sb3.append(message2);
                                                r5.zzn(r6, str2, r4, sb3.toString());
                                                return false;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r5 = this;
                                        r6 = str;
                                        str2 = strZzk;
                                    }
                                } else {
                                    str3 = strZzk;
                                    j2 = jZzH;
                                    r2 = r3;
                                    r6 = j3;
                                }
                                r5 = (jZzN > j2 ? 1 : (jZzN == j2 ? 0 : -1));
                                if (r5 >= 0) {
                                    zzm(str, str3, j2);
                                } else {
                                    try {
                                        zzcha zzchaVar = this;
                                        r6 = str;
                                        str2 = str3;
                                        if (zzchaVar.zze.zzO() < j3 || jZzN <= 0) {
                                            r1 = r2;
                                            r5 = zzchaVar;
                                            j = j3;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        throw th;
                                    }
                                }
                            } else {
                                j = j3;
                                jLongValue2 = jLongValue2;
                                r6 = r13;
                                str2 = strZzk;
                                r5 = r15;
                                r1 = r3;
                            }
                            try {
                                try {
                                    r5.wait(jLongValue);
                                } catch (InterruptedException unused) {
                                    throw new IOException("Wait interrupted.");
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                r17 = r1;
                                throw th;
                            }
                        }
                        return true;
                    } catch (Throwable th5) {
                        th = th5;
                        r6 = r13;
                        str2 = strZzk;
                        r5 = r15;
                    }
                }
                return true;
                jLongValue = jLongValue;
                r15 = r5;
                r13 = r6;
                strZzk = str2;
                j3 = j;
                jLongValue2 = jLongValue2;
                r3 = r1;
            }
        } catch (Exception e2) {
            e = e2;
            r6 = r13;
            str2 = strZzk;
            r5 = r15;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    public final void zzc(int i) {
        this.zze.zzG(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    public final void zzd(int i) {
        this.zze.zzF(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    public final void zze(int i) {
        this.zze.zzx(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    public final void zzf(int i) {
        this.zze.zzy(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcgs
    public final void zzg() {
        synchronized (this) {
            this.zzg = true;
            notify();
            release();
        }
        String str = this.zzf;
        if (str != null) {
            zzn(this.zzf, zzk(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    public final zzcel zzj() {
        synchronized (this) {
            this.zzh = true;
            notify();
        }
        this.zze.zzr(null);
        zzcel zzcelVar = this.zze;
        this.zze = null;
        return zzcelVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcek
    public final void zzr(final boolean z, final long j) {
        final zzceu zzceuVar = this.zzc.get();
        if (zzceuVar != null) {
            zzccz.zze.execute(new Runnable(zzceuVar, z, j) { // from class: com.google.android.gms.internal.ads.zzcgz
                private final zzceu zza;
                private final boolean zzb;
                private final long zzc;

                {
                    this.zza = zzceuVar;
                    this.zzb = z;
                    this.zzc = j;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zzceu zzceuVar2 = this.zza;
                    boolean z2 = this.zzb;
                    long j2 = this.zzc;
                    int i = zzcha.zzd;
                    zzceuVar2.zzv(z2, j2);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcek
    public final void zzs(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzcek
    public final void zzt(int i, int i2) {
    }

    @Override // com.google.android.gms.internal.ads.zzcek
    public final void zzu(String str, Exception exc) {
        com.google.android.gms.ads.internal.util.zze.zzj("Precache error", exc);
    }

    @Override // com.google.android.gms.internal.ads.zzcek
    public final void zzv(String str, Exception exc) {
        com.google.android.gms.ads.internal.util.zze.zzj("Precache exception", exc);
    }
}
