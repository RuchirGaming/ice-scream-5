package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzqk {
    public final zzqn zza;
    public final zzqn zzb;

    public zzqk(zzqn zzqnVar, zzqn zzqnVar2) {
        this.zza = zzqnVar;
        this.zzb = zzqnVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzqk zzqkVar = (zzqk) obj;
            if (this.zza.equals(zzqkVar.zza) && this.zzb.equals(zzqkVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String string;
        String strValueOf = String.valueOf(this.zza);
        if (this.zza.equals(this.zzb)) {
            string = "";
        } else {
            String strValueOf2 = String.valueOf(this.zzb);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf2).length() + 2);
            sb.append(", ");
            sb.append(strValueOf2);
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 2 + String.valueOf(string).length());
        sb2.append(Constants.RequestParameters.LEFT_BRACKETS);
        sb2.append(strValueOf);
        sb2.append(string);
        sb2.append(Constants.RequestParameters.RIGHT_BRACKETS);
        return sb2.toString();
    }
}
