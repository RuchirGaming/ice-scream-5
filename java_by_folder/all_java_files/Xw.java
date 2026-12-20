package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Xw implements Parcelable {
    public static final Parcelable.Creator<Xw> CREATOR = new Ww();
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final C1812rx e;
    public final Zw f;
    public final Zw g;
    public final Zw h;

    /* JADX WARN: Illegal instructions before constructor call */
    public Xw(C1411cu c1411cu) {
        Gt gt = c1411cu.q;
        this(gt.l, gt.n, gt.m, gt.o, c1411cu.M, c1411cu.N, c1411cu.P, c1411cu.O);
    }

    public boolean a() {
        return (this.e == null || this.f == null || this.g == null || this.h == null) ? false : true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Xw.class != obj.getClass()) {
            return false;
        }
        Xw xw = (Xw) obj;
        if (this.a != xw.a || this.b != xw.b || this.c != xw.c || this.d != xw.d) {
            return false;
        }
        C1812rx c1812rx = this.e;
        if (c1812rx == null ? xw.e != null : !c1812rx.equals(xw.e)) {
            return false;
        }
        Zw zw = this.f;
        if (zw == null ? xw.f != null : !zw.equals(xw.f)) {
            return false;
        }
        Zw zw2 = this.g;
        if (zw2 == null ? xw.g != null : !zw2.equals(xw.g)) {
            return false;
        }
        Zw zw3 = this.h;
        if (zw3 != null) {
            return zw3.equals(xw.h);
        }
        return xw.h == null;
    }

    public int hashCode() {
        int i = (((((((this.a ? 1 : 0) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31;
        C1812rx c1812rx = this.e;
        int iHashCode = (i + (c1812rx != null ? c1812rx.hashCode() : 0)) * 31;
        Zw zw = this.f;
        int iHashCode2 = (iHashCode + (zw != null ? zw.hashCode() : 0)) * 31;
        Zw zw2 = this.g;
        int iHashCode3 = (iHashCode2 + (zw2 != null ? zw2.hashCode() : 0)) * 31;
        Zw zw3 = this.h;
        return iHashCode3 + (zw3 != null ? zw3.hashCode() : 0);
    }

    public String toString() {
        return "UiAccessConfig{uiParsingEnabled=" + this.a + ", uiEventSendingEnabled=" + this.b + ", uiCollectingForBridgeEnabled=" + this.c + ", uiRawEventSendingEnabled=" + this.d + ", uiParsingConfig=" + this.e + ", uiEventSendingConfig=" + this.f + ", uiCollectingForBridgeConfig=" + this.g + ", uiRawEventSendingConfig=" + this.h + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.e, i);
        parcel.writeParcelable(this.f, i);
        parcel.writeParcelable(this.g, i);
        parcel.writeParcelable(this.h, i);
    }

    public Xw(boolean z, boolean z2, boolean z3, boolean z4, C1812rx c1812rx, Zw zw, Zw zw2, Zw zw3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = c1812rx;
        this.f = zw;
        this.g = zw2;
        this.h = zw3;
    }

    protected Xw(Parcel parcel) {
        this.a = parcel.readByte() != 0;
        this.b = parcel.readByte() != 0;
        this.c = parcel.readByte() != 0;
        this.d = parcel.readByte() != 0;
        this.e = (C1812rx) parcel.readParcelable(C1812rx.class.getClassLoader());
        this.f = (Zw) parcel.readParcelable(Zw.class.getClassLoader());
        this.g = (Zw) parcel.readParcelable(Zw.class.getClassLoader());
        this.h = (Zw) parcel.readParcelable(Zw.class.getClassLoader());
    }
}
