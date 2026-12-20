package com.yandex.mobile.ads.video.models.vmap;

import android.os.Parcel;
import android.os.Parcelable;
import com.yandex.mobile.ads.video.models.common.Extension;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Vmap implements Parcelable {
    public static final Parcelable.Creator<Vmap> CREATOR = new Parcelable.Creator<Vmap>() { // from class: com.yandex.mobile.ads.video.models.vmap.Vmap.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Vmap[] newArray(int i) {
            return new Vmap[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Vmap createFromParcel(Parcel parcel) {
            return new Vmap(parcel);
        }
    };
    private final String a;
    private final List<AdBreak> b;
    private final List<Extension> c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    Vmap(String str, List<AdBreak> list, List<Extension> list2) {
        this.a = str;
        this.b = list;
        this.c = list2;
    }

    public final String getVersion() {
        return this.a;
    }

    public final List<AdBreak> getAdBreaks() {
        return this.b;
    }

    public final List<Extension> getExtensions() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeTypedList(this.b);
        parcel.writeTypedList(this.c);
    }

    protected Vmap(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.createTypedArrayList(AdBreak.CREATOR);
        this.c = parcel.createTypedArrayList(Extension.CREATOR);
    }
}
