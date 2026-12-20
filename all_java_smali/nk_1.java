package com.yandex.mobile.ads.impl;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class nk implements Parcelable, Comparator<a> {
    public static final Parcelable.Creator<nk> CREATOR = new Parcelable.Creator<nk>() { // from class: com.yandex.mobile.ads.impl.nk.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ nk[] newArray(int i) {
            return new nk[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ nk createFromParcel(Parcel parcel) {
            return new nk(parcel);
        }
    };
    public final String a;
    public final int b;
    private final a[] c;
    private int d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(a aVar, a aVar2) {
        a aVar3 = aVar;
        a aVar4 = aVar2;
        if (kv.a.equals(aVar3.e)) {
            return kv.a.equals(aVar4.e) ? 0 : 1;
        }
        return aVar3.e.compareTo(aVar4.e);
    }

    public nk(List<a> list) {
        this(null, false, (a[]) list.toArray(new a[0]));
    }

    public nk(a... aVarArr) {
        this(aVarArr, (byte) 0);
    }

    private nk(a[] aVarArr, byte b) {
        this(null, true, aVarArr);
    }

    private nk(String str, boolean z, a... aVarArr) {
        this.a = str;
        aVarArr = z ? (a[]) aVarArr.clone() : aVarArr;
        this.c = aVarArr;
        this.b = aVarArr.length;
        Arrays.sort(aVarArr, this);
    }

    nk(Parcel parcel) {
        this.a = parcel.readString();
        a[] aVarArr = (a[]) yw.a(parcel.createTypedArray(a.CREATOR));
        this.c = aVarArr;
        this.b = aVarArr.length;
    }

    public final a a(int i) {
        return this.c[i];
    }

    public final nk a(String str) {
        return yw.a((Object) this.a, (Object) str) ? this : new nk(str, false, this.c);
    }

    public final int hashCode() {
        if (this.d == 0) {
            String str = this.a;
            this.d = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.c);
        }
        return this.d;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            nk nkVar = (nk) obj;
            if (yw.a((Object) this.a, (Object) nkVar.a) && Arrays.equals(this.c, nkVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeTypedArray(this.c, 0);
    }

    public static final class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.yandex.mobile.ads.impl.nk.a.1
            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ a[] newArray(int i) {
                return new a[i];
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }
        };
        public final String a;
        public final String b;
        public final byte[] c;
        private int d;
        private final UUID e;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public a(UUID uuid, String str, byte[] bArr) {
            this(uuid, str, bArr, (byte) 0);
        }

        private a(UUID uuid, String str, byte[] bArr, byte b) {
            this.e = (UUID) xu.b(uuid);
            this.a = null;
            this.b = (String) xu.b(str);
            this.c = bArr;
        }

        a(Parcel parcel) {
            this.e = new UUID(parcel.readLong(), parcel.readLong());
            this.a = parcel.readString();
            this.b = (String) yw.a(parcel.readString());
            this.c = parcel.createByteArray();
        }

        public final boolean a(UUID uuid) {
            return kv.a.equals(this.e) || uuid.equals(this.e);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            a aVar = (a) obj;
            return yw.a((Object) this.a, (Object) aVar.a) && yw.a((Object) this.b, (Object) aVar.b) && yw.a(this.e, aVar.e) && Arrays.equals(this.c, aVar.c);
        }

        public final int hashCode() {
            if (this.d == 0) {
                int iHashCode = this.e.hashCode() * 31;
                String str = this.a;
                this.d = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.b.hashCode()) * 31) + Arrays.hashCode(this.c);
            }
            return this.d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.e.getMostSignificantBits());
            parcel.writeLong(this.e.getLeastSignificantBits());
            parcel.writeString(this.a);
            parcel.writeString(this.b);
            parcel.writeByteArray(this.c);
        }
    }
}
