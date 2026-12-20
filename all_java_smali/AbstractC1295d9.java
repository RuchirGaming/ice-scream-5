package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class AbstractC1295d9 extends AbstractC02180f {
    public static byte[] A02;
    public static String[] A03 = {"1", "OJ2IOsbUnCKybSqk53zM3JXcifahO", "e4RldewFXKwYCBzcZ5CwWZ5XjhlRHNiJ", "729G42gqUNiz5ZAUAxRhvFZ2YWMhTd0L", "J1Ql0tv9onNfDvsMKNTgjNyaDa6Pnzub", "9fBm", "mbPUpspz4Nj5AFGqwEe2w9x9WWs", "2uSYGuFAJgr"};
    public final C02240m A00;
    public final boolean A01;

    public static String A09(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 30);
            if (A03[3].charAt(0) != '7') {
                throw new RuntimeException();
            }
            A03[5] = "PWjD";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A02 = new byte[]{93, 114, 119, 125, 117, 62, 114, 113, 121, 121, 123, 122, 71, 68, 70, 78, 122, 81, 76, 72, SignedBytes.MAX_POWER_OF_TWO, Ascii.SYN, Ascii.US, Ascii.ESC, Ascii.FF, Ascii.US, 37, Ascii.SO, 19, Ascii.ETB, Ascii.US, 45, 55, 54, 33, 45, 47, 39};
    }

    public abstract void A0C();

    static {
        A0A();
    }

    public AbstractC1295d9(XT xt, JT jt, String str, @Nullable C02240m c02240m, boolean z) {
        super(xt, jt, str);
        this.A00 = c02240m;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02180f
    public final void A0B() {
        C02240m c02240m = this.A00;
        if (c02240m != null) {
            c02240m.A07(this.A02);
        }
        A0C();
    }

    public final void A0D(Map<String, String> userReturnDataMap, @Nullable EnumC02170e enumC02170e) {
        if (!TextUtils.isEmpty(this.A02)) {
            if (this instanceof C0579Fc) {
                super.A01.A9C(this.A02, userReturnDataMap);
            } else {
                JT jt = super.A01;
                String str = this.A02;
                if (A03[6].length() != 8) {
                    A03[6] = "4hYdj7INWre5bef3R1byHGHBMmQCX";
                    jt.A8y(str, userReturnDataMap);
                } else {
                    A03[5] = "IMSq";
                    jt.A8y(str, userReturnDataMap);
                }
            }
            boolean zA02 = EnumC02170e.A02(enumC02170e);
            if (A03[1].length() == 32) {
                throw new RuntimeException();
            }
            A03[0] = "X";
            C02240m c02240m = this.A00;
            if (c02240m != null) {
                c02240m.A06(enumC02170e);
                if (zA02) {
                    this.A00.A05();
                }
            } else {
                HashMap map = new HashMap();
                map.put(A09(21, 10, 100), Long.toString(-1L));
                map.put(A09(12, 9, 59), Long.toString(-1L));
                map.put(A09(31, 7, 92), EnumC02170e.A03.name());
                super.A01.A9F(this.A02, map);
            }
        }
        LN.A02(super.A00, A09(0, 12, 0));
    }
}
