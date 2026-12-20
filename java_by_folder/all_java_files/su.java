package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class su extends ss {
    public static final Parcelable.Creator<su> CREATOR = new Parcelable.Creator<su>() { // from class: com.yandex.mobile.ads.impl.su.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ su[] newArray(int i) {
            return new su[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ su createFromParcel(Parcel parcel) {
            return new su(parcel);
        }
    };
    public final int a;
    public final int b;
    public final int c;
    public final int[] d;
    public final int[] e;

    @Override // com.yandex.mobile.ads.impl.ss, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public su(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super(MlltFrame.ID);
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = iArr;
        this.e = iArr2;
    }

    su(Parcel parcel) {
        super(MlltFrame.ID);
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = (int[]) yw.a(parcel.createIntArray());
        this.e = (int[]) yw.a(parcel.createIntArray());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            su suVar = (su) obj;
            if (this.a == suVar.a && this.b == suVar.b && this.c == suVar.c && Arrays.equals(this.d, suVar.d) && Arrays.equals(this.e, suVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.b) * 31) + this.c) * 31) + Arrays.hashCode(this.d)) * 31) + Arrays.hashCode(this.e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeIntArray(this.e);
    }
}
