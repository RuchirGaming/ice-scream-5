package com.yandex.metrica;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import com.yandex.metrica.impl.ob.Y;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class f implements Parcelable.Creator<CounterConfiguration> {
    f() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public CounterConfiguration createFromParcel(Parcel parcel) {
        return new CounterConfiguration((ContentValues) parcel.readBundle(Y.class.getClassLoader()).getParcelable("com.yandex.metrica.CounterConfiguration.data"));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public CounterConfiguration[] newArray(int i) {
        return new CounterConfiguration[i];
    }
}
