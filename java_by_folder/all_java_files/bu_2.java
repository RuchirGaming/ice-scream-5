package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bu implements Parcelable {
    public static final Parcelable.Creator<bu> CREATOR = new Parcelable.Creator<bu>() { // from class: com.yandex.mobile.ads.impl.bu.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ bu[] newArray(int i) {
            return new bu[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ bu createFromParcel(Parcel parcel) {
            return new bu(parcel);
        }
    };
    private final List<bv> a;
    private final Map<String, String> b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public bu(List<bv> list, Map<String, String> map) {
        this.a = list;
        this.b = map;
    }

    public final List<bv> a() {
        return this.a;
    }

    public final Map<String, String> b() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.a);
        parcel.writeInt(this.b.size());
        for (Map.Entry<String, String> entry : this.b.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }

    protected bu(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        parcel.readList(arrayList, bv.class.getClassLoader());
        int i = parcel.readInt();
        this.b = new HashMap(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.b.put(parcel.readString(), parcel.readString());
        }
    }
}
