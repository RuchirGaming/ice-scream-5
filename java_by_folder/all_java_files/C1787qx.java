package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1787qx implements Parcelable.Creator<C1812rx> {
    C1787qx() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public C1812rx createFromParcel(Parcel parcel) {
        return new C1812rx(parcel);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public C1812rx[] newArray(int i) {
        return new C1812rx[i];
    }
}
