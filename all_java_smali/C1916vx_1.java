package com.yandex.metrica.impl.ob;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1916vx implements Parcelable {
    public static final Parcelable.Creator<C1916vx> CREATOR = new C1890ux();
    public final a a;
    public final String b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vx$a */
    public enum a {
        EQUALS(0),
        CONTAINS(1),
        MATCHES(2),
        DOES_NOT_MATCH(3);

        public final int f;

        a(int i) {
            this.f = i;
        }

        public static a a(int i) {
            for (a aVar : values()) {
                if (aVar.f == i) {
                    return aVar;
                }
            }
            return EQUALS;
        }
    }

    public C1916vx(a aVar, String str) {
        this.a = aVar;
        this.b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1916vx.class != obj.getClass()) {
            return false;
        }
        C1916vx c1916vx = (C1916vx) obj;
        if (this.a != c1916vx.a) {
            return false;
        }
        return this.b.equals(c1916vx.b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "UiParsingFilter{type=" + this.a + ", value='" + this.b + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.f);
        parcel.writeString(this.b);
    }

    protected C1916vx(Parcel parcel) {
        this.a = a.a(parcel.readInt());
        this.b = (String) C1549hy.a(parcel.readString(), "");
    }
}
