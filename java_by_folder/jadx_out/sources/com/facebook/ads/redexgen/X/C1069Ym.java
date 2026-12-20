package com.facebook.ads.redexgen.X;

import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ym, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1069Ym implements InterfaceC03766k {
    public final /* synthetic */ C1067Yk A00;

    public C1069Ym(C1067Yk c1067Yk) {
        this.A00 = c1067Yk;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() throws Exception {
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        HashMap map = new HashMap();
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
            map.put(networkInterfaceNextElement.getDisplayName(), new C1068Yl(networkInterfaceNextElement.getInetAddresses(), null));
        }
        return this.A00.A02(map);
    }
}
