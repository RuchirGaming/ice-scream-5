package com.facebook.ads.redexgen.X;

import android.os.Parcel;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class EN {
    public final int A00;
    public final long A01;
    public final long A02;

    public EN(int i, long j, long j2) {
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
    }

    public /* synthetic */ EN(int i, long j, long j2, EM em) {
        this(i, j, j2);
    }

    public static EN A00(Parcel parcel) {
        return new EN(parcel.readInt(), parcel.readLong(), parcel.readLong());
    }

    public final void A01(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A01);
    }
}
