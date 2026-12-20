package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Oa implements Parcelable.Creator<Pa> {
    Oa() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public Pa createFromParcel(Parcel parcel) {
        return new Pa(parcel);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public Pa[] newArray(int i) {
        return new Pa[i];
    }
}
