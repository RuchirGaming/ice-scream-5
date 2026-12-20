package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class st extends ss {
    public static final Parcelable.Creator<st> CREATOR = new Parcelable.Creator<st>() { // from class: com.yandex.mobile.ads.impl.st.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ st[] newArray(int i) {
            return new st[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ st createFromParcel(Parcel parcel) {
            return new st(parcel);
        }
    };
    public final String a;
    public final String b;
    public final String c;

    public st(String str, String str2, String str3) {
        super(InternalFrame.ID);
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    st(Parcel parcel) {
        super(InternalFrame.ID);
        this.a = (String) yw.a(parcel.readString());
        this.b = (String) yw.a(parcel.readString());
        this.c = (String) yw.a(parcel.readString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            st stVar = (st) obj;
            if (yw.a((Object) this.b, (Object) stVar.b) && yw.a((Object) this.a, (Object) stVar.a) && yw.a((Object) this.c, (Object) stVar.c)) {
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
        return this.f + ": domain=" + this.a + ", description=" + this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f);
        parcel.writeString(this.a);
        parcel.writeString(this.c);
    }
}
