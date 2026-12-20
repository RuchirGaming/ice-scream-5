package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzapx {
    private int zza;
    private final zzapp[] zzb;

    public zzapx(zzapp[] zzappVarArr, byte... bArr) {
        this.zzb = zzappVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.zzb, ((zzapx) obj).zzb);
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.zzb) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        this.zza = iHashCode;
        return iHashCode;
    }

    public final zzapp zza(int i) {
        return this.zzb[i];
    }

    public final zzapp[] zzb() {
        return (zzapp[]) this.zzb.clone();
    }
}
