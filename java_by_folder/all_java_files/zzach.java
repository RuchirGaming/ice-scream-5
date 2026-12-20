package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzach implements Parcelable {
    public final int zzb;
    private final zzacf[] zzc;
    private int zzd;
    public static final zzach zza = new zzach(new zzacf[0]);
    public static final Parcelable.Creator<zzach> CREATOR = new zzacg();

    zzach(Parcel parcel) {
        int i = parcel.readInt();
        this.zzb = i;
        this.zzc = new zzacf[i];
        for (int i2 = 0; i2 < this.zzb; i2++) {
            this.zzc[i2] = (zzacf) parcel.readParcelable(zzacf.class.getClassLoader());
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzach zzachVar = (zzach) obj;
            if (this.zzb == zzachVar.zzb && Arrays.equals(this.zzc, zzachVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzd;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.zzc);
        this.zzd = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.zzb);
        for (int i2 = 0; i2 < this.zzb; i2++) {
            parcel.writeParcelable(this.zzc[i2], 0);
        }
    }

    public final zzacf zza(int i) {
        return this.zzc[i];
    }

    public final int zzb(zzacf zzacfVar) {
        for (int i = 0; i < this.zzb; i++) {
            if (this.zzc[i] == zzacfVar) {
                return i;
            }
        }
        return -1;
    }

    public zzach(zzacf... zzacfVarArr) {
        this.zzc = zzacfVarArr;
        this.zzb = zzacfVarArr.length;
    }
}
