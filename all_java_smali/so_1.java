package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class so extends ss {
    public static final Parcelable.Creator<so> CREATOR = new Parcelable.Creator<so>() { // from class: com.yandex.mobile.ads.impl.so.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ so[] newArray(int i) {
            return new so[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ so createFromParcel(Parcel parcel) {
            return new so(parcel);
        }
    };
    public final String a;
    public final boolean b;
    public final boolean c;
    public final String[] d;
    private final ss[] e;

    public so(String str, boolean z, boolean z2, String[] strArr, ss[] ssVarArr) {
        super(ChapterTocFrame.ID);
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = strArr;
        this.e = ssVarArr;
    }

    so(Parcel parcel) {
        super(ChapterTocFrame.ID);
        this.a = (String) yw.a(parcel.readString());
        this.b = parcel.readByte() != 0;
        this.c = parcel.readByte() != 0;
        this.d = (String[]) yw.a(parcel.createStringArray());
        int i = parcel.readInt();
        this.e = new ss[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.e[i2] = (ss) parcel.readParcelable(ss.class.getClassLoader());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            so soVar = (so) obj;
            if (this.b == soVar.b && this.c == soVar.c && yw.a((Object) this.a, (Object) soVar.a) && Arrays.equals(this.d, soVar.d) && Arrays.equals(this.e, soVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = ((((this.b ? 1 : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + (this.c ? 1 : 0)) * 31;
        String str = this.a;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.d);
        parcel.writeInt(this.e.length);
        for (ss ssVar : this.e) {
            parcel.writeParcelable(ssVar, 0);
        }
    }
}
