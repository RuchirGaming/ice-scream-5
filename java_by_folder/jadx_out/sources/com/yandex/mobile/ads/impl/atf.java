package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class atf implements Parcelable {
    public static final Parcelable.Creator<atf> CREATOR = new Parcelable.Creator<atf>() { // from class: com.yandex.mobile.ads.impl.atf.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ atf[] newArray(int i) {
            return new atf[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ atf createFromParcel(Parcel parcel) {
            return new atf(parcel);
        }
    };
    private final String a;
    private final List<VideoAd> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public atf(String str, List<VideoAd> list) {
        this.a = str;
        this.b = list;
    }

    public final String a() {
        return this.a;
    }

    public final List<VideoAd> b() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeTypedList(this.b);
    }

    protected atf(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.createTypedArrayList(VideoAd.CREATOR);
    }
}
