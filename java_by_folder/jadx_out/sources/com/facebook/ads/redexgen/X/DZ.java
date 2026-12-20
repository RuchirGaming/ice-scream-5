package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class DZ {
    public static String[] A0I = {"4oBn500ONSa7zUcj69ZejwliI7fNkQe9", "sao3", "S05M", "dUQbnZGK3vs92wXndxl51oc8w6Wzg5UK", "r2dYBwwJ6wCRp20YpqJDniAkemsUTuNE", "fcxFuh", "wirhT", "AIyirGzN48rHG0XGibSi5d9zNx7vdYO1"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final InterfaceC0512Cb A0E;
    public final boolean A0G;
    public final boolean A0H;
    public final SparseArray<IQ> A0D = new SparseArray<>();
    public final SparseArray<IP> A0C = new SparseArray<>();
    public DY A06 = new DY();
    public DY A07 = new DY();
    public byte[] A0B = new byte[128];
    public final IW A0F = new IW(this.A0B, 0, 0);

    public DZ(InterfaceC0512Cb interfaceC0512Cb, boolean z, boolean z2) {
        this.A0E = interfaceC0512Cb;
        this.A0G = z;
        this.A0H = z2;
        A01();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void A00(int i) {
        boolean z = this.A0A;
        this.A0E.AE5(this.A05, z ? 1 : 0, (int) (this.A02 - this.A04), i, null);
    }

    public final void A01() {
        this.A08 = false;
        this.A09 = false;
        this.A07.A02();
    }

    public final void A02(long j, int i) {
        boolean z = false;
        if (this.A01 == 9 || (this.A0H && this.A07.A00(this.A06))) {
            if (this.A09) {
                A00(i + ((int) (j - this.A02)));
            }
            this.A04 = this.A02;
            this.A05 = this.A03;
            this.A0A = false;
            this.A09 = true;
        }
        boolean z2 = this.A0A;
        int i2 = this.A01;
        if (i2 == 5 || (this.A0G && i2 == 1 && this.A07.A05())) {
            z = true;
        }
        this.A0A = z2 | z;
    }

    public final void A03(long j, int i, long j2) {
        this.A01 = i;
        this.A03 = j2;
        this.A02 = j;
        if (!this.A0G || this.A01 != 1) {
            if (!this.A0H) {
                return;
            }
            int i2 = this.A01;
            if (i2 != 5 && i2 != 1 && i2 != 2) {
                return;
            }
        }
        DY dy = this.A06;
        this.A06 = this.A07;
        this.A07 = dy;
        this.A07.A02();
        this.A00 = 0;
        this.A08 = true;
    }

    public final void A04(IP ip) {
        this.A0C.append(ip.A00, ip);
    }

    public final void A05(IQ iq) {
        this.A0D.append(iq.A05, iq);
    }

    public final void A06(byte[] bArr, int readLength, int i) {
        if (!this.A08) {
            return;
        }
        int i2 = i - readLength;
        byte[] bArr2 = this.A0B;
        int length = bArr2.length;
        int i3 = this.A00;
        if (length < i3 + i2) {
            this.A0B = Arrays.copyOf(bArr2, (i3 + i2) * 2);
        }
        System.arraycopy(bArr, readLength, this.A0B, this.A00, i2);
        this.A00 += i2;
        this.A0F.A08(this.A0B, 0, this.A00);
        if (!this.A0F.A0B(8)) {
            return;
        }
        this.A0F.A06();
        int deltaPicOrderCnt1 = this.A0F.A05(2);
        this.A0F.A07(5);
        if (!this.A0F.A09()) {
            return;
        }
        this.A0F.A04();
        if (!this.A0F.A09()) {
            return;
        }
        int iA04 = this.A0F.A04();
        if (!this.A0H) {
            this.A08 = false;
            this.A07.A03(iA04);
            return;
        }
        if (!this.A0F.A09()) {
            return;
        }
        int iA05 = this.A0F.A04();
        String[] strArr = A0I;
        if (strArr[0].charAt(5) != strArr[3].charAt(5)) {
            A0I[6] = "2v7XO";
            int picParameterSetId = this.A0C.indexOfKey(iA05);
            if (picParameterSetId < 0) {
                this.A08 = false;
                return;
            }
            IP ppsData = this.A0C.get(iA05);
            IQ iq = this.A0D.get(ppsData.A01);
            if (iq.A09) {
                if (!this.A0F.A0B(2)) {
                    return;
                } else {
                    this.A0F.A07(2);
                }
            }
            if (!this.A0F.A0B(iq.A01)) {
                return;
            }
            boolean zA0A = false;
            boolean z = false;
            boolean zA0A2 = false;
            int iA06 = this.A0F.A05(iq.A01);
            boolean bottomFieldFlagPresent = iq.A08;
            if (!bottomFieldFlagPresent) {
                boolean bottomFieldFlagPresent2 = this.A0F.A0B(1);
                if (!bottomFieldFlagPresent2) {
                    return;
                }
                zA0A = this.A0F.A0A();
                if (zA0A) {
                    boolean bottomFieldFlagPresent3 = this.A0F.A0B(1);
                    if (!bottomFieldFlagPresent3) {
                        return;
                    }
                    zA0A2 = this.A0F.A0A();
                    z = true;
                } else {
                    String[] strArr2 = A0I;
                    if (strArr2[2].length() == strArr2[1].length()) {
                        A0I[4] = "qwcYbvbtciQlsge07t8jnpQbFFEGYRzL";
                    }
                }
            }
            boolean z2 = this.A01 == 5;
            int iA07 = 0;
            if (z2) {
                if (!this.A0F.A09()) {
                    return;
                }
                IW iw = this.A0F;
                if (A0I[5].length() == 32) {
                    throw new RuntimeException();
                }
                String[] strArr3 = A0I;
                strArr3[0] = "CUn0EGRMZuaxcZmcWt6bm8g2eSLscmSu";
                strArr3[3] = "AO4oaRrhS9J5INJLsqTeqW6rWo7URvM3";
                iA07 = iw.A04();
            }
            int iA08 = 0;
            int iA03 = 0;
            int iA09 = 0;
            int iA010 = 0;
            int picOrderCntLsb = iq.A04;
            if (picOrderCntLsb == 0) {
                IW iw2 = this.A0F;
                int deltaPicOrderCnt2 = iq.A03;
                if (!iw2.A0B(deltaPicOrderCnt2)) {
                    return;
                }
                IW iw3 = this.A0F;
                int i4 = iq.A03;
                int picOrderCntLsb2 = A0I[7].charAt(28);
                if (picOrderCntLsb2 != 108) {
                    A0I[4] = "13MW05H83xonKdXxuFb2nSy24rNhSBqM";
                    iA08 = iw3.A05(i4);
                    if (ppsData.A02 && !zA0A) {
                        if (!this.A0F.A09()) {
                            return;
                        } else {
                            iA03 = this.A0F.A03();
                        }
                    }
                }
            } else {
                int picOrderCntLsb3 = iq.A04;
                if (A0I[7].charAt(28) == 'l') {
                    throw new RuntimeException();
                }
                A0I[7] = "MOrewcskpOrth27AIRJiHCsaXTOPbZzW";
                if (picOrderCntLsb3 == 1 && !iq.A07) {
                    if (!this.A0F.A09()) {
                        return;
                    }
                    iA09 = this.A0F.A03();
                    if (ppsData.A02 && !zA0A) {
                        if (!this.A0F.A09()) {
                            return;
                        } else {
                            iA010 = this.A0F.A03();
                        }
                    }
                }
            }
            this.A07.A04(iq, deltaPicOrderCnt1, iA04, iA06, iA05, zA0A, z, zA0A2, z2, iA07, iA08, iA03, iA09, iA010);
            this.A08 = false;
            return;
        }
        throw new RuntimeException();
    }

    public final boolean A07() {
        return this.A0H;
    }
}
