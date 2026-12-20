package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ry implements Sy {
    public final int a;

    public Ry(int i) {
        this.a = i;
    }

    public static int b(Sy... syArr) {
        int iA = 0;
        for (Sy sy : syArr) {
            if (sy != null) {
                iA += sy.a();
            }
        }
        return iA;
    }

    @Override // com.yandex.metrica.impl.ob.Sy
    public int a() {
        return this.a;
    }

    public String toString() {
        return "BytesTruncatedInfo{bytesTruncated=" + this.a + '}';
    }

    public static Sy a(Sy... syArr) {
        return new Ry(b(syArr));
    }
}
