package com.facebook.ads.redexgen.X;

import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class F4 extends AbstractC1252cS {
    public static byte[] A00;
    public static String[] A01 = {"QPajxPBXawZguZvIACdyFqOYUKJhGG1P", "5fhxQ1wmDDZwcYW6vVZtBFGAbpCppeaF", "0C8PIOmzvjBgpmOh8JUWA", "4kKOVZ4CcWBKVljagfvAN2XyBryastSO", "Oy7EzKzQwTS7e9udIDBq4FtqglrDvqBF", "BZaaKRqUw", "6zOS7wuF6dlGz7u6SsHniaRnv53e8kon", "jwUp8OtoUlvjJY1bP74aKb8UsU7a0Ko9"};

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[7].charAt(30) != strArr[6].charAt(30)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[1] = "Dg0tZg7IxBj4D2AEunqK4FRxjbaI0pzK";
            strArr2[4] = "5sVR5Q40j80Tm4EH72ZLdFDAQDj0jOHn";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 112);
            i4++;
        }
    }

    public static void A02() {
        A00 = new byte[]{-11, -13, 0, -78, 1, 0, -2, Ascii.VT, -78, 5, -9, 6, -78, 1, 0, -78, 4, -9, 9, -13, 4, -10, -9, -10, -78, 8, -5, -10, -9, 1, -78, -13, -10, 5, -15, -14, -93, -28, -25, -28, -13, -9, -24, -11, -93, -11, -24, -28, -25, -4, -93, -9, -14, -93, -10, -24, -9, -93, -11, -24, -6, -28, -11, -25, -93, -14, -15};
    }

    static {
        A02();
    }

    public F4(XT xt, C02521o c02521o) {
        super(xt, c02521o);
    }

    private AnonymousClass12 A00(Runnable runnable) {
        return new C1244cK(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1252cS
    public final void A0J() {
        AbstractC1274co abstractC1274co = (AbstractC1274co) this.A01;
        abstractC1274co.A00(this.A07.A00);
        abstractC1274co.A0F();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1252cS
    public final void A0L(InterfaceC02250n interfaceC02250n, AnonymousClass94 anonymousClass94, AnonymousClass92 anonymousClass92, C02531p c02531p) {
        FB fb = (FB) interfaceC02250n;
        Runnable rewardedVideoTimeout = new C1245cL(this, c02531p, fb);
        if (JD.A1f(this.A0B)) {
            A0C().postDelayed(rewardedVideoTimeout, anonymousClass94.A05().A05());
        }
        XT xt = this.A0B;
        AnonymousClass12 anonymousClass12A00 = A00(rewardedVideoTimeout);
        boolean z = this.A07.A05;
        String str = this.A07.A03;
        C02521o c02521o = this.A07;
        String[] strArr = A01;
        if (strArr[3].charAt(31) == strArr[0].charAt(31)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[3] = "qv162d7nxdmOCgZ5HSNnY6lM4lD0tO4m";
        strArr2[0] = "JwvltbAvbK0MQjlZGmmyrgC4vpl52SAH";
        fb.A0G(xt, anonymousClass12A00, c02531p, z, str, c02521o.A04);
    }

    public final AnonymousClass16 A0T() {
        return ((AbstractC1274co) this.A01).A0E();
    }

    public final void A0U(RewardData rewardData) {
        if (this.A01 != null) {
            if (this.A01.A75() == AdPlacementType.REWARDED_VIDEO) {
                ((AbstractC1274co) this.A01).A01(rewardData);
                return;
            }
            throw new IllegalStateException(A01(0, 34, 34));
        }
        throw new IllegalStateException(A01(34, 33, 19));
    }
}
