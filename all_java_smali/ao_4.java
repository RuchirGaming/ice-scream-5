package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.inmobi.unification.sdk.model.ASRequestParams;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: AdPlacement.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ao implements Parcelable {
    public static final Parcelable.Creator<ao> CREATOR = new Parcelable.Creator<ao>() { // from class: com.inmobi.media.ao.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ ao[] newArray(int i) {
            return new ao[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ao createFromParcel(Parcel parcel) {
            return new ao(parcel, (byte) 0);
        }
    };
    private final long a;
    private final long b;
    private final String c;
    private String d;
    private Map<String, String> e;
    private String f;
    private final String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private boolean l;
    private ASRequestParams m;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* synthetic */ ao(long j, long j2, String str, String str2, String str3, String str4, byte b) {
        this(j, j2, str, str2, str3, str4);
    }

    /* synthetic */ ao(Parcel parcel, byte b) {
        this(parcel);
    }

    /* JADX INFO: compiled from: AdPlacement.java */
    public static class a {
        private String c;
        private Map<String, String> d;
        private String e;
        private String f;
        private String g;
        private boolean j;
        private ASRequestParams l;
        private long a = Long.MIN_VALUE;
        private long b = Long.MIN_VALUE;
        private String i = "";
        private String k = "activity";
        private String h = UUID.randomUUID().toString();

        public a(String str, String str2) {
            this.f = str;
            this.c = str2;
        }

        public final a a(long j) {
            this.a = j;
            return this;
        }

        public final a b(long j) {
            this.b = j;
            return this;
        }

        public final a a(ao aoVar) {
            this.b = aoVar.b;
            this.a = aoVar.a;
            this.k = aoVar.k;
            this.d = aoVar.e;
            this.i = aoVar.j;
            return this;
        }

        public final a a(String str) {
            this.i = str;
            return this;
        }

        public final a b(String str) {
            this.k = str;
            return this;
        }

        public final a a(Map<String, String> map) {
            this.d = map;
            return this;
        }

        public final a c(String str) {
            this.e = str;
            return this;
        }

        public final a a(boolean z) {
            this.j = z;
            return this;
        }

        public final a a(ASRequestParams aSRequestParams) {
            this.l = aSRequestParams;
            return this;
        }

        public final a d(String str) {
            this.g = str;
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        public final ao a() {
            byte b;
            String str = this.c;
            int iHashCode = str.hashCode();
            if (iHashCode != -2101048242) {
                if (iHashCode == 557596132 && str.equals("AerServ")) {
                    b = 2;
                } else {
                    b = -1;
                }
            } else if (str.equals("InMobi")) {
                b = 1;
            } else {
                b = -1;
            }
            if (b != 2) {
                if (this.a == Long.MIN_VALUE) {
                    throw new IllegalStateException("When the integration type is IM, IM-Plc can't be empty");
                }
            } else if (this.b == Long.MIN_VALUE) {
                throw new IllegalStateException("When the integration type is AS, AS-Plc can't be empty");
            }
            ao aoVar = new ao(this.a, this.b, ao.a(this.d), this.f, this.c, this.g, (byte) 0);
            aoVar.f = this.e;
            aoVar.e = this.d;
            aoVar.j = this.i;
            aoVar.k = this.k;
            aoVar.i = this.h;
            aoVar.l = this.j;
            aoVar.m = this.l;
            return aoVar;
        }
    }

    private ao(long j, long j2, String str, String str2, String str3, String str4) {
        this.j = "";
        this.k = "activity";
        this.a = j;
        this.b = j2;
        this.c = str3;
        this.d = str;
        this.g = str2;
        if (str == null) {
            this.d = "";
        }
        this.h = str4;
    }

    private ao(Parcel parcel) {
        this.j = "";
        String str = "activity";
        this.k = "activity";
        this.b = parcel.readLong();
        this.a = parcel.readLong();
        this.c = parcel.readString();
        String string = parcel.readString();
        if (string != null) {
            byte b = -1;
            int iHashCode = string.hashCode();
            if (iHashCode != -1655966961) {
                if (iHashCode == -1006804125 && string.equals("others")) {
                    b = 2;
                }
            } else if (string.equals("activity")) {
                b = 1;
            }
            if (b == 2) {
                str = "others";
            }
        }
        this.k = str;
        this.g = parcel.readString();
    }

    public static String a(Map<String, String> map) {
        String str;
        return (map == null || (str = map.get("tp")) == null) ? "" : str;
    }

    public final String a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    public final String b() {
        byte b;
        String str = this.c;
        int iHashCode = str.hashCode();
        if (iHashCode != -2101048242) {
            if (iHashCode == 557596132 && str.equals("AerServ")) {
                b = 2;
            } else {
                b = -1;
            }
        } else if (str.equals("InMobi")) {
            b = 1;
        } else {
            b = -1;
        }
        return b != 2 ? "im" : "as";
    }

    public final void b(Map<String, String> map) {
        this.e = map;
    }

    public final Map<String, String> c() {
        return this.e;
    }

    public final String d() {
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    public final long e() {
        byte b;
        String str = this.c;
        int iHashCode = str.hashCode();
        if (iHashCode != -2101048242) {
            if (iHashCode == 557596132 && str.equals("AerServ")) {
                b = 2;
            } else {
                b = -1;
            }
        } else if (str.equals("InMobi")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b != 2) {
            return this.a;
        }
        return this.b;
    }

    public final boolean f() {
        return this.l;
    }

    public final ASRequestParams g() {
        return this.m;
    }

    public final long h() {
        return this.b;
    }

    public final long i() {
        return this.a;
    }

    public final String j() {
        return this.d;
    }

    public final String k() {
        return this.g;
    }

    public final void a(String str) {
        this.j = str;
    }

    public final String l() {
        return this.j;
    }

    public final String m() {
        return this.k;
    }

    public final void b(String str) {
        this.k = str;
    }

    public final String n() {
        return this.i;
    }

    public final String o() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ao aoVar = (ao) obj;
            if (this.a == aoVar.a && this.b == aoVar.b && this.c.equals(aoVar.c) && this.k.equals(aoVar.k) && this.d.equals(aoVar.d) && this.g.equals(aoVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.b;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.a;
        return ((((i + ((int) (j2 ^ (j2 >>> 31)))) * 30) + this.g.hashCode()) * 29) + this.k.hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    public final String toString() {
        byte b;
        String strA = a();
        int iHashCode = strA.hashCode();
        if (iHashCode != -2101048242) {
            if (iHashCode == 557596132 && strA.equals("AerServ")) {
                b = 2;
            } else {
                b = -1;
            }
        } else if (strA.equals("InMobi")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b != 2) {
            return String.valueOf(this.a);
        }
        return String.valueOf(this.b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.b);
        parcel.writeLong(this.a);
        parcel.writeString(this.c);
        parcel.writeString(this.k);
        parcel.writeString(this.g);
    }
}
