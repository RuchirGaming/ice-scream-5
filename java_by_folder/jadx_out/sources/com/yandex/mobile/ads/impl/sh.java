package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sh implements rx.a {
    public static final Parcelable.Creator<sh> CREATOR = new Parcelable.Creator<sh>() { // from class: com.yandex.mobile.ads.impl.sh.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ sh[] newArray(int i) {
            return new sh[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ sh createFromParcel(Parcel parcel) {
            return new sh(parcel);
        }
    };
    public final String a;
    public final String b;

    @Override // com.yandex.mobile.ads.impl.rx.a
    public /* synthetic */ le a() {
        return rx.a.CC.$default$a(this);
    }

    @Override // com.yandex.mobile.ads.impl.rx.a
    public /* synthetic */ byte[] b() {
        return rx.a.CC.$default$b(this);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public sh(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    sh(Parcel parcel) {
        this.a = (String) yw.a(parcel.readString());
        this.b = (String) yw.a(parcel.readString());
    }

    public final String toString() {
        return "VC: " + this.a + Constants.RequestParameters.EQUAL + this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            sh shVar = (sh) obj;
            if (this.a.equals(shVar.a) && this.b.equals(shVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.b.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }
}
