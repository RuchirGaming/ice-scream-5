package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sl extends ss {
    public static final Parcelable.Creator<sl> CREATOR = new Parcelable.Creator<sl>() { // from class: com.yandex.mobile.ads.impl.sl.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ sl[] newArray(int i) {
            return new sl[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ sl createFromParcel(Parcel parcel) {
            return new sl(parcel);
        }
    };
    public final String a;
    public final String b;
    public final int c;
    public final byte[] d;

    public sl(String str, String str2, int i, byte[] bArr) {
        super(ApicFrame.ID);
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = bArr;
    }

    sl(Parcel parcel) {
        super(ApicFrame.ID);
        this.a = (String) yw.a(parcel.readString());
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = (byte[]) yw.a(parcel.createByteArray());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            sl slVar = (sl) obj;
            if (this.c == slVar.c && yw.a((Object) this.a, (Object) slVar.a) && yw.a((Object) this.b, (Object) slVar.b) && Arrays.equals(this.d, slVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (this.c + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.a;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.d);
    }

    @Override // com.yandex.mobile.ads.impl.ss
    public final String toString() {
        return this.f + ": mimeType=" + this.a + ", description=" + this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeByteArray(this.d);
    }
}
