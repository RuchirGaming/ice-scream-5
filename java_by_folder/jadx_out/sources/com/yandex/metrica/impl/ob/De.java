package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class De implements Parcelable.Creator<Ee> {
    De() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public Ee createFromParcel(Parcel parcel) {
        Bundle bundle = parcel.readBundle(Y.class.getClassLoader());
        return new Ee((ContentValues) bundle.getParcelable("CFG_KEY_PROCESS_ENVIRONMENT"), (ResultReceiver) bundle.getParcelable("CFG_KEY_PROCESS_ENVIRONMENT_RECEIVER"));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public Ee[] newArray(int i) {
        return new Ee[i];
    }
}
