package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Qa implements Parcelable.Creator<Ra> {
    Qa() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public Ra createFromParcel(Parcel parcel) {
        return new Ra(parcel.readString(), Na.a(parcel.readString()), parcel.readString());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public Ra[] newArray(int i) {
        return new Ra[i];
    }
}
