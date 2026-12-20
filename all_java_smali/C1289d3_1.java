package com.facebook.ads.redexgen.X;

import com.google.common.base.Ascii;
import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1289d3 extends AbstractRunnableC0722Kv {
    public static byte[] A01;
    public static String[] A02 = {"oskFp91e5pmXbfqncEKHUOJlooKh56jY", "lReJ4EGI0ZfzcS4beAfFSCPJefxJWm51", "X9zy5AMUM8AKtatrcfePQZWL0uWUICrn", "wxwSRA3odXIdIsY7f5yZfv3v7", "O6Pxh8VVn00f1EJnP312TgPdEktEk3X8", "2QJh3yF6", "0YwPA87fpumxZ406JTpoKHsZ368w", "aJIZZEX98MAeULDgBorQq277OQTM9IaN"};
    public final /* synthetic */ String A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        byte[] bArr = {Ascii.GS, 41, Ascii.FS, 40, 44, Ascii.FS, 37, Ascii.SUB, 48, Ascii.SYN, Ascii.SUB, Ascii.CAN, 39, 39, 32, 37, Ascii.RS};
        String[] strArr = A02;
        if (strArr[2].charAt(10) != strArr[7].charAt(10)) {
            throw new RuntimeException();
        }
        A02[5] = "QkfkB";
        A01 = bArr;
    }

    static {
        A02();
    }

    public C1289d3(String str) {
        this.A00 = str;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        String strA00 = A00(0, 17, 116);
        try {
            C02320u.A04.await();
            if (C02320u.A0I(this.A00)) {
                ((C1M) C02320u.A00.A03().get(this.A00)).A04((int) (System.currentTimeMillis() / 1000));
                C02320u.A00.A06(this.A00);
                C02320u.A00.A04();
                C02320u.A09();
            }
        } catch (InterruptedException e) {
            C02320u.A01.A06().A8q(strA00, C04218m.A10, new C04228n(e));
        } catch (JSONException e2) {
            C02320u.A07();
            C02320u.A01.A06().A8q(strA00, C04218m.A0z, new C04228n(e2));
        }
    }
}
