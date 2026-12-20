package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class tu implements Parcelable {
    public static final Parcelable.Creator<tu> CREATOR = new Parcelable.Creator<tu>() { // from class: com.yandex.mobile.ads.impl.tu.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ tu[] newArray(int i) {
            return new tu[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ tu createFromParcel(Parcel parcel) {
            return new tu(parcel);
        }
    };
    public final int a;
    private final le[] b;
    private int c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public tu(le... leVarArr) {
        xu.b(true);
        this.b = leVarArr;
        this.a = 1;
    }

    tu(Parcel parcel) {
        int i = parcel.readInt();
        this.a = i;
        this.b = new le[i];
        for (int i2 = 0; i2 < this.a; i2++) {
            this.b[i2] = (le) parcel.readParcelable(le.class.getClassLoader());
        }
    }

    public final le a(int i) {
        return this.b[i];
    }

    public final int a(le leVar) {
        int i = 0;
        while (true) {
            le[] leVarArr = this.b;
            if (i >= leVarArr.length) {
                return -1;
            }
            if (leVar == leVarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public final int hashCode() {
        if (this.c == 0) {
            this.c = Arrays.hashCode(this.b) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        }
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            tu tuVar = (tu) obj;
            if (this.a == tuVar.a && Arrays.equals(this.b, tuVar.b)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        for (int i2 = 0; i2 < this.a; i2++) {
            parcel.writeParcelable(this.b[i2], 0);
        }
    }
}
