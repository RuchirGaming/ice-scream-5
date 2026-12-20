package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzzk implements Parcelable.Creator<zzzl> {
    zzzk() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzzl createFromParcel(Parcel parcel) {
        return new zzzl(parcel, (zzzk) null);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzzl[] newArray(int i) {
        return new zzzl[i];
    }
}
