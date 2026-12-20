package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0946Tq implements C7B {
    public static byte[] A03;
    public static String[] A04 = {"8KjqebZv60QJkTDxRMgw9", "thfRn5pDzJN70UFYfVIlaB6cN7Gudk2R", "C9BVpw9UV8RgNssPir2gScGxH", "7AiIJI7TwWfHsESFux14U5S4ACJbRhuU", "Q7zUSmRtSU1V7fItr4R7SI8x29M95mvp", "Azfz", "38Oiuq4LYjnMY2HJpsmmy", "sSYHnhmgAc6ueqp"};
    public final /* synthetic */ C1284cy A00;
    public final /* synthetic */ C0939Tj A01;
    public final /* synthetic */ boolean A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{-41, -14, -6, -3, -10, -11, -79, 5, 0, -79, -11, 0, 8, -1, -3, 0, -14, -11, -79, -14, -79, -2, -10, -11, -6, -14, -65};
    }

    static {
        A01();
    }

    public C0946Tq(C0939Tj c0939Tj, C1284cy c1284cy, boolean z) {
        this.A01 = c0939Tj;
        this.A00 = c1284cy;
        this.A02 = z;
    }

    @Override // com.facebook.ads.redexgen.X.C7B
    public final void AA5() {
        if (this.A01.A0a != null) {
            this.A01.A0a.A0X();
            this.A01.A0a = null;
        }
        AdErrorType adErrorType = AdErrorType.CACHE_FAILURE_ERROR;
        String strA00 = A00(0, 27, 49);
        this.A01.A0D.A0D().A2a(C0749Ly.A01(this.A01.A00), adErrorType.getErrorCode(), strA00);
        if (this.A01.A0H != null) {
            this.A01.A0H.AAW(K3.A01(adErrorType, strA00));
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0077  */
    @Override // com.facebook.ads.redexgen.X.C7B
    public final void AAC() {
        C0939Tj c0939Tj = this.A01;
        c0939Tj.A0a = this.A00;
        if (this.A02 && c0939Tj.A0A != null) {
            F6 f6 = this.A01.A0A;
            String[] strArr = A04;
            if (strArr[4].charAt(21) == strArr[1].charAt(21)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[4] = "VPn7Tjnl2g2ZoGzxCsTNTuvzL6QbPFmz";
            strArr2[1] = "YMqnQw7eyVGctn758ocTTHmAed4stf5y";
            f6.A0F();
        }
        if (this.A01.A0H != null) {
            C0939Tj c0939Tj2 = this.A01;
            String[] strArr3 = A04;
            if (strArr3[4].charAt(21) != strArr3[1].charAt(21)) {
                String[] strArr4 = A04;
                strArr4[2] = "6qlMxmRDBvH4L6kOfkSoYm3n5";
                strArr4[7] = "yt5qGGbrsd8TRcD";
                if (c0939Tj2.A0F.equals(EnumC0688Jl.A04)) {
                    if (!this.A01.A0p()) {
                        this.A01.A0H.ABE();
                    }
                }
            } else {
                String[] strArr5 = A04;
                strArr5[4] = "NqrZxTPTxSSE484geuNhnuVXrlMqLfJJ";
                strArr5[1] = "nXt660y1rE1HMRNPODglVba6eKGAZLBD";
                if (c0939Tj2.A0F.equals(EnumC0688Jl.A04)) {
                    if (!this.A01.A0p()) {
                        this.A01.A0H.ABE();
                    }
                }
            }
            if (this.A02) {
                this.A01.A0H.A9k();
            }
        }
    }
}
