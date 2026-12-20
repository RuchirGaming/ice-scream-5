package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0843Pr extends AbstractRunnableC0722Kv {
    public static String[] A04 = {"pUIboC8CwdUMtM1tPR8iEtPz8p", "ladzvmq", "gZiIZXhhpFNWaRiPv", "vQtAVDGFp8M", "7j30UYRlUEXcM4Kd2wK", "XchzO9Mtzl1GyvdPdWlZd1J0iwZmFx3H", "VTwPVxpRcW0", "YPnzN72MuP4y3lnuBhqZ0NoSyY"};
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C0840Po A02;
    public final /* synthetic */ QW A03;

    public C0843Pr(C0840Po c0840Po, QW qw, int i, int i2) {
        this.A02 = c0840Po;
        this.A03 = qw;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        if (this.A03 == QW.A07) {
            this.A02.A0L(EnumC0677Ja.A0o);
            this.A02.A09.A0D().A2v();
            this.A02.A0A.A02(C0840Po.A0C());
            return;
        }
        if (this.A03 == QW.A03) {
            this.A02.A0L(EnumC0677Ja.A0j);
            this.A02.A03 = true;
            this.A02.A0A.A02(C0840Po.A0F);
            this.A02.A0K(this.A00);
            return;
        }
        QW qw = this.A03;
        QW qw2 = QW.A06;
        String[] strArr = A04;
        if (strArr[0].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A04[5] = "Wlqb3PCyph61UkVVxo7ng7VZa1hYfmo4";
        if (qw == qw2) {
            this.A02.A0L(EnumC0677Ja.A0i);
            this.A02.A09.A0D().A2n();
            this.A02.A03 = true;
            this.A02.A06.removeCallbacksAndMessages(null);
            C9O c9o = this.A02.A0A;
            int i = this.A01;
            c9o.A02(new C04097v(i, i));
            this.A02.A0K(this.A01);
            return;
        }
        if (this.A03 == QW.A0A) {
            if (JD.A1E(this.A02.A09)) {
                this.A02.A09.A09().ACa();
            }
            this.A02.A0L(EnumC0677Ja.A0m);
            this.A02.A09.A0D().A32();
            this.A02.A0A.A02(C0840Po.A0G);
            this.A02.A06.removeCallbacksAndMessages(null);
            this.A02.A0H();
            return;
        }
        if (this.A03 == QW.A05) {
            this.A02.A0L(EnumC0677Ja.A0l);
            this.A02.A09.A0D().A2r();
            C9O c9o2 = this.A02.A0A;
            final int i2 = this.A00;
            c9o2.A02(new AbstractC0760Mj(i2) { // from class: com.facebook.ads.redexgen.X.7u
            });
            this.A02.A06.removeCallbacksAndMessages(null);
            this.A02.A0K(this.A00);
            return;
        }
        if (this.A03 == QW.A04) {
            this.A02.A0L(EnumC0677Ja.A0k);
            this.A02.A09.A0D().A2o();
            this.A02.A0A.A02(C0840Po.A0J);
            this.A02.A06.removeCallbacksAndMessages(null);
            return;
        }
        if (this.A03 == QW.A09) {
            this.A02.A0L(EnumC0677Ja.A0i);
            this.A02.A09.A0D().A2x();
            this.A02.A03 = true;
            this.A02.A06.removeCallbacksAndMessages(null);
            this.A02.A0A.A02(new C04097v(this.A00, this.A01));
            this.A02.A0K(this.A00);
        }
    }
}
