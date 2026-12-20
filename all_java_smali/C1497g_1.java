package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1497g {
    public static final int[] a = new int[0];
    public static final long[] b = new long[0];
    public static final float[] c = new float[0];
    public static final double[] d = new double[0];
    public static final boolean[] e = new boolean[0];
    public static final String[] f = new String[0];
    public static final byte[][] g = new byte[0][];
    public static final byte[] h = new byte[0];

    public static int a(int i) {
        return i >>> 3;
    }

    static int a(int i, int i2) {
        return (i << 3) | i2;
    }

    public static final int a(C1336a c1336a, int i) throws IOException {
        int iB = c1336a.b();
        c1336a.g(i);
        int i2 = 1;
        while (c1336a.r() == i) {
            c1336a.g(i);
            i2++;
        }
        c1336a.f(iB);
        return i2;
    }

    static int b(int i) {
        return i & 7;
    }

    public static boolean b(C1336a c1336a, int i) throws IOException {
        return c1336a.g(i);
    }
}
