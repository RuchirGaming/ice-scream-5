package com.facebook.ads.redexgen.X;

import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0990Vl implements CP {
    public static byte[] A04;
    public static String[] A05 = {"6Yd3MlxO6zs0On0JMF5Pwnois3aNTjpE", "MmQBoaYzrmdPmtEAYQ3R1Y6Mcsh6By7B", "7RUBoC8KCwVWfiCX9SWb", "GS41ND25W7ytYawGpGonJQP9IOOENLXr", "lL4oomLzy5vPLaNFQ0K", "J26", "emQAR3GMgLzBn72fJq6a", "GcSIxJRAUXsHB0u2DOmppTTbOqtsj228"};
    public static final CS A06;
    public static final int A07;
    public boolean A00;
    public final long A01;
    public final Vk A02;
    public final IV A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 120);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{Ascii.ESC, Ascii.SYN, 97};
    }

    static {
        A01();
        A06 = new C0991Vm();
        A07 = C0664Il.A08(A00(0, 3, 42));
    }

    public C0990Vl() {
        this(0L);
    }

    public C0990Vl(long j) {
        this.A01 = j;
        this.A02 = new Vk(true);
        this.A03 = new IV(200);
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void A8A(CR cr) {
        this.A02.A4T(cr, new C0536Dj(0, 1));
        cr.A5A();
        cr.AEA(new WN(C.TIME_UNSET));
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final int ADD(CQ cq, CW cw) throws InterruptedException, IOException {
        int i = cq.read(this.A03.A00, 0, 200);
        if (i == -1) {
            return -1;
        }
        this.A03.A0Y(0);
        this.A03.A0X(i);
        if (!this.A00) {
            this.A02.ACm(this.A01, true);
            this.A00 = true;
        }
        this.A02.A46(this.A03);
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void AE9(long j, long j2) {
        this.A00 = false;
        this.A02.AE8();
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final boolean AEj(CQ cq) throws InterruptedException, IOException {
        IV iv = new IV(10);
        IU iu = new IU(iv.A00);
        int validFramesCount = 0;
        while (true) {
            cq.ACp(iv.A00, 0, 10);
            iv.A0Y(0);
            if (iv.A0G() != A07) {
                break;
            }
            iv.A0Z(3);
            int iA0D = iv.A0D();
            int length = iA0D + 10;
            validFramesCount += length;
            cq.A3J(iA0D);
        }
        cq.ADr();
        cq.A3J(validFramesCount);
        int i = validFramesCount;
        int i2 = 0;
        if (A05[4].length() == 20) {
            throw new RuntimeException();
        }
        A05[1] = "mY90xJHLqPMDpFXgmiZe2UkYD68ZyI7P";
        int i3 = 0;
        while (true) {
            cq.ACp(iv.A00, 0, 2);
            iv.A0Y(0);
            int validFramesSize = iv.A0I();
            if ((65526 & validFramesSize) != 65520) {
                i3 = 0;
                i2 = 0;
                cq.ADr();
                i++;
                if (i - validFramesCount >= 8192) {
                    return false;
                }
                cq.A3J(i);
            } else {
                i3++;
                if (i3 >= 4 && i2 > 188) {
                    return true;
                }
                cq.ACp(iv.A00, 0, 4);
                iu.A07(14);
                int iA04 = iu.A04(13);
                if (iA04 <= 6) {
                    return false;
                }
                int syncBytes = iA04 - 6;
                cq.A3J(syncBytes);
                i2 += iA04;
            }
        }
    }
}
