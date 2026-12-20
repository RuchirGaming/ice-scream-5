package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.Constants;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzakg {
    public static final zzakg zza = new zzakg(new int[]{2}, 2);
    private final int[] zzb;
    private final int zzc;

    zzakg(int[] iArr, int i) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        this.zzb = iArrCopyOf;
        Arrays.sort(iArrCopyOf);
        this.zzc = 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzakg)) {
            return false;
        }
        zzakg zzakgVar = (zzakg) obj;
        if (!Arrays.equals(this.zzb, zzakgVar.zzb)) {
            return false;
        }
        int i = zzakgVar.zzc;
        return true;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.zzb) * 31) + 2;
    }

    public final String toString() {
        String string = Arrays.toString(this.zzb);
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 67);
        sb.append("AudioCapabilities[maxChannelCount=2, supportedEncodings=");
        sb.append(string);
        sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
        return sb.toString();
    }
}
