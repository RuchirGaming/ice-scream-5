package com.facebook.ads.redexgen.X;

import com.google.common.base.Ascii;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1064Yh implements InterfaceC03766k {
    public static byte[] A01;
    public static String[] A02 = {"Wdahz1Wjl3dMmMcpJsybmGRAeciA4tMI", "owhKI", "oRwt0jb9EEblUBuGQWVNL6ozc0Rzi0vw", "l56im1aaEdwcDHM5hLD8b", "Eu2PxKSDFU9lAkWHn67wF6yqVh6mLTIL", "0Vvrgp6tuvzAmenwYfecbhGxQfkK1YW3", "HQi", "vUie1Te"};
    public final /* synthetic */ YQ A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 30);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ascii.DC2, 121, 120, 106, 1, Ascii.DC4};
    }

    static {
        A01();
    }

    public C1064Yh(YQ yq) {
        this.A00 = yq;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if (this.A00.A05 != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < i; i++) {
                sb.append(this.A00.A05[i].name);
                int i2 = this.A00.A05.length;
                if (i != i2 - 1) {
                    sb.append(A00(0, 1, 6));
                }
            }
            AbstractC03916z signalValueTypeDef = this.A00.A08(AnonymousClass78.A08(sb.toString().getBytes(A00(1, 5, 50)), AnonymousClass77.A06));
            return signalValueTypeDef;
        }
        AbstractC03916z abstractC03916zA07 = this.A00.A07(EnumC03876v.A07);
        String[] strArr = A02;
        if (strArr[5].charAt(15) == strArr[0].charAt(15)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[2] = "PIV5HCfMNdAm4GWeouxefmFP0XOPfsYa";
        strArr2[4] = "Fq26Ssz9KPDLteFZDGni0zECOafhdUl8";
        return abstractC03916zA07;
    }
}
