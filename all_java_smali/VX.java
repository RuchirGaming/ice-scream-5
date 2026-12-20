package com.facebook.ads.redexgen.X;

import androidx.core.view.InputDeviceCompat;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class VX implements InterfaceC0537Dk {
    public static String[] A06 = {"kFQyFzcAtW9h", "T9w", "fQaNjl3SJX3d9bVQ", "oZJ95vdSt2TTHBWCj0JXn5a7ndpZ8Bju", "u9yp8kydrxa7", "6VdIrZzllDHdfU7GHzHok5zrzcn9yZKG", "C5", "TRfT7Vv0"};
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final InterfaceC0530Dd A04;
    public final IV A05 = new IV(32);

    public VX(InterfaceC0530Dd interfaceC0530Dd) {
        this.A04 = interfaceC0530Dd;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0537Dk
    public final void A47(IV iv, boolean z) {
        int iA06 = -1;
        if (z) {
            iA06 = iv.A06() + iv.A0E();
        }
        boolean z2 = this.A03;
        if (A06[1].length() == 27) {
            throw new RuntimeException();
        }
        A06[7] = "Nc9T8xtu";
        if (z2) {
            if (!z) {
                return;
            }
            this.A03 = false;
            iv.A0Y(iA06);
            this.A00 = 0;
        }
        while (iv.A04() > 0) {
            int i = this.A00;
            if (i < 3) {
                if (i == 0) {
                    int iA0E = iv.A0E();
                    iv.A0Y(iv.A06() - 1);
                    if (A06[7].length() != 8) {
                        throw new RuntimeException();
                    }
                    A06[2] = "aJNwIS78aN3JetqFlJ8G";
                    if (iA0E == 255) {
                        this.A03 = true;
                        return;
                    }
                }
                int iMin = Math.min(iv.A04(), 3 - this.A00);
                iv.A0c(this.A05.A00, this.A00, iMin);
                this.A00 += iMin;
                if (this.A00 == 3) {
                    this.A05.A0W(3);
                    this.A05.A0Z(1);
                    int iA0E2 = this.A05.A0E();
                    int iA0E3 = this.A05.A0E();
                    this.A02 = (iA0E2 & 128) != 0;
                    this.A01 = (((iA0E2 & 15) << 8) | iA0E3) + 3;
                    if (this.A05.A05() < this.A01) {
                        byte[] bytes = this.A05.A00;
                        this.A05.A0W(Math.min(InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(this.A01, bytes.length * 2)));
                        System.arraycopy(bytes, 0, this.A05.A00, 0, 3);
                    }
                }
            } else {
                int iMin2 = Math.min(iv.A04(), this.A01 - this.A00);
                iv.A0c(this.A05.A00, this.A00, iMin2);
                this.A00 += iMin2;
                int i2 = this.A00;
                int i3 = this.A01;
                if (i2 == i3) {
                    boolean z3 = this.A02;
                    if (A06[7].length() != 8) {
                        throw new RuntimeException();
                    }
                    A06[1] = "WscUDiyP9zB";
                    if (z3) {
                        if (C0664Il.A09(this.A05.A00, 0, this.A01, -1) != 0) {
                            this.A03 = true;
                            return;
                        }
                        IV iv2 = this.A05;
                        int thirdHeaderByte = this.A01 - 4;
                        if (A06[2].length() != 29) {
                            String[] strArr = A06;
                            strArr[3] = "nNiCCranccCPI0NRpeExr6ylwZyZykwG";
                            strArr[5] = "pfAdcnCCuWORkUPhfNuwqkYYK2fT2IOL";
                            iv2.A0W(thirdHeaderByte);
                        } else {
                            A06[2] = "0kjAgxStX";
                            iv2.A0W(thirdHeaderByte);
                        }
                    } else {
                        this.A05.A0W(i3);
                    }
                    this.A04.A46(this.A05);
                    this.A00 = 0;
                } else {
                    continue;
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0537Dk
    public final void A8C(C0660Ih c0660Ih, CR cr, C0536Dj c0536Dj) {
        this.A04.A8C(c0660Ih, cr, c0536Dj);
        this.A03 = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0537Dk
    public final void AE8() {
        this.A03 = true;
    }
}
