package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class A9 extends Exception {
    public final int A00;
    public final int A01;

    public A9(int i, String str, Throwable th, int i2) {
        super(str, th);
        this.A01 = i;
        this.A00 = i2;
    }

    public static A9 A00(IOException iOException) {
        return new A9(0, null, iOException, -1);
    }

    public static A9 A01(Exception exc, int i) {
        return new A9(1, null, exc, i);
    }

    public static A9 A02(RuntimeException runtimeException) {
        return new A9(2, null, runtimeException, -1);
    }
}
