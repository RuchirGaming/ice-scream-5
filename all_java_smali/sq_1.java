package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sq extends ss {
    public static final Parcelable.Creator<sq> CREATOR = new Parcelable.Creator<sq>() { // from class: com.yandex.mobile.ads.impl.sq.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ sq[] newArray(int i) {
            return new sq[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ sq createFromParcel(Parcel parcel) {
            return new sq(parcel);
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final byte[] d;

    public sq(String str, String str2, String str3, byte[] bArr) {
        super(GeobFrame.ID);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = bArr;
    }

    sq(Parcel parcel) {
        super(GeobFrame.ID);
        this.a = (String) yw.a(parcel.readString());
        this.b = (String) yw.a(parcel.readString());
        this.c = (String) yw.a(parcel.readString());
        this.d = (byte[]) yw.a(parcel.createByteArray());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            sq sqVar = (sq) obj;
            if (yw.a((Object) this.a, (Object) sqVar.a) && yw.a((Object) this.b, (Object) sqVar.b) && yw.a((Object) this.c, (Object) sqVar.c) && Arrays.equals(this.d, sqVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.c;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.d);
    }

    @Override // com.yandex.mobile.ads.impl.ss
    public final String toString() {
        return this.f + ": mimeType=" + this.a + ", filename=" + this.b + ", description=" + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeByteArray(this.d);
    }
}
