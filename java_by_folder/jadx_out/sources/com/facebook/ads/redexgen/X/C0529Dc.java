package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0529Dc {
    public int A00;
    public long A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final DV A05;
    public final IU A06 = new IU(new byte[64]);
    public final C0660Ih A07;

    public C0529Dc(DV dv, C0660Ih c0660Ih) {
        this.A05 = dv;
        this.A07 = c0660Ih;
    }

    private void A00() {
        this.A06.A08(8);
        this.A03 = this.A06.A0F();
        this.A02 = this.A06.A0F();
        this.A06.A08(6);
        this.A00 = this.A06.A04(8);
    }

    private void A01() {
        this.A01 = 0L;
        if (this.A03) {
            this.A06.A08(4);
            long jA04 = ((long) this.A06.A04(3)) << 30;
            this.A06.A08(1);
            long jA05 = jA04 | ((long) (this.A06.A04(15) << 15));
            this.A06.A08(1);
            long jA06 = jA05 | ((long) this.A06.A04(15));
            this.A06.A08(1);
            if (!this.A04 && this.A02) {
                this.A06.A08(4);
                long jA07 = ((long) this.A06.A04(3)) << 30;
                this.A06.A08(1);
                long jA08 = jA07 | ((long) (this.A06.A04(15) << 15));
                this.A06.A08(1);
                long jA09 = jA08 | ((long) this.A06.A04(15));
                this.A06.A08(1);
                this.A07.A07(jA09);
                this.A04 = true;
            }
            long pts = this.A07.A07(jA06);
            this.A01 = pts;
        }
    }

    public final void A02() {
        this.A04 = false;
        this.A05.AE8();
    }

    public final void A03(IV iv) throws AS {
        iv.A0c(this.A06.A00, 0, 3);
        this.A06.A07(0);
        A00();
        iv.A0c(this.A06.A00, 0, this.A00);
        this.A06.A07(0);
        A01();
        this.A05.ACm(this.A01, true);
        this.A05.A46(iv);
        this.A05.ACl();
    }
}
