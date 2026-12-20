package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1265cf extends AnonymousClass16 implements Serializable {
    public static byte[] A00 = null;
    public static final long serialVersionUID = 2751287062553772011L;

    static {
        A04();
    }

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{123, 108, 126, 104, 123, 109, 108, 109, 86, 127, 96, 109, 108, 102};
    }

    public C1265cf(List<AnonymousClass19> list) {
        super(list);
    }

    public static C1265cf A02(JSONObject jSONObject, XT xt) {
        C1265cf c1265cf = new C1265cf(AnonymousClass16.A01(jSONObject, xt, new C1266cg()));
        c1265cf.A0f(jSONObject);
        c1265cf.A0d(A03(0, 14, 8));
        return c1265cf;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass16
    public final int A0G() {
        if (A0m()) {
            return 2;
        }
        if (A0K().A0D().A06() != null) {
            return 1;
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass16
    public final int A0H() {
        return A0K().A0D().A04();
    }
}
