package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaqg {
    public final Uri zza;
    public final long zzb;
    public final long zzc;
    public final long zzd;

    public zzaqg(Uri uri, byte[] bArr, long j, long j2, long j3, String str, int i) {
        zzaqu.zza(j >= 0);
        zzaqu.zza(j2 >= 0);
        zzaqu.zza(j3 > 0 || j3 == -1);
        this.zza = uri;
        this.zzb = j;
        this.zzc = j2;
        this.zzd = j3;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String string = Arrays.toString((byte[]) null);
        long j = this.zzb;
        long j2 = this.zzc;
        long j3 = this.zzd;
        int length = String.valueOf(strValueOf).length();
        StringBuilder sb = new StringBuilder(length + 93 + String.valueOf(string).length() + "null".length());
        sb.append("DataSpec[");
        sb.append(strValueOf);
        sb.append(", ");
        sb.append(string);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append(", ");
        sb.append(j3);
        sb.append(", null, 0]");
        return sb.toString();
    }
}
