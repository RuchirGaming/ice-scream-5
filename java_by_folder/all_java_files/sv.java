package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sv extends ss {
    public static final Parcelable.Creator<sv> CREATOR = new Parcelable.Creator<sv>() { // from class: com.yandex.mobile.ads.impl.sv.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ sv[] newArray(int i) {
            return new sv[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ sv createFromParcel(Parcel parcel) {
            return new sv(parcel);
        }
    };
    public final String a;
    public final byte[] b;

    public sv(String str, byte[] bArr) {
        super(PrivFrame.ID);
        this.a = str;
        this.b = bArr;
    }

    sv(Parcel parcel) {
        super(PrivFrame.ID);
        this.a = (String) yw.a(parcel.readString());
        this.b = (byte[]) yw.a(parcel.createByteArray());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            sv svVar = (sv) obj;
            if (yw.a((Object) this.a, (Object) svVar.a) && Arrays.equals(this.b, svVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        return (((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.b);
    }

    @Override // com.yandex.mobile.ads.impl.ss
    public final String toString() {
        return this.f + ": owner=" + this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeByteArray(this.b);
    }
}
