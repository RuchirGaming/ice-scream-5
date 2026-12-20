package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Yw implements Parcelable.Creator<Zw> {
    Yw() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public Zw createFromParcel(Parcel parcel) {
        return new Zw(parcel);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public Zw[] newArray(int i) {
        return new Zw[i];
    }
}
