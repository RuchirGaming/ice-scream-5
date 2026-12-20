package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ux, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1890ux implements Parcelable.Creator<C1916vx> {
    C1890ux() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public C1916vx createFromParcel(Parcel parcel) {
        return new C1916vx(parcel);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public C1916vx[] newArray(int i) {
        return new C1916vx[i];
    }
}
