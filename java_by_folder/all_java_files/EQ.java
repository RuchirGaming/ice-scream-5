package com.facebook.ads.redexgen.X;

import android.os.Parcel;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class EQ {
    public final int A00;
    public final long A01;

    public EQ(int i, long j) {
        this.A00 = i;
        this.A01 = j;
    }

    public /* synthetic */ EQ(int i, long j, EP ep) {
        this(i, j);
    }

    public static EQ A00(Parcel parcel) {
        return new EQ(parcel.readInt(), parcel.readLong());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A01);
    }
}
