package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class tv implements Parcelable {
    public final int b;
    private final tu[] c;
    private int d;
    public static final tv a = new tv(new tu[0]);
    public static final Parcelable.Creator<tv> CREATOR = new Parcelable.Creator<tv>() { // from class: com.yandex.mobile.ads.impl.tv.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ tv[] newArray(int i) {
            return new tv[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ tv createFromParcel(Parcel parcel) {
            return new tv(parcel);
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public tv(tu... tuVarArr) {
        this.c = tuVarArr;
        this.b = tuVarArr.length;
    }

    tv(Parcel parcel) {
        int i = parcel.readInt();
        this.b = i;
        this.c = new tu[i];
        for (int i2 = 0; i2 < this.b; i2++) {
            this.c[i2] = (tu) parcel.readParcelable(tu.class.getClassLoader());
        }
    }

    public final tu a(int i) {
        return this.c[i];
    }

    public final int a(tu tuVar) {
        for (int i = 0; i < this.b; i++) {
            if (this.c[i] == tuVar) {
                return i;
            }
        }
        return -1;
    }

    public final int hashCode() {
        if (this.d == 0) {
            this.d = Arrays.hashCode(this.c);
        }
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            tv tvVar = (tv) obj;
            if (this.b == tvVar.b && Arrays.equals(this.c, tvVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
        for (int i2 = 0; i2 < this.b; i2++) {
            parcel.writeParcelable(this.c[i2], 0);
        }
    }
}
