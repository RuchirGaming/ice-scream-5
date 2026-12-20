package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1443e {
    protected volatile int a = -1;

    public static final byte[] a(AbstractC1443e abstractC1443e) {
        int iC = abstractC1443e.c();
        byte[] bArr = new byte[iC];
        b(abstractC1443e, bArr, 0, iC);
        return bArr;
    }

    protected int a() {
        return 0;
    }

    public abstract AbstractC1443e a(C1336a c1336a) throws IOException;

    public void a(C1363b c1363b) throws IOException {
    }

    public int b() {
        if (this.a < 0) {
            c();
        }
        return this.a;
    }

    public int c() {
        int iA = a();
        this.a = iA;
        return iA;
    }

    public String toString() {
        return C1470f.a(this);
    }

    public static final <T extends AbstractC1443e> T a(T t, byte[] bArr) throws C1417d {
        return (T) a(t, bArr, 0, bArr.length);
    }

    public static final <T extends AbstractC1443e> T a(T t, byte[] bArr, int i, int i2) throws C1417d {
        try {
            C1336a c1336aA = C1336a.a(bArr, i, i2);
            t.a(c1336aA);
            c1336aA.a(0);
            return t;
        } catch (C1417d e) {
            throw e;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public static final void b(AbstractC1443e abstractC1443e, byte[] bArr, int i, int i2) {
        try {
            C1363b c1363bA = C1363b.a(bArr, i, i2);
            abstractC1443e.a(c1363bA);
            c1363bA.a();
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }
}
