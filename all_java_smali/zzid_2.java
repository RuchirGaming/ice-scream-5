package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzid extends Exception {
    public static final zzhw<zzid> zzi = zzic.zza;
    public final int zza;
    public final String zzb;
    public final int zzc;
    public final zzjq zzd;
    public final int zze;
    public final long zzf;
    public final zzaai zzg;
    final boolean zzh;
    private final Throwable zzj;

    private zzid(int i, Throwable th) {
        this(i, th, null, null, -1, null, 4, false);
    }

    public static zzid zza(IOException iOException) {
        return new zzid(0, iOException);
    }

    public static zzid zzb(Exception exc) {
        return new zzid(1, exc, null, null, -1, null, 4, false);
    }

    public static zzid zzc(Throwable th, String str, int i, zzjq zzjqVar, int i2, boolean z) {
        return new zzid(1, th, null, str, i, zzjqVar, zzjqVar == null ? 4 : i2, z);
    }

    public static zzid zzd(RuntimeException runtimeException) {
        return new zzid(2, runtimeException);
    }

    final zzid zze(zzaai zzaaiVar) {
        String message = getMessage();
        int i = zzaht.zza;
        return new zzid(message, this.zzj, this.zza, this.zzb, this.zzc, this.zzd, this.zze, zzaaiVar, this.zzf, this.zzh);
    }

    private zzid(int i, Throwable th, String str, String str2, int i2, zzjq zzjqVar, int i3, boolean z) {
        String string;
        if (i == 0) {
            string = "Source error";
        } else if (i != 1) {
            string = "Unexpected runtime error";
        } else {
            String strValueOf = String.valueOf(zzjqVar);
            String strZzc = zzhx.zzc(i3);
            int length = String.valueOf(str2).length();
            StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(strValueOf).length() + strZzc.length());
            sb.append(str2);
            sb.append(" error, index=");
            sb.append(i2);
            sb.append(", format=");
            sb.append(strValueOf);
            sb.append(", format_supported=");
            sb.append(strZzc);
            string = sb.toString();
        }
        if (!TextUtils.isEmpty(null)) {
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 2 + "null".length());
            sb2.append(strValueOf2);
            sb2.append(": null");
            string = sb2.toString();
        }
        this(string, th, i, str2, i2, zzjqVar, i3, null, SystemClock.elapsedRealtime(), z);
    }

    private zzid(String str, Throwable th, int i, String str2, int i2, zzjq zzjqVar, int i3, zzaai zzaaiVar, long j, boolean z) {
        super(str, th);
        boolean z2 = true;
        if (z) {
            if (i == 1) {
                i = 1;
            } else {
                z2 = false;
            }
        }
        zzafs.zza(z2);
        this.zza = i;
        this.zzj = th;
        this.zzb = str2;
        this.zzc = i2;
        this.zzd = zzjqVar;
        this.zze = i3;
        this.zzg = zzaaiVar;
        this.zzf = j;
        this.zzh = z;
    }
}
