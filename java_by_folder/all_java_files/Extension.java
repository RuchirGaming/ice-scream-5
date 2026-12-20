package com.yandex.mobile.ads.video.models.common;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Extension implements Parcelable {
    public static final Parcelable.Creator<Extension> CREATOR = new Parcelable.Creator<Extension>() { // from class: com.yandex.mobile.ads.video.models.common.Extension.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Extension[] newArray(int i) {
            return new Extension[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Extension createFromParcel(Parcel parcel) {
            return new Extension(parcel);
        }
    };
    private final String a;
    private final String b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    Extension(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final String getType() {
        return this.a;
    }

    public final String getValue() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }

    protected Extension(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
    }
}
