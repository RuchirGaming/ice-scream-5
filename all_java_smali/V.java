package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class V implements Parcelable.Creator<W> {
    V() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public W createFromParcel(Parcel parcel) {
        Bundle bundle = parcel.readBundle(Y.class.getClassLoader());
        W wA = new W().c(bundle.getInt("CounterReport.Type", C1789ra.a.EVENT_TYPE_UNDEFINED.b())).b(bundle.getInt("CounterReport.CustomType")).e(C1662md.d(bundle.getString("CounterReport.Value"), "")).d(bundle.getString("CounterReport.UserInfo")).b(bundle.getString("CounterReport.Environment")).a(bundle.getString("CounterReport.Event")).a((Pair<String, String>) W.d(bundle)).a(bundle.getInt("CounterReport.TRUNCATED")).c(bundle.getString("CounterReport.ProfileID")).a(bundle.getLong("CounterReport.CreationElapsedRealtime")).b(bundle.getLong("CounterReport.CreationTimestamp")).a(EnumC1919wa.a(Integer.valueOf(bundle.getInt("CounterReport.UniquenessStatus"))));
        Pa pa = (Pa) bundle.getParcelable("CounterReport.IdentifiersData");
        if (pa != null) {
            wA.a(pa);
        }
        return wA;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public W[] newArray(int i) {
        return new W[i];
    }
}
