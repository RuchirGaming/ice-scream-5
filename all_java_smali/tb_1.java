package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class tb extends sz {
    public static final Parcelable.Creator<tb> CREATOR = new Parcelable.Creator<tb>() { // from class: com.yandex.mobile.ads.impl.tb.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ tb[] newArray(int i) {
            return new tb[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ tb createFromParcel(Parcel parcel) {
            return new tb(parcel, (byte) 0);
        }
    };
    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final List<a> h;
    public final boolean i;
    public final long j;
    public final int k;
    public final int l;
    public final int m;

    /* synthetic */ tb(Parcel parcel, byte b) {
        this(parcel);
    }

    private tb(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<a> list, boolean z5, long j4, int i, int i2, int i3) {
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = j2;
        this.g = j3;
        this.h = Collections.unmodifiableList(list);
        this.i = z5;
        this.j = j4;
        this.k = i;
        this.l = i2;
        this.m = i3;
    }

    private tb(Parcel parcel) {
        this.a = parcel.readLong();
        this.b = parcel.readByte() == 1;
        this.c = parcel.readByte() == 1;
        this.d = parcel.readByte() == 1;
        this.e = parcel.readByte() == 1;
        this.f = parcel.readLong();
        this.g = parcel.readLong();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(a.a(parcel));
        }
        this.h = Collections.unmodifiableList(arrayList);
        this.i = parcel.readByte() == 1;
        this.j = parcel.readLong();
        this.k = parcel.readInt();
        this.l = parcel.readInt();
        this.m = parcel.readInt();
    }

    static tb a(yk ykVar, long j, yu yuVar) {
        List list;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        long j3;
        int iH;
        int iG;
        int iG2;
        boolean z4;
        boolean z5;
        long jM;
        long jM2 = ykVar.m();
        boolean z6 = (ykVar.g() & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z6) {
            list = listEmptyList;
            z = false;
            z2 = false;
            j2 = C.TIME_UNSET;
            z3 = false;
            j3 = C.TIME_UNSET;
            iH = 0;
            iG = 0;
            iG2 = 0;
            z4 = false;
        } else {
            int iG3 = ykVar.g();
            boolean z7 = (iG3 & 128) != 0;
            boolean z8 = (iG3 & 64) != 0;
            boolean z9 = (iG3 & 32) != 0;
            boolean z10 = (iG3 & 16) != 0;
            long jA = (!z8 || z10) ? C.TIME_UNSET : te.a(ykVar, j);
            if (!z8) {
                int iG4 = ykVar.g();
                ArrayList arrayList = new ArrayList(iG4);
                for (int i = 0; i < iG4; i++) {
                    int iG5 = ykVar.g();
                    long jA2 = !z10 ? te.a(ykVar, j) : C.TIME_UNSET;
                    arrayList.add(new a(iG5, jA2, yuVar.b(jA2), (byte) 0));
                }
                listEmptyList = arrayList;
            }
            if (z9) {
                long jG = ykVar.g();
                boolean z11 = (128 & jG) != 0;
                jM = ((((jG & 1) << 32) | ykVar.m()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
                jM = C.TIME_UNSET;
            }
            iH = ykVar.h();
            z4 = z8;
            iG = ykVar.g();
            iG2 = ykVar.g();
            list = listEmptyList;
            long j4 = jA;
            z3 = z5;
            j3 = jM;
            z2 = z10;
            z = z7;
            j2 = j4;
        }
        return new tb(jM2, z6, z, z4, z2, j2, yuVar.b(j2), list, z3, j3, iH, iG, iG2);
    }

    public static final class a {
        public final int a;
        public final long b;
        public final long c;

        /* synthetic */ a(int i, long j, long j2, byte b) {
            this(i, j, j2);
        }

        private a(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }

        public static a a(Parcel parcel) {
            return new a(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f);
        parcel.writeLong(this.g);
        int size = this.h.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = this.h.get(i2);
            parcel.writeInt(aVar.a);
            parcel.writeLong(aVar.b);
            parcel.writeLong(aVar.c);
        }
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
    }
}
