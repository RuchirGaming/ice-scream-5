package com.facebook.ads.redexgen.X;

import android.icu.util.TimeZone;
import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1050Xt implements InterfaceC03766k {
    public static String[] A01 = {"smnl8goxbtEXy2ari0oo94M5wBAsJ", "4jdGfKjJVtKongVqtnlXz1qpag9QmJcO", "6HhyQoH63eZiDTc8tIM8lg1a8XmlaMXL", "TRovmJ8dsKeWsGtAEtnO1NLs5DkGdItv", "EJDQOjfPW", "Fvhxx1JOY2tpNVIZJk2UFnorm88CMjoG", "Hr", "QB67UPOvQOrUPNaLWc8iYWX5dhIe7kRi"};
    public final /* synthetic */ C1049Xs A00;

    public C1050Xt(C1049Xs c1049Xs) {
        this.A00 = c1049Xs;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (Build.VERSION.SDK_INT < 24) {
            AbstractC03916z abstractC03916zA07 = this.A00.A07(EnumC03876v.A05);
            String[] strArr = A01;
            if (strArr[5].charAt(2) != strArr[2].charAt(2)) {
                throw new RuntimeException();
            }
            A01[0] = "zHpdef4a8sETM0qy6DqDlJHNwIYZi";
            return abstractC03916zA07;
        }
        return this.A00.A08(TimeZone.getDefault().getDisplayName());
    }
}
