package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzalq implements Comparator<zzalp>, Parcelable {
    public static final Parcelable.Creator<zzalq> CREATOR = new zzaln();
    public final int zza;
    private final zzalp[] zzb;
    private int zzc;

    zzalq(Parcel parcel) {
        zzalp[] zzalpVarArr = (zzalp[]) parcel.createTypedArray(zzalp.CREATOR);
        this.zzb = zzalpVarArr;
        this.zza = zzalpVarArr.length;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzalp zzalpVar, zzalp zzalpVar2) {
        zzalp zzalpVar3 = zzalpVar;
        zzalp zzalpVar4 = zzalpVar2;
        if (zzaje.zzb.equals(zzalpVar3.zze)) {
            return !zzaje.zzb.equals(zzalpVar4.zze) ? 1 : 0;
        }
        return zzalpVar3.zze.compareTo(zzalpVar4.zze);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.zzb, ((zzalq) obj).zzb);
    }

    public final int hashCode() {
        int i = this.zzc;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.zzb);
        this.zzc = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedArray(this.zzb, 0);
    }

    public final zzalp zza(int i) {
        return this.zzb[i];
    }

    public zzalq(List<zzalp> list) {
        this(false, (zzalp[]) list.toArray(new zzalp[list.size()]));
    }

    private zzalq(boolean z, zzalp... zzalpVarArr) {
        zzalpVarArr = z ? (zzalp[]) zzalpVarArr.clone() : zzalpVarArr;
        Arrays.sort(zzalpVarArr, this);
        int i = 1;
        while (true) {
            int length = zzalpVarArr.length;
            if (i >= length) {
                this.zzb = zzalpVarArr;
                this.zza = length;
                return;
            } else {
                if (zzalpVarArr[i - 1].zze.equals(zzalpVarArr[i].zze)) {
                    String strValueOf = String.valueOf(zzalpVarArr[i].zze);
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 25);
                    sb.append("Duplicate data for uuid: ");
                    sb.append(strValueOf);
                    throw new IllegalArgumentException(sb.toString());
                }
                i++;
            }
        }
    }

    public zzalq(zzalp... zzalpVarArr) {
        this(true, zzalpVarArr);
    }
}
