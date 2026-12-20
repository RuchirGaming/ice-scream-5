package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class te extends sz {
    public static final Parcelable.Creator<te> CREATOR = new Parcelable.Creator<te>() { // from class: com.yandex.mobile.ads.impl.te.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ te[] newArray(int i) {
            return new te[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ te createFromParcel(Parcel parcel) {
            return new te(parcel.readLong(), parcel.readLong(), (byte) 0);
        }
    };
    public final long a;
    public final long b;

    /* synthetic */ te(long j, long j2, byte b) {
        this(j, j2);
    }

    private te(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    static te a(yk ykVar, long j, yu yuVar) {
        long jA = a(ykVar, j);
        return new te(jA, yuVar.b(jA));
    }

    static long a(yk ykVar, long j) {
        long jG = ykVar.g();
        return (128 & jG) != 0 ? 8589934591L & ((((jG & 1) << 32) | ykVar.m()) + j) : C.TIME_UNSET;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
    }
}
