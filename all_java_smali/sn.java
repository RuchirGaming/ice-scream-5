package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sn extends ss {
    public static final Parcelable.Creator<sn> CREATOR = new Parcelable.Creator<sn>() { // from class: com.yandex.mobile.ads.impl.sn.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ sn[] newArray(int i) {
            return new sn[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ sn createFromParcel(Parcel parcel) {
            return new sn(parcel);
        }
    };
    public final String a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    private final ss[] g;

    @Override // com.yandex.mobile.ads.impl.ss, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public sn(String str, int i, int i2, long j, long j2, ss[] ssVarArr) {
        super(ChapterFrame.ID);
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = j2;
        this.g = ssVarArr;
    }

    sn(Parcel parcel) {
        super(ChapterFrame.ID);
        this.a = (String) yw.a(parcel.readString());
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readLong();
        this.e = parcel.readLong();
        int i = parcel.readInt();
        this.g = new ss[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.g[i2] = (ss) parcel.readParcelable(ss.class.getClassLoader());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            sn snVar = (sn) obj;
            if (this.b == snVar.b && this.c == snVar.c && this.d == snVar.d && this.e == snVar.e && yw.a((Object) this.a, (Object) snVar.a) && Arrays.equals(this.g, snVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (((((((this.b + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.c) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31;
        String str = this.a;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeLong(this.d);
        parcel.writeLong(this.e);
        parcel.writeInt(this.g.length);
        for (ss ssVar : this.g) {
            parcel.writeParcelable(ssVar, 0);
        }
    }
}
