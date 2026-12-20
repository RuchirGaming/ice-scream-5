package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class avf implements Parcelable {
    public static final Parcelable.Creator<avf> CREATOR = new Parcelable.Creator<avf>() { // from class: com.yandex.mobile.ads.impl.avf.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ avf[] newArray(int i) {
            return new avf[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ avf createFromParcel(Parcel parcel) {
            return new avf(parcel);
        }
    };
    private final String a;
    private final String b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* synthetic */ avf(a aVar, byte b) {
        this(aVar);
    }

    private avf(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public static class a {
        private String a;
        private String b;

        public final a a(String str) {
            this.a = str;
            return this;
        }

        public final a b(String str) {
            this.b = str;
            return this;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }

    protected avf(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
    }
}
