package com.facebook.ads.redexgen.X;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class F6 extends AbstractC1252cS {
    public static byte[] A00;
    public static String[] A01 = {"d7tLiGkqyLa7cKOkED7RtvmpIXZH8d0b", "LmA4T64r6T9e", "1EBtOKlPck0twYp3ElEJQmg3d", "uhXcdOUibAChEZNBNQuPqKRIQ2", "Z", "LV0o53GlcsqgEYK9Pr4EwymnJShooL9b", "NLZosIPt4DzrQXhRsvqwWEHVFOTX5bDJ", "MQasnwh7q"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{77, 72, Ascii.FF, 69, 95, Ascii.FF, 66, 67, 88, Ascii.FF, 94, 73, 77, 72, 85, Ascii.FF, 67, 94, Ascii.FF, 77, SignedBytes.MAX_POWER_OF_TWO, 94, 73, 77, 72, 85, Ascii.FF, 72, 69, 95, 92, SignedBytes.MAX_POWER_OF_TWO, 77, 85, 73, 72, 56, 57, 48, 61, 37};
    }

    static {
        A03();
    }

    public F6(XT xt, C02521o c02521o) {
        super(xt, c02521o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A01(long j) {
        HashMap map = new HashMap();
        map.put(A00(36, 5, 104), String.valueOf(System.currentTimeMillis() - j));
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05(List<String> list, Map<String, String> map) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A01;
            if (strArr[2].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            A01[0] = "jDIZMq7wlAdnEmkEGDRuOyHBIh8qxobs";
            if (zHasNext) {
                new AsyncTaskC0877Qz(this.A0B, map).execute(it.next());
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1252cS
    public final void A0J() {
        C1284cy c1284cy = (C1284cy) this.A01;
        if (c1284cy.A0h()) {
            this.A06.A0B(c1284cy);
            return;
        }
        throw new IllegalStateException(A00(0, 36, 24));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1252cS
    public final void A0L(InterfaceC02250n interfaceC02250n, AnonymousClass94 anonymousClass94, AnonymousClass92 anonymousClass92, C02531p c02531p) {
        C1284cy c1284cy = (C1284cy) interfaceC02250n;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1249cP c1249cP = new C1249cP(this, c02531p, c1284cy, jCurrentTimeMillis, anonymousClass92);
        A0C().postDelayed(c1249cP, anonymousClass94.A05().A05());
        c1284cy.A0Z(this.A0B, new C1248cO(this, c1249cP, jCurrentTimeMillis, anonymousClass92), this.A08, c02531p, C0939Tj.A0I());
    }
}
