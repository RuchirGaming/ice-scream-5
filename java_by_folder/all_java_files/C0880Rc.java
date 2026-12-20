package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0880Rc extends QY {
    public static String[] A06 = {"9EcwbXL", "xSjvPMkgWWioBuUjephCpzaMcXmM2sD", "H", "Z0OwbQNEejaaYPjBGD9d9AX", "LifEXsQyKShCOMizwIOXiweZ0", "XJXBCYBKjtegaNwUZmi8zWUKmanAO", "UJgIUi3fLAa", "b39pUeydvHz6vxm1zIrt3qO8a47iYX"};
    public final /* synthetic */ JT A00;
    public final /* synthetic */ C0750Lz A01;
    public final /* synthetic */ PE A02;
    public final /* synthetic */ C0878Ra A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public C0880Rc(C0878Ra c0878Ra, String str, PE pe, JT jt, Map map, C0750Lz c0750Lz) {
        this.A03 = c0878Ra;
        this.A04 = str;
        this.A02 = pe;
        this.A00 = jt;
        this.A05 = map;
        this.A01 = c0750Lz;
    }

    @Override // com.facebook.ads.redexgen.X.QY
    public final void A03() {
        if (this.A03.A01.A0Z()) {
            return;
        }
        String str = this.A04;
        if (A06[0].length() != 7) {
            throw new RuntimeException();
        }
        A06[7] = "G0eOJNFPtps4qsYKpGpuAXPxSINW56";
        if (!TextUtils.isEmpty(str) && !this.A03.A04.get(this.A02.A02())) {
            this.A00.A8v(this.A04, new C0796Nu(this.A05).A03(this.A03.A02).A02(this.A01).A05());
            this.A03.A04.put(this.A02.A02(), true);
        }
    }
}
