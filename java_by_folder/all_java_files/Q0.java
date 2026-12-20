package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class Q0 implements InterfaceC0876Qy {
    public static String[] A01 = {"uB1RC", "E7rLPB8klTW5J9FjuULp7NzB4AWE19Zm", "BGfRoGqubHgomR1aknLAm7BQoVqY9Rjo", "2aqRDajB7mkFiu8JUeuEjEkcXKsGj4gd", "YPIu8FWl8tmTV", "O2dNNTCX3dr0fdBVB7HhwqWACslxe6aK", "WKmspm9NaQlidgYEldSczPSkp8W1cJlS", "CDbKVWoo3Luj5aOlcVCk0HC1kDrFWNgV"};
    public final /* synthetic */ PV A00;

    public Q0(PV pv) {
        this.A00 = pv;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0876Qy
    public final void AD4() {
        if (this.A00.A02 != null) {
            PV pv = this.A00;
            if (A01[3].charAt(8) == 'm') {
                throw new RuntimeException();
            }
            A01[3] = "G62o5XZ8JRlbj2NUyH9KkdSeUCUXeXTA";
            pv.A02.A3q(this.A00.A03.A7L());
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0876Qy
    public final void AD6(R0 r0) {
        if (this.A00.A02 == null) {
            return;
        }
        if (r0 != null && r0.A00()) {
            MU mu = this.A00.A02;
            PV pv = this.A00;
            if (A01[5].length() == 14) {
                throw new RuntimeException();
            }
            A01[1] = "MYgqySdSEunU6EGhIZ8lv2VKjJmAUpiH";
            mu.A3q(pv.A03.A7M());
            return;
        }
        this.A00.A02.A3q(this.A00.A03.A7L());
    }
}
