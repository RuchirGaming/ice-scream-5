package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sm extends ss {
    public static final Parcelable.Creator<sm> CREATOR = new Parcelable.Creator<sm>() { // from class: com.yandex.mobile.ads.impl.sm.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ sm[] newArray(int i) {
            return new sm[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ sm createFromParcel(Parcel parcel) {
            return new sm(parcel);
        }
    };
    public final byte[] a;

    public sm(String str, byte[] bArr) {
        super(str);
        this.a = bArr;
    }

    sm(Parcel parcel) {
        super((String) yw.a(parcel.readString()));
        this.a = (byte[]) yw.a(parcel.createByteArray());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            sm smVar = (sm) obj;
            if (this.f.equals(smVar.f) && Arrays.equals(this.a, smVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f);
        parcel.writeByteArray(this.a);
    }
}
