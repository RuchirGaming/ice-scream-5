package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class le implements Parcelable {
    public static final Parcelable.Creator<le> CREATOR = new Parcelable.Creator<le>() { // from class: com.yandex.mobile.ads.impl.le.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ le[] newArray(int i) {
            return new le[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ le createFromParcel(Parcel parcel) {
            return new le(parcel);
        }
    };
    public final String A;
    public final int B;
    public final Class<? extends no> C;
    private int D;
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final rx g;
    public final String h;
    public final String i;
    public final int j;
    public final List<byte[]> k;
    public final nk l;
    public final long m;
    public final int n;
    public final int o;
    public final float p;
    public final int q;
    public final float r;
    public final int s;
    public final byte[] t;
    public final yz u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static le a(String str, String str2, String str3, int i, int i2, List<byte[]> list, float f) {
        return a(str, str2, str3, -1, i, i2, list, -1, f, null, -1, null, null);
    }

    public static le a(String str, String str2, String str3, int i, int i2, int i3, List<byte[]> list, int i4, float f, byte[] bArr, int i5, yz yzVar, nk nkVar) {
        return new le(str, null, 0, 0, -1, str3, null, null, str2, i, list, nkVar, Long.MAX_VALUE, i2, i3, -1.0f, i4, f, bArr, i5, yzVar, -1, -1, -1, -1, -1, null, -1, null);
    }

    public static le a(String str, String str2, int i, int i2, int i3, int i4, List<byte[]> list, nk nkVar, String str3) {
        return a(str, str2, i, i2, i3, i4, -1, list, nkVar, 0, str3);
    }

    public static le a(String str, String str2, int i, int i2, int i3, int i4, int i5, List<byte[]> list, nk nkVar, int i6, String str3) {
        return a(str, str2, i, i2, i3, i4, i5, -1, -1, list, nkVar, i6, str3, null);
    }

    public static le a(String str, String str2, int i, int i2, int i3, int i4, int i5, int i6, int i7, List<byte[]> list, nk nkVar, int i8, String str3, rx rxVar) {
        return new le(str, null, i8, 0, i, null, rxVar, null, str2, i2, list, nkVar, Long.MAX_VALUE, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i3, i4, i5, i6, i7, str3, -1, null);
    }

    public static le a(String str) {
        return a(null, str, 0, null, null);
    }

    public static le a(String str, String str2, int i, String str3, nk nkVar) {
        return a(str, str2, i, str3, -1, nkVar, Long.MAX_VALUE, Collections.emptyList());
    }

    public static le a(String str, String str2, int i, String str3, int i2, nk nkVar, long j, List<byte[]> list) {
        return new le(str, null, i, 0, -1, null, null, null, str2, -1, list, nkVar, j, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, str3, i2, null);
    }

    public static le a(String str, String str2, int i, List<byte[]> list, String str3, nk nkVar) {
        return new le(str, null, i, 0, -1, null, null, null, str2, -1, list, nkVar, Long.MAX_VALUE, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, str3, -1, null);
    }

    public static le a(String str, String str2, long j) {
        return new le(str, null, 0, 0, -1, null, null, null, str2, -1, null, null, j, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, null, -1, null);
    }

    public static le a(String str, String str2) {
        return new le(str, null, 0, 0, -1, null, null, null, str2, -1, null, null, Long.MAX_VALUE, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, null, -1, null);
    }

    private le(String str, String str2, int i, int i2, int i3, String str3, rx rxVar, String str4, String str5, int i4, List<byte[]> list, nk nkVar, long j, int i5, int i6, float f, int i7, float f2, byte[] bArr, int i8, yz yzVar, int i9, int i10, int i11, int i12, int i13, String str6, int i14, Class<? extends no> cls) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str3;
        this.g = rxVar;
        this.h = str4;
        this.i = str5;
        this.j = i4;
        this.k = list == null ? Collections.emptyList() : list;
        this.l = nkVar;
        this.m = j;
        this.n = i5;
        this.o = i6;
        this.p = f;
        int i15 = i7;
        this.q = i15 == -1 ? 0 : i15;
        this.r = f2 == -1.0f ? 1.0f : f2;
        this.t = bArr;
        this.s = i8;
        this.u = yzVar;
        this.v = i9;
        this.w = i10;
        this.x = i11;
        int i16 = i12;
        this.y = i16 == -1 ? 0 : i16;
        this.z = i13 != -1 ? i13 : 0;
        this.A = yw.b(str6);
        this.B = i14;
        this.C = cls;
    }

    le(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = (rx) parcel.readParcelable(rx.class.getClassLoader());
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readInt();
        int i = parcel.readInt();
        this.k = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.k.add(parcel.createByteArray());
        }
        this.l = (nk) parcel.readParcelable(nk.class.getClassLoader());
        this.m = parcel.readLong();
        this.n = parcel.readInt();
        this.o = parcel.readInt();
        this.p = parcel.readFloat();
        this.q = parcel.readInt();
        this.r = parcel.readFloat();
        this.t = yw.a(parcel) ? parcel.createByteArray() : null;
        this.s = parcel.readInt();
        this.u = (yz) parcel.readParcelable(yz.class.getClassLoader());
        this.v = parcel.readInt();
        this.w = parcel.readInt();
        this.x = parcel.readInt();
        this.y = parcel.readInt();
        this.z = parcel.readInt();
        this.A = parcel.readString();
        this.B = parcel.readInt();
        this.C = null;
    }

    public final le a(int i) {
        return new le(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, i, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.t, this.s, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C);
    }

    public final le a(long j) {
        return new le(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, j, this.n, this.o, this.p, this.q, this.r, this.t, this.s, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C);
    }

    public final le a(int i, int i2) {
        return new le(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.t, this.s, this.u, this.v, this.w, this.x, i, i2, this.A, this.B, this.C);
    }

    public final le a(float f) {
        return new le(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, f, this.q, this.r, this.t, this.s, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C);
    }

    public final le a(nk nkVar) {
        return a(nkVar, this.g);
    }

    public final le a(rx rxVar) {
        return a(this.l, rxVar);
    }

    private le a(nk nkVar, rx rxVar) {
        if (nkVar == this.l && rxVar == this.g) {
            return this;
        }
        return new le(this.a, this.b, this.c, this.d, this.e, this.f, rxVar, this.h, this.i, this.j, this.k, nkVar, this.m, this.n, this.o, this.p, this.q, this.r, this.t, this.s, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C);
    }

    public final le b(int i) {
        return new le(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.t, this.s, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C);
    }

    public final le a(Class<? extends no> cls) {
        return new le(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.t, this.s, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, cls);
    }

    public final int a() {
        int i;
        int i2 = this.n;
        if (i2 == -1 || (i = this.o) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final String toString() {
        return "Format(" + this.a + ", " + this.b + ", " + this.h + ", " + this.i + ", " + this.f + ", " + this.e + ", " + this.A + ", [" + this.n + ", " + this.o + ", " + this.p + "], [" + this.v + ", " + this.w + "])";
    }

    public final int hashCode() {
        if (this.D == 0) {
            String str = this.a;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
            String str2 = this.b;
            int iHashCode2 = (((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31;
            String str3 = this.f;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            rx rxVar = this.g;
            int iHashCode4 = (iHashCode3 + (rxVar == null ? 0 : rxVar.hashCode())) * 31;
            String str4 = this.h;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.i;
            int iHashCode6 = (((((((((((((((((((((((((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.j) * 31) + ((int) this.m)) * 31) + this.n) * 31) + this.o) * 31) + Float.floatToIntBits(this.p)) * 31) + this.q) * 31) + Float.floatToIntBits(this.r)) * 31) + this.s) * 31) + this.v) * 31) + this.w) * 31) + this.x) * 31) + this.y) * 31) + this.z) * 31;
            String str6 = this.A;
            int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.B) * 31;
            Class<? extends no> cls = this.C;
            this.D = iHashCode7 + (cls != null ? cls.hashCode() : 0);
        }
        return this.D;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            le leVar = (le) obj;
            int i2 = this.D;
            if ((i2 == 0 || (i = leVar.D) == 0 || i2 == i) && this.c == leVar.c && this.d == leVar.d && this.e == leVar.e && this.j == leVar.j && this.m == leVar.m && this.n == leVar.n && this.o == leVar.o && this.q == leVar.q && this.s == leVar.s && this.v == leVar.v && this.w == leVar.w && this.x == leVar.x && this.y == leVar.y && this.z == leVar.z && this.B == leVar.B && Float.compare(this.p, leVar.p) == 0 && Float.compare(this.r, leVar.r) == 0 && yw.a(this.C, leVar.C) && yw.a((Object) this.a, (Object) leVar.a) && yw.a((Object) this.b, (Object) leVar.b) && yw.a((Object) this.f, (Object) leVar.f) && yw.a((Object) this.h, (Object) leVar.h) && yw.a((Object) this.i, (Object) leVar.i) && yw.a((Object) this.A, (Object) leVar.A) && Arrays.equals(this.t, leVar.t) && yw.a(this.g, leVar.g) && yw.a(this.u, leVar.u) && yw.a(this.l, leVar.l) && a(leVar)) {
                return true;
            }
        }
        return false;
    }

    public final boolean a(le leVar) {
        if (this.k.size() != leVar.k.size()) {
            return false;
        }
        for (int i = 0; i < this.k.size(); i++) {
            if (!Arrays.equals(this.k.get(i), leVar.k.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeParcelable(this.g, 0);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeInt(this.j);
        int size = this.k.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeByteArray(this.k.get(i2));
        }
        parcel.writeParcelable(this.l, 0);
        parcel.writeLong(this.m);
        parcel.writeInt(this.n);
        parcel.writeInt(this.o);
        parcel.writeFloat(this.p);
        parcel.writeInt(this.q);
        parcel.writeFloat(this.r);
        yw.a(parcel, this.t != null);
        byte[] bArr = this.t;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.s);
        parcel.writeParcelable(this.u, i);
        parcel.writeInt(this.v);
        parcel.writeInt(this.w);
        parcel.writeInt(this.x);
        parcel.writeInt(this.y);
        parcel.writeInt(this.z);
        parcel.writeString(this.A);
        parcel.writeInt(this.B);
    }
}
