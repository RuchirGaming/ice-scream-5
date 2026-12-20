package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1290d4 extends AbstractRunnableC0722Kv {
    public static byte[] A01;
    public static String[] A02 = {"CdCLIQRd", "Gozok8EGiq89CC7S8QZsNr", "pl5lQHAXyLio1ost", "M44cRouQCRL7K0vypo2P04DU", "Y2GzUIW8g3L", "Bs9wehYqNd3BdGUVOwkaAN", "ajmsB695tQiR2xtfKUGvlSwazulcZzs7", "Sy9bhDNhoUd7kDt0yrvFBLns12VVbk64"};
    public final /* synthetic */ String A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = (bArrCopyOfRange[i4] - i3) - 47;
            if (A02[6].charAt(27) != 'c') {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[5] = "CuQnTMvQt2iEBPylhK7T15";
            strArr[1] = "FSZFy24WJ9CShZHmahty6u";
            bArrCopyOfRange[i4] = (byte) i5;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        if (A02[6].charAt(27) != 'c') {
            throw new RuntimeException();
        }
        A02[3] = "LuOw";
        A01 = new byte[]{-99, -87, -100, -88, -84, -100, -91, -102, -80, -106, -102, -104, -89, -89, -96, -91, -98};
    }

    static {
        A02();
    }

    public C1290d4(String str) {
        this.A00 = str;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        try {
            C02320u.A04.await();
            synchronized (C02320u.A00) {
                try {
                    Iterator<String> itKeys = C02320u.A00.A03().keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (C02320u.A0I(this.A00)) {
                            C02320u.A0B((C1M) C02320u.A00.A03().get(next), next, next.equals(this.A00));
                        }
                    }
                    C02320u.A00.A04();
                    C02320u.A09();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e) {
            C02320u.A01.A06().A8q(A00(0, 17, 8), C04218m.A10, new C04228n(e));
        } catch (JSONException e2) {
            C02320u.A07();
            C02320u.A01.A06().A8q(A00(0, 17, 8), C04218m.A0z, new C04228n(e2));
        }
    }
}
