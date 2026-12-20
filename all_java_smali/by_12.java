package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class by implements Parcelable {
    public static final Parcelable.Creator<by> CREATOR = new Parcelable.Creator<by>() { // from class: com.yandex.mobile.ads.impl.by.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ by[] newArray(int i) {
            return new by[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ by createFromParcel(Parcel parcel) {
            return new by(parcel);
        }
    };
    private final boolean a;
    private final bx b;
    private final bz c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* synthetic */ by(a aVar, byte b) {
        this(aVar);
    }

    private by(a aVar) {
        this.b = aVar.b;
        this.c = aVar.c;
        this.a = aVar.a;
    }

    public final bx a() {
        return this.b;
    }

    public final bz b() {
        return this.c;
    }

    public final boolean c() {
        return this.a;
    }

    public static class a {
        private boolean a;
        private bx b;
        private bz c;

        public final by a() {
            return new by(this, (byte) 0);
        }

        public final a a(boolean z) {
            this.a = z;
            return this;
        }

        public final a a(bx bxVar) {
            this.b = bxVar;
            return this;
        }

        public final a a(bz bzVar) {
            this.c = bzVar;
            return this;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.b, i);
        parcel.writeParcelable(this.c, i);
    }

    protected by(Parcel parcel) {
        this.a = parcel.readByte() != 0;
        this.b = (bx) parcel.readParcelable(bx.class.getClassLoader());
        this.c = (bz) parcel.readParcelable(bz.class.getClassLoader());
    }
}
