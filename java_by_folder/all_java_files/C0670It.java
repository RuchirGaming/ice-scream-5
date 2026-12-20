package com.facebook.ads.redexgen.X;

import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.It, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0670It {
    public static byte[] A02;
    public static String[] A03 = {"bNwv9DTrsFpr", "zbhYB7daSjPcuvBmkTZuqaAPzZ9zn8h", "FRkSQOtD666PiwdWpMANCzaC3fIlZstE", "hSncHK0YMcK7Os9UUgTo3Hp6GRz3gib", "Da8z6HvdaVwrG586sIxSQ6hlHOkGiutI", "7Q5nL4gzRbsCGic6ITFl05T54duLJG5D", "soaxh0FZrqdNmpGhlM75NEwupCBAn2wQ", "H3bjs2QdHQpI"};
    public final int A00;
    public final List<byte[]> A01;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-22, Ascii.ETB, Ascii.ETB, Ascii.DC4, Ascii.ETB, -59, Ascii.NAK, 6, Ascii.ETB, Ascii.CAN, Ascii.SO, 19, Ascii.FF, -59, -19, -22, -5, -24, -59, 8, Ascii.DC4, 19, Ascii.VT, Ascii.SO, Ascii.FF};
    }

    static {
        A02();
    }

    public C0670It(List<byte[]> initializationData, int i) {
        this.A01 = initializationData;
        this.A00 = i;
    }

    public static C0670It A00(IV iv) throws AS {
        try {
            iv.A0Z(21);
            int csdStartPosition = iv.A0E() & 3;
            int i = iv.A0E();
            int numberOfNalUnits = 0;
            int iA06 = iv.A06();
            int i2 = 0;
            while (true) {
                String[] strArr = A03;
                String str = strArr[7];
                String str2 = strArr[0];
                int length = str.length();
                int csdLength = str2.length();
                if (length != csdLength) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A03;
                strArr2[7] = "tNmJvjDEnkcZ";
                strArr2[0] = "FarTxLmaqbLK";
                if (i2 < i) {
                    iv.A0Z(1);
                    int iA0I = iv.A0I();
                    for (int i3 = 0; i3 < iA0I; i3++) {
                        int iA0I2 = iv.A0I();
                        int csdLength2 = iA0I2 + 4;
                        numberOfNalUnits += csdLength2;
                        iv.A0Z(iA0I2);
                    }
                    i2++;
                } else {
                    iv.A0Y(iA06);
                    byte[] bArr = new byte[numberOfNalUnits];
                    int i4 = 0;
                    for (int bufferPosition = 0; bufferPosition < i; bufferPosition++) {
                        iv.A0Z(1);
                        int i5 = iv.A0I();
                        for (int i6 = 0; i6 < i5; i6++) {
                            int j = iv.A0I();
                            byte[] bArr2 = IR.A03;
                            int nalUnitLength = IR.A03.length;
                            System.arraycopy(bArr2, 0, bArr, i4, nalUnitLength);
                            int nalUnitLength2 = IR.A03.length;
                            int i7 = i4 + nalUnitLength2;
                            byte[] bArr3 = iv.A00;
                            int nalUnitLength3 = iv.A06();
                            System.arraycopy(bArr3, nalUnitLength3, bArr, i7, j);
                            i4 = i7 + j;
                            iv.A0Z(j);
                        }
                    }
                    return new C0670It(numberOfNalUnits == 0 ? null : Collections.singletonList(bArr), csdStartPosition + 1);
                }
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new AS(A01(0, 25, 121), e);
        }
    }
}
