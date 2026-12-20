package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public interface B8 {
    public static final ByteBuffer A00 = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean A45(int i, int i2, int i3) throws B7;

    ByteBuffer A6x();

    int A6y();

    int A6z();

    int A70();

    boolean A8F();

    boolean A8J();

    void ADA();

    void ADB(ByteBuffer byteBuffer);

    void flush();

    void reset();
}
