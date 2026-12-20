package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Xr {
    public final String a;
    public final long b;
    public final long c;

    private Xr(byte[] bArr) throws C1417d {
        C1433dq c1433dqA = C1433dq.a(bArr);
        this.a = c1433dqA.b;
        this.b = c1433dqA.d;
        this.c = c1433dqA.c;
    }

    public static Xr a(byte[] bArr) throws C1417d {
        if (C1818sd.a(bArr)) {
            return null;
        }
        return new Xr(bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Xr.class != obj.getClass()) {
            return false;
        }
        Xr xr = (Xr) obj;
        if (this.b == xr.b && this.c == xr.c) {
            return this.a.equals(xr.a);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        long j = this.b;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.c;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "ReferrerInfo{installReferrer='" + this.a + "', referrerClickTimestampSeconds=" + this.b + ", installBeginTimestampSeconds=" + this.c + '}';
    }

    public byte[] a() {
        C1433dq c1433dq = new C1433dq();
        c1433dq.b = this.a;
        c1433dq.d = this.b;
        c1433dq.c = this.c;
        return AbstractC1443e.a(c1433dq);
    }

    public Xr(String str, long j, long j2) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }
}
