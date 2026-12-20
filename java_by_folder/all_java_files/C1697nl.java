package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public class C1697nl {
    public final String a;
    public final String b;

    public C1697nl(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1697nl.class != obj.getClass()) {
            return false;
        }
        C1697nl c1697nl = (C1697nl) obj;
        String str = this.a;
        if (str == null ? c1697nl.a != null : !str.equals(c1697nl.a)) {
            return false;
        }
        String str2 = this.b;
        String str3 = c1697nl.b;
        if (str2 != null) {
            return str2.equals(str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AppMetricaDeviceIdentifiers{deviceID='" + this.a + "', deviceIDHash='" + this.b + "'}";
    }
}
