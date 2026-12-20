package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.util.MimeTypes;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sd implements rx.a {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    private int h;
    private static final le f = le.a(null, MimeTypes.APPLICATION_ID3, Long.MAX_VALUE);
    private static final le g = le.a(null, MimeTypes.APPLICATION_SCTE35, Long.MAX_VALUE);
    public static final Parcelable.Creator<sd> CREATOR = new Parcelable.Creator<sd>() { // from class: com.yandex.mobile.ads.impl.sd.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ sd[] newArray(int i) {
            return new sd[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ sd createFromParcel(Parcel parcel) {
            return new sd(parcel);
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public sd(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    sd(Parcel parcel) {
        this.a = (String) yw.a(parcel.readString());
        this.b = (String) yw.a(parcel.readString());
        this.c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = (byte[]) yw.a(parcel.createByteArray());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    @Override // com.yandex.mobile.ads.impl.rx.a
    public final le a() {
        byte b;
        String str = this.a;
        int iHashCode = str.hashCode();
        if (iHashCode != -1468477611) {
            if (iHashCode != -795945609) {
                if (iHashCode == 1303648457 && str.equals("https://developer.apple.com/streaming/emsg-id3")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (str.equals(EventMessage.ID3_SCHEME_ID_AOM)) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (str.equals(EventMessage.SCTE35_SCHEME_ID)) {
            b = 2;
        } else {
            b = -1;
        }
        if (b == 0 || b == 1) {
            return f;
        }
        if (b != 2) {
            return null;
        }
        return g;
    }

    @Override // com.yandex.mobile.ads.impl.rx.a
    public final byte[] b() {
        if (a() != null) {
            return this.e;
        }
        return null;
    }

    public final int hashCode() {
        if (this.h == 0) {
            String str = this.a;
            int iHashCode = ((str != null ? str.hashCode() : 0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j = this.c;
            int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.d;
            this.h = ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.e);
        }
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            sd sdVar = (sd) obj;
            if (this.c == sdVar.c && this.d == sdVar.d && yw.a((Object) this.a, (Object) sdVar.a) && yw.a((Object) this.b, (Object) sdVar.b) && Arrays.equals(this.e, sdVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
        parcel.writeByteArray(this.e);
    }
}
