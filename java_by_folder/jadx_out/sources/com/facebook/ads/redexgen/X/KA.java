package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class KA extends AbstractRunnableC0722Kv {
    public static String[] A02 = {"NpaKE5UdtAyMHqvaLPx4AGtZ31wY3C1j", "hZ", "QvlAFGERqyhtEWGueXr2oEhguGRVkueU", "1PB7Q2A0OVus1FFgj1K4N07XZBnviAmq", "QCLV5siYIKSB8enqXDrdMSWnSISBhPag", "u71qdrqstjoPYAgdzxDuhzTAB45rQyDC", "tsgBYsPi1Izoi1wW5rl36QAscdyZX4HE", "imzaDMEG6ltP9AayN9N6Pvq8SnbIyMdS"};
    public final /* synthetic */ int A00;
    public final /* synthetic */ C0845Pt A01;

    public KA(C0845Pt c0845Pt, int i) {
        this.A01 = c0845Pt;
        this.A00 = i;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        if (this.A01.A00.A00.getVideoView() != null) {
            int i = this.A00;
            if (A02[1].length() == 23) {
                throw new RuntimeException();
            }
            A02[5] = "iSSYmESuchF7uAVhXaEYpov3466pRlYS";
            if (i <= 0) {
                this.A01.A00.A00.getVideoView().A0e(false, 9);
            }
        }
    }
}
