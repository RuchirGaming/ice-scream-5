package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzyi extends zzyv {
    public static final Parcelable.Creator<zzyi> CREATOR = new zzyh();
    public final byte[] zza;

    /* JADX WARN: Illegal instructions before constructor call */
    zzyi(Parcel parcel) {
        String string = parcel.readString();
        int i = zzaht.zza;
        super(string);
        this.zza = (byte[]) zzaht.zzd(parcel.createByteArray());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzyi zzyiVar = (zzyi) obj;
            if (this.zzf.equals(zzyiVar.zzf) && Arrays.equals(this.zza, zzyiVar.zza)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zzf.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.zza);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.zzf);
        parcel.writeByteArray(this.zza);
    }

    public zzyi(String str, byte[] bArr) {
        super(str);
        this.zza = bArr;
    }
}
