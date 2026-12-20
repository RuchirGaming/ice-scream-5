package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class sj implements rx.a {
    public static final Parcelable.Creator<sj> CREATOR = new Parcelable.Creator<sj>() { // from class: com.yandex.mobile.ads.impl.sj.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ sj[] newArray(int i) {
            return new sj[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ sj createFromParcel(Parcel parcel) {
            return new sj(parcel);
        }
    };
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final int f;

    @Override // com.yandex.mobile.ads.impl.rx.a
    public /* synthetic */ le a() {
        return rx.a.CC.$default$a(this);
    }

    @Override // com.yandex.mobile.ads.impl.rx.a
    public /* synthetic */ byte[] b() {
        return rx.a.CC.$default$b(this);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static sj a(Map<String, List<String>> map) {
        boolean z;
        int i;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i2;
        int i3;
        List<String> list = map.get("icy-br");
        int i4 = -1;
        boolean z2 = true;
        if (list != null) {
            String str4 = list.get(0);
            try {
                i3 = Integer.parseInt(str4) * 1000;
                if (i3 > 0) {
                    i = i3;
                    z = true;
                } else {
                    try {
                        ye.c("IcyHeaders", "Invalid bitrate: ".concat(String.valueOf(str4)));
                        z = false;
                        i = -1;
                    } catch (NumberFormatException unused) {
                        ye.c("IcyHeaders", "Invalid bitrate header: ".concat(String.valueOf(str4)));
                        i = i3;
                        z = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i3 = -1;
            }
        } else {
            z = false;
            i = -1;
        }
        List<String> list2 = map.get("icy-genre");
        if (list2 != null) {
            str = list2.get(0);
            z = true;
        } else {
            str = null;
        }
        List<String> list3 = map.get("icy-name");
        if (list3 != null) {
            str2 = list3.get(0);
            z = true;
        } else {
            str2 = null;
        }
        List<String> list4 = map.get("icy-url");
        if (list4 != null) {
            str3 = list4.get(0);
            z = true;
        } else {
            str3 = null;
        }
        List<String> list5 = map.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get("icy-metaint");
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i5 = Integer.parseInt(str5);
                if (i5 > 0) {
                    i2 = i5;
                } else {
                    try {
                        ye.c("IcyHeaders", "Invalid metadata interval: ".concat(String.valueOf(str5)));
                        z2 = z;
                        i2 = -1;
                    } catch (NumberFormatException unused3) {
                        i4 = i5;
                        ye.c("IcyHeaders", "Invalid metadata interval: ".concat(String.valueOf(str5)));
                        z2 = z;
                        i2 = i4;
                    }
                }
            } catch (NumberFormatException unused4) {
            }
        } else {
            z2 = z;
            i2 = -1;
        }
        if (z2) {
            return new sj(i, str, str2, str3, zEquals, i2);
        }
        return null;
    }

    private sj(int i, String str, String str2, String str3, boolean z, int i2) {
        xu.a(i2 == -1 || i2 > 0);
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = i2;
    }

    sj(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = yw.a(parcel);
        this.f = parcel.readInt();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            sj sjVar = (sj) obj;
            if (this.a == sjVar.a && yw.a((Object) this.b, (Object) sjVar.b) && yw.a((Object) this.c, (Object) sjVar.c) && yw.a((Object) this.d, (Object) sjVar.d) && this.e == sjVar.e && this.f == sjVar.f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (this.a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31;
        String str = this.b;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.e ? 1 : 0)) * 31) + this.f;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.c + "\", genre=\"" + this.b + "\", bitrate=" + this.a + ", metadataInterval=" + this.f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        yw.a(parcel, this.e);
        parcel.writeInt(this.f);
    }
}
