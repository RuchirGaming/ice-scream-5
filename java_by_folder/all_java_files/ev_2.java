package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ev implements Parcelable {
    public static final Parcelable.Creator<ev> CREATOR = new Parcelable.Creator<ev>() { // from class: com.yandex.mobile.ads.impl.ev.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ ev[] newArray(int i) {
            return new ev[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ev createFromParcel(Parcel parcel) {
            return new ev(parcel);
        }
    };
    private final String a;
    private final long b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ev(String str, long j) {
        this.a = str;
        this.b = j;
    }

    public ev(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeLong(this.b);
    }

    public final String a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ev evVar = (ev) obj;
        if (this.b != evVar.b) {
            return false;
        }
        return this.a.equals(evVar.a);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        long j = this.b;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }
}
