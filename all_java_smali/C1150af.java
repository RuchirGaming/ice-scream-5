package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.af, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1150af implements C6B {
    public static byte[] A01;
    public static final String A02;
    public final XS A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 48);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{73, 116, 111, 105, 124, 120, 101, 99, 98, 44, 110, 121, 101, 96, 104, 101, 98, 107, 44, 74, 77, 66, 44, 96, 99, 107, 107, 101, 98, 107, 44, 70, 95, 67, 66, 69, 87, 77, SignedBytes.MAX_POWER_OF_TWO, 71, 65, 122, 65, 68, 81, 68, 122, 73, 74, 66, 66, 76, 75, 66, 72, 67, 78, 121, 110, 65, 71, 32, 54, 39, 9, Ascii.DLE, Ascii.RS};
    }

    static {
        A01();
        A02 = C1150af.class.getSimpleName();
    }

    public C1150af(XS xs) {
        this.A00 = xs;
    }

    @Override // com.facebook.ads.redexgen.X.C6B
    public final void A9A(String str, String str2, int i, int i2, int i3, JSONObject jSONObject, EnumC03816p enumC03816p) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(A00(35, 4, 20), str);
            jSONObject2.put(A00(54, 3, 26), str2);
            jSONObject2.put(A00(57, 2, 42), i);
            jSONObject2.put(A00(59, 2, 3), i2);
            jSONObject2.put(A00(61, 3, 99), i3);
            jSONObject2.put(A00(64, 3, 74), AnonymousClass76.A01(jSONObject.toString(), str2));
            C04228n c04228n = new C04228n(jSONObject2.toString());
            c04228n.A03(1);
            this.A00.A06().A8r(A00(39, 15, 21), IronSourceConstants.BN_RELOAD_FAILED, c04228n);
        } catch (JSONException e) {
            Log.e(A02, A00(0, 35, 60), e);
        }
    }
}
