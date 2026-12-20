package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ww implements Parcelable.Creator<Xw> {
    Ww() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public Xw createFromParcel(Parcel parcel) {
        return new Xw(parcel);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public Xw[] newArray(int i) {
        return new Xw[i];
    }
}
