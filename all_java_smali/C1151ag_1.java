package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import com.tapjoy.TJAdUnitConstants;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1151ag implements C6C {
    public static String[] A02 = {"iWDBF2OKl3jtj3mE0UZLtkhUaVvUxXqs", "ms2LCEwCyzsqM8QDDj0PRev1P1CSm3w7", "hMtVrOKQMF9h", "gi6PEiuAAOhVuZEccjIoIAk9XYc1uF", "R32JKWcbl7Qu2cyp2LhmQehQDOktlipk", "kBJUlLOX6LAUVPMDIzawXbz3hNZwTKWy", "5r9f7V6KCkM3IvysTdnytDlDBRDUQAcw", "vGzO7SO4CN32udhBb2qyIGFDHHv1hOkX"};
    public final C1149ae A00;
    public final XS A01;

    public C1151ag(XS xs) {
        this.A01 = xs;
        this.A00 = new C1149ae(xs);
    }

    public final C1149ae A00() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.C6C
    @SuppressLint({"BadMethodUse-java.lang.String.length"})
    public final void ADj(Throwable th) {
        if (th == null || C03645y.A00(this.A01) >= Math.random()) {
            return;
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        C1149ae c1149ae = this.A00;
        String strA02 = AnonymousClass67.A04.A02();
        String strA03 = AnonymousClass68.A06.A02();
        HashMap map = new HashMap();
        String message = th.getMessage();
        if (string != null) {
            int length = string.length();
            if (A02[1].charAt(16) != 'D') {
                throw new RuntimeException();
            }
            A02[5] = "Ct83iaSYEVOHUGfDQtOJkAbKybUxEBTx";
            if (length > 500) {
                string = string.substring(0, TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL);
            }
        }
        c1149ae.A91(strA02, strA03, map, null, message, string, th.getClass().getSimpleName());
    }
}
