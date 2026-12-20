package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sy extends sz {
    public static final Parcelable.Creator<sy> CREATOR = new Parcelable.Creator<sy>() { // from class: com.yandex.mobile.ads.impl.sy.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ sy[] newArray(int i) {
            return new sy[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ sy createFromParcel(Parcel parcel) {
            return new sy(parcel, (byte) 0);
        }
    };
    public final long a;
    public final long b;
    public final byte[] c;

    /* synthetic */ sy(Parcel parcel, byte b) {
        this(parcel);
    }

    private sy(long j, byte[] bArr, long j2) {
        this.a = j2;
        this.b = j;
        this.c = bArr;
    }

    private sy(Parcel parcel) {
        this.a = parcel.readLong();
        this.b = parcel.readLong();
        this.c = (byte[]) yw.a(parcel.createByteArray());
    }

    static sy a(yk ykVar, int i, long j) {
        long jM = ykVar.m();
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        ykVar.a(bArr, 0, i2);
        return new sy(jM, bArr, j);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
        parcel.writeByteArray(this.c);
    }
}
