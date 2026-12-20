package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sw extends ss {
    public static final Parcelable.Creator<sw> CREATOR = new Parcelable.Creator<sw>() { // from class: com.yandex.mobile.ads.impl.sw.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ sw[] newArray(int i) {
            return new sw[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ sw createFromParcel(Parcel parcel) {
            return new sw(parcel);
        }
    };
    public final String a;
    public final String b;

    public sw(String str, String str2, String str3) {
        super(str);
        this.a = str2;
        this.b = str3;
    }

    sw(Parcel parcel) {
        super((String) yw.a(parcel.readString()));
        this.a = parcel.readString();
        this.b = (String) yw.a(parcel.readString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            sw swVar = (sw) obj;
            if (this.f.equals(swVar.f) && yw.a((Object) this.a, (Object) swVar.a) && yw.a((Object) this.b, (Object) swVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.a;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.b;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.yandex.mobile.ads.impl.ss
    public final String toString() {
        return this.f + ": description=" + this.a + ": value=" + this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f);
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }
}
