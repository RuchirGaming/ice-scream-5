package com.facebook.ads.redexgen.X;

import android.graphics.Rect;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class UA implements JI {
    public static String[] A02 = {"AMQNzlG2eGPOJo74lPpddO6twtMEce", "8uZuLGh3CZSzV4eSaK74M9a8aAW81o1g", "CYs8BZmCr6kO5jRRUq4laItl384RlovT", "PO4hUmmCpilEicL1R3sLdD9hI0Kiey5Z", "WmgRsP13YsLJamj9MMjVCco3tjnpIVCq", "0ErvOAeoLZJf3MJzf6jF5Cw5BrHPqp", "S0kgbIpbc64QMPj8XCJtTK8zDrzNpUnW", "MO6xPizLQkqntlkNHRrNVg7dZ2stU5UP"};
    public final Rect A00 = new Rect();
    public final Rect A01 = new Rect();

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dj != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public static boolean A00(C1330dj<JJ, JO> c1330dj) {
        if (c1330dj.A01.A05()) {
            return c1330dj.A02.A07();
        }
        if (!c1330dj.A01.A06()) {
            return true;
        }
        JO jo = c1330dj.A02;
        String[] strArr = A02;
        if (strArr[3].charAt(7) != strArr[2].charAt(7)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[3] = "8O0EOVeCMdEJdeSbYPFIeNjJXhTUSITs";
        strArr2[2] = "Km62DwbCV8Ma1ecjtuIU72b1y8KakI9d";
        return jo.A06();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dj != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    private boolean A01(C1330dj<JJ, JO> c1330dj, InterfaceC1319dY interfaceC1319dY) {
        float fA7i = -1.0f;
        try {
            fA7i = interfaceC1319dY.A7i(c1330dj);
        } catch (IllegalStateException unused) {
        }
        if (fA7i > 0.0f && A00(c1330dj)) {
            return true;
        }
        if (c1330dj.A01.A00().getGlobalVisibleRect(this.A01) && this.A01.bottom - this.A01.top > 0 && A00(c1330dj)) {
            return true;
        }
        interfaceC1319dY.A7h(this.A00);
        interfaceC1319dY.A6f(c1330dj, this.A01);
        return (this.A00.bottom - this.A00.top > 0 && this.A01.bottom - this.A00.top > 0) && A00(c1330dj);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dj != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public final void A02(C1330dj<JJ, JO> c1330dj, InterfaceC1319dY interfaceC1319dY) {
        if (c1330dj.A02.A04() && A01(c1330dj, interfaceC1319dY)) {
            c1330dj.A02.A01();
            c1330dj.A01.A02().A97(c1330dj.A01.A03(), c1330dj.A01.A04());
        }
        if (c1330dj.A02.A05() && JD.A14(c1330dj.A01.A01())) {
            c1330dj.A02.A02();
            c1330dj.A01.A02().A8x(c1330dj.A01.A03(), c1330dj.A01.A04());
        }
    }
}
