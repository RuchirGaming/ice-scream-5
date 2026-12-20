package com.yandex.mobile.ads.video.models.vmap;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class TimeOffset implements Parcelable {
    public static final Parcelable.Creator<TimeOffset> CREATOR = new Parcelable.Creator<TimeOffset>() { // from class: com.yandex.mobile.ads.video.models.vmap.TimeOffset.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ TimeOffset[] newArray(int i) {
            return new TimeOffset[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TimeOffset createFromParcel(Parcel parcel) {
            return new TimeOffset(parcel);
        }
    };
    private final String a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    TimeOffset(String str) {
        this.a = str;
    }

    public final String getRawValue() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }

    protected TimeOffset(Parcel parcel) {
        this.a = parcel.readString();
    }
}
