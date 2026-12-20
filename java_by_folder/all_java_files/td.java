package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class td extends sz {
    public static final Parcelable.Creator<td> CREATOR = new Parcelable.Creator<td>() { // from class: com.yandex.mobile.ads.impl.td.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ td[] newArray(int i) {
            return new td[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ td createFromParcel(Parcel parcel) {
            return new td(parcel, (byte) 0);
        }
    };
    public final List<b> a;

    /* synthetic */ td(Parcel parcel, byte b2) {
        this(parcel);
    }

    public static final class b {
        public final long a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final long e;
        public final List<a> f;
        public final boolean g;
        public final long h;
        public final int i;
        public final int j;
        public final int k;

        private b(long j, boolean z, boolean z2, boolean z3, List<a> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.a = j;
            this.b = z;
            this.c = z2;
            this.d = z3;
            this.f = Collections.unmodifiableList(list);
            this.e = j2;
            this.g = z4;
            this.h = j3;
            this.i = i;
            this.j = i2;
            this.k = i3;
        }

        private b(Parcel parcel) {
            this.a = parcel.readLong();
            this.b = parcel.readByte() == 1;
            this.c = parcel.readByte() == 1;
            this.d = parcel.readByte() == 1;
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(a.a(parcel));
            }
            this.f = Collections.unmodifiableList(arrayList);
            this.e = parcel.readLong();
            this.g = parcel.readByte() == 1;
            this.h = parcel.readLong();
            this.i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
        }

        static /* synthetic */ b a(Parcel parcel) {
            return new b(parcel);
        }

        static /* synthetic */ b a(yk ykVar) {
            ArrayList arrayList;
            long j;
            boolean z;
            boolean z2;
            int i;
            int i2;
            int iG;
            long j2;
            long jM;
            long jM2 = ykVar.m();
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = (ykVar.g() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z5) {
                arrayList = arrayList2;
                j = C.TIME_UNSET;
                z = false;
                z2 = false;
                i = 0;
                i2 = 0;
                iG = 0;
                j2 = C.TIME_UNSET;
            } else {
                int iG2 = ykVar.g();
                boolean z6 = (iG2 & 128) != 0;
                z2 = (iG2 & 64) != 0;
                boolean z7 = (iG2 & 32) != 0;
                long jM3 = z2 ? ykVar.m() : C.TIME_UNSET;
                if (!z2) {
                    int iG3 = ykVar.g();
                    ArrayList arrayList3 = new ArrayList(iG3);
                    for (int i3 = 0; i3 < iG3; i3++) {
                        arrayList3.add(new a(ykVar.g(), ykVar.m(), z3 ? (byte) 1 : (byte) 0));
                    }
                    arrayList2 = arrayList3;
                }
                if (z7) {
                    long jG = ykVar.g();
                    boolean z8 = (128 & jG) != 0;
                    jM = ((((jG & 1) << 32) | ykVar.m()) * 1000) / 90;
                    z4 = z8;
                } else {
                    jM = C.TIME_UNSET;
                }
                int iH = ykVar.h();
                int iG4 = ykVar.g();
                j2 = jM;
                iG = ykVar.g();
                arrayList = arrayList2;
                long j3 = jM3;
                i = iH;
                i2 = iG4;
                j = j3;
                boolean z9 = z6;
                z = z4;
                z3 = z9;
            }
            return new b(jM2, z5, z3, z2, arrayList, j, z, j2, i, i2, iG);
        }
    }

    public static final class a {
        public final int a;
        public final long b;

        /* synthetic */ a(int i, long j, byte b) {
            this(i, j);
        }

        private a(int i, long j) {
            this.a = i;
            this.b = j;
        }

        static /* synthetic */ a a(Parcel parcel) {
            return new a(parcel.readInt(), parcel.readLong());
        }
    }

    private td(List<b> list) {
        this.a = Collections.unmodifiableList(list);
    }

    private td(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(b.a(parcel));
        }
        this.a = Collections.unmodifiableList(arrayList);
    }

    static td a(yk ykVar) {
        int iG = ykVar.g();
        ArrayList arrayList = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            arrayList.add(b.a(ykVar));
        }
        return new td(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int size = this.a.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.a.get(i2);
            parcel.writeLong(bVar.a);
            parcel.writeByte(bVar.b ? (byte) 1 : (byte) 0);
            parcel.writeByte(bVar.c ? (byte) 1 : (byte) 0);
            parcel.writeByte(bVar.d ? (byte) 1 : (byte) 0);
            int size2 = bVar.f.size();
            parcel.writeInt(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                a aVar = bVar.f.get(i3);
                parcel.writeInt(aVar.a);
                parcel.writeLong(aVar.b);
            }
            parcel.writeLong(bVar.e);
            parcel.writeByte(bVar.g ? (byte) 1 : (byte) 0);
            parcel.writeLong(bVar.h);
            parcel.writeInt(bVar.i);
            parcel.writeInt(bVar.j);
            parcel.writeInt(bVar.k);
        }
    }
}
