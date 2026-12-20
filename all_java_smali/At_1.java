package com.yandex.metrica.impl.ob;

import android.os.ParcelUuid;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class At {
    public final b a;
    public final List<a> b;
    public final long c;
    public final long d;

    public static class a {
        public final String a;
        public final String b;
        public final C0184a c;
        public final b d;
        public final c e;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.At$a$a, reason: collision with other inner class name */
        public static class C0184a {
            public final int a;
            public final byte[] b;
            public final byte[] c;

            public C0184a(int i, byte[] bArr, byte[] bArr2) {
                this.a = i;
                this.b = bArr;
                this.c = bArr2;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0184a.class != obj.getClass()) {
                    return false;
                }
                C0184a c0184a = (C0184a) obj;
                if (this.a == c0184a.a && Arrays.equals(this.b, c0184a.b)) {
                    return Arrays.equals(this.c, c0184a.c);
                }
                return false;
            }

            public int hashCode() {
                return (((this.a * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c);
            }

            public String toString() {
                return "ManufacturerData{manufacturerId=" + this.a + ", data=" + Arrays.toString(this.b) + ", dataMask=" + Arrays.toString(this.c) + '}';
            }
        }

        public static class b {
            public final ParcelUuid a;
            public final byte[] b;
            public final byte[] c;

            public b(String str, byte[] bArr, byte[] bArr2) {
                this.a = ParcelUuid.fromString(str);
                this.b = bArr;
                this.c = bArr2;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || b.class != obj.getClass()) {
                    return false;
                }
                b bVar = (b) obj;
                if (this.a.equals(bVar.a) && Arrays.equals(this.b, bVar.b)) {
                    return Arrays.equals(this.c, bVar.c);
                }
                return false;
            }

            public int hashCode() {
                return (((this.a.hashCode() * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c);
            }

            public String toString() {
                return "ServiceData{uuid=" + this.a + ", data=" + Arrays.toString(this.b) + ", dataMask=" + Arrays.toString(this.c) + '}';
            }
        }

        public static class c {
            public final ParcelUuid a;
            public final ParcelUuid b;

            public c(ParcelUuid parcelUuid, ParcelUuid parcelUuid2) {
                this.a = parcelUuid;
                this.b = parcelUuid2;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                c cVar = (c) obj;
                if (!this.a.equals(cVar.a)) {
                    return false;
                }
                ParcelUuid parcelUuid = this.b;
                ParcelUuid parcelUuid2 = cVar.b;
                if (parcelUuid != null) {
                    return parcelUuid.equals(parcelUuid2);
                }
                return parcelUuid2 == null;
            }

            public int hashCode() {
                int iHashCode = this.a.hashCode() * 31;
                ParcelUuid parcelUuid = this.b;
                return iHashCode + (parcelUuid != null ? parcelUuid.hashCode() : 0);
            }

            public String toString() {
                return "ServiceUuid{uuid=" + this.a + ", uuidMask=" + this.b + '}';
            }
        }

        public a(String str, String str2, C0184a c0184a, b bVar, c cVar) {
            this.a = str;
            this.b = str2;
            this.c = c0184a;
            this.d = bVar;
            this.e = cVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.a;
            if (str == null ? aVar.a != null : !str.equals(aVar.a)) {
                return false;
            }
            String str2 = this.b;
            if (str2 == null ? aVar.b != null : !str2.equals(aVar.b)) {
                return false;
            }
            C0184a c0184a = this.c;
            if (c0184a == null ? aVar.c != null : !c0184a.equals(aVar.c)) {
                return false;
            }
            b bVar = this.d;
            if (bVar == null ? aVar.d != null : !bVar.equals(aVar.d)) {
                return false;
            }
            c cVar = this.e;
            c cVar2 = aVar.e;
            if (cVar != null) {
                return cVar.equals(cVar2);
            }
            return cVar2 == null;
        }

        public int hashCode() {
            String str = this.a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            C0184a c0184a = this.c;
            int iHashCode3 = (iHashCode2 + (c0184a != null ? c0184a.hashCode() : 0)) * 31;
            b bVar = this.d;
            int iHashCode4 = (iHashCode3 + (bVar != null ? bVar.hashCode() : 0)) * 31;
            c cVar = this.e;
            return iHashCode4 + (cVar != null ? cVar.hashCode() : 0);
        }

        public String toString() {
            return "Filter{deviceAddress='" + this.a + "', deviceName='" + this.b + "', data=" + this.c + ", serviceData=" + this.d + ", serviceUuid=" + this.e + '}';
        }
    }

    public static class b {
        public final a a;
        public final EnumC0185b b;
        public final c c;
        public final d d;
        public final long e;

        public enum a {
            ALL_MATCHES,
            FIRST_MATCH,
            MATCH_LOST
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.At$b$b, reason: collision with other inner class name */
        public enum EnumC0185b {
            AGGRESSIVE,
            STICKY
        }

        public enum c {
            ONE_AD,
            FEW_AD,
            MAX_AD
        }

        public enum d {
            LOW_POWER,
            BALANCED,
            LOW_LATENCY
        }

        public b(a aVar, EnumC0185b enumC0185b, c cVar, d dVar, long j) {
            this.a = aVar;
            this.b = enumC0185b;
            this.c = cVar;
            this.d = dVar;
            this.e = j;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.e == bVar.e && this.a == bVar.a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d;
        }

        public int hashCode() {
            int iHashCode = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
            long j = this.e;
            return iHashCode + ((int) (j ^ (j >>> 32)));
        }

        public String toString() {
            return "Settings{callbackType=" + this.a + ", matchMode=" + this.b + ", numOfMatches=" + this.c + ", scanMode=" + this.d + ", reportDelay=" + this.e + '}';
        }
    }

    public At(b bVar, List<a> list, long j, long j2) {
        this.a = bVar;
        this.b = list;
        this.c = j;
        this.d = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || At.class != obj.getClass()) {
            return false;
        }
        At at = (At) obj;
        if (this.c == at.c && this.d == at.d && this.a.equals(at.a)) {
            return this.b.equals(at.b);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        long j = this.c;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "BleCollectingConfig{settings=" + this.a + ", scanFilters=" + this.b + ", sameBeaconMinReportingInterval=" + this.c + ", firstDelay=" + this.d + '}';
    }
}
