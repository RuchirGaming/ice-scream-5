package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sp extends ss {
    public static final Parcelable.Creator<sp> CREATOR = new Parcelable.Creator<sp>() { // from class: com.yandex.mobile.ads.impl.sp.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ sp[] newArray(int i) {
            return new sp[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ sp createFromParcel(Parcel parcel) {
            return new sp(parcel);
        }
    };
    public final String a;
    public final String b;
    public final String c;

    public sp(String str, String str2, String str3) {
        super(CommentFrame.ID);
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    sp(Parcel parcel) {
        super(CommentFrame.ID);
        this.a = (String) yw.a(parcel.readString());
        this.b = (String) yw.a(parcel.readString());
        this.c = (String) yw.a(parcel.readString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            sp spVar = (sp) obj;
            if (yw.a((Object) this.b, (Object) spVar.b) && yw.a((Object) this.a, (Object) spVar.a) && yw.a((Object) this.c, (Object) spVar.c)) {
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
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.yandex.mobile.ads.impl.ss
    public final String toString() {
        return this.f + ": language=" + this.a + ", description=" + this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f);
        parcel.writeString(this.a);
        parcel.writeString(this.c);
    }
}
