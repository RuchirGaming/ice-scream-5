package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1324dd {

    @Nullable
    public InterfaceC1327dg A00;

    @Nullable
    public InterfaceC1325de A01;
    public C1312dR A02;
    public final InterfaceC1334dn A03;

    @Nullable
    public final InterfaceC1326df A04;

    public C1324dd(InterfaceC1334dn interfaceC1334dn, @Nullable InterfaceC1326df interfaceC1326df) {
        this.A03 = interfaceC1334dn;
        this.A04 = interfaceC1326df;
    }

    public static C1324dd A00() {
        return new C1324dd(new G5(), null);
    }

    private void A01(AbstractC1328dh abstractC1328dh, InterfaceC1332dl interfaceC1332dl, G3 g3) {
        this.A02 = C1312dR.A00(abstractC1328dh, interfaceC1332dl, g3);
        InterfaceC1327dg interfaceC1327dg = this.A00;
        if (interfaceC1327dg != null) {
            this.A02.A03(interfaceC1327dg);
        }
        InterfaceC1325de interfaceC1325de = this.A01;
        if (interfaceC1325de != null) {
            this.A02.A04(interfaceC1325de);
        }
    }

    public final void A02(View view) {
        this.A02.A01(view);
    }

    public final void A03(View view, C1330dj c1330dj) {
        this.A02.A02(view, c1330dj);
    }

    public final void A04(AbstractC1328dh abstractC1328dh, View view) {
        G4 g4 = new G4(view, this.A03);
        final InterfaceC1326df interfaceC1326df = this.A04;
        A01(abstractC1328dh, g4, new G3(interfaceC1326df) { // from class: com.facebook.ads.redexgen.X.3Z
            public static byte[] A07;
            public static String[] A08 = {"okBgSYhQGmV0QyU32992deBLR6XrdaZQ", ExifInterface.LONGITUDE_EAST, "ZDdZ5rthnspWTI3gzSJHBR7aYCyAxUsq", "EsXM2pc2I6J3hYC1V9OQRTCtALa8wmqB", "DKA0ex9266tXplnV6PUb8C0vdYHWYjG4", "tBgdKBpc94v7LWesC8aTGIaQqZdJYwjy", "iZindrm9v6DBRttH7DMzAa7", "d9237vu9oQoOcpvZwewcjFUDz74P7MIA"};
            public static final String A09;
            public long A00;

            @Nullable
            public InterfaceC1327dg A01;

            @Nullable
            public final InterfaceC1326df A02;
            public final Map<String, C1316dV> A06 = new HashMap();
            public final C1317dW A04 = new C1317dW();
            public final C1317dW A03 = new C1317dW();
            public final List<Rect> A05 = new ArrayList(1);

            public static String A02(int i, int i2, int i3) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
                for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                    bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 91);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A03() {
                A07 = new byte[]{41, Ascii.NAK, Ascii.DC4, Ascii.SO, 93, Ascii.VT, Ascii.DC4, Ascii.CAN, 10, Ascii.CR, Ascii.DC2, Ascii.DC4, 19, 9, 93, Ascii.NAK, Ascii.FS, Ascii.SO, 93, 19, Ascii.DC2, 9, 93, Ascii.US, Ascii.CAN, Ascii.CAN, 19, 93, Ascii.DLE, Ascii.CAN, Ascii.FS, Ascii.SO, 8, Ascii.SI, Ascii.CAN, Ascii.EM, 93, Ascii.DC2, Ascii.SI, 93, Ascii.DC4, Ascii.SO, 93, Ascii.FS, 93, Ascii.SUB, Ascii.SI, Ascii.DC2, 8, Ascii.CR, 93, 10, Ascii.NAK, Ascii.DC4, Ascii.RS, Ascii.NAK, 93, 10, Ascii.DC4, 17, 17, 93, 19, Ascii.CAN, Ascii.VT, Ascii.CAN, Ascii.SI, 93, Ascii.SI, Ascii.CAN, 9, 8, Ascii.SI, 19, 93, Ascii.FS, 93, Ascii.DLE, Ascii.CAN, Ascii.FS, Ascii.SO, 8, Ascii.SI, Ascii.CAN, Ascii.DLE, Ascii.CAN, 19, 9, 93, Ascii.SO, Ascii.DC4, 19, Ascii.RS, Ascii.CAN, 93, Ascii.DC4, 9, 90, Ascii.SO, 93, Ascii.DLE, Ascii.FS, Ascii.EM, Ascii.CAN, 93, 8, Ascii.CR, 93, Ascii.DC2, Ascii.ESC, 93, Ascii.SO, 8, Ascii.US, Ascii.VT, Ascii.DC4, Ascii.CAN, 10, Ascii.SO, 93, 9, Ascii.NAK, Ascii.FS, 9, 93, Ascii.RS, Ascii.DC2, 8, 17, Ascii.EM, 93, Ascii.US, Ascii.CAN, 93, Ascii.DC2, Ascii.ESC, Ascii.ESC, Ascii.SO, Ascii.RS, Ascii.SI, Ascii.CAN, Ascii.CAN, 19, 118, 125, 111, 75, 123, 121, 118, 63, 36, 61, 61, 113, 39, 56, 52, 38, 113, 33, 35, 62, 33, 52, 35, 37, 40, 113, 55, 62, 35, 113, 35, 52, 60, 62, 39, 52, 53, 113, 56, 37, 52, 60, 113, 125, 97, 104, 122, 92, 107, 126, 97, 124, 122};
            }

            static {
                A03();
                A09 = C3Z.class.getSimpleName();
            }

            {
                this.A02 = interfaceC1326df;
            }

            public static Rect A00(@Nullable C1316dV c1316dV) {
                if (c1316dV != null && c1316dV.A02.top != Integer.MIN_VALUE && c1316dV.A02.left != Integer.MIN_VALUE) {
                    Rect rect = c1316dV.A02;
                    String[] strArr = A08;
                    if (strArr[1].length() == strArr[6].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A08;
                    strArr2[1] = TtmlNode.TAG_P;
                    strArr2[6] = "Kr6mbDoiLKwWSgNyXDF2oJW";
                    if (rect.right != Integer.MIN_VALUE && c1316dV.A02.bottom != Integer.MIN_VALUE) {
                        return c1316dV.A02;
                    }
                }
                throw new IllegalStateException(A02(0, 143, 38));
            }

            private C1316dV A01(C1330dj c1330dj, Rect rect, Rect rect2) {
                C1316dV c1316dVA03 = this.A06.get(c1330dj.A03);
                if (this.A04.A06(c1330dj)) {
                    if (c1316dVA03 != null) {
                        c1316dVA03.A01 = EnumC1320dZ.A04;
                    } else {
                        c1316dVA03 = C1316dV.A03(this.A00);
                        this.A06.put(c1330dj.A03, c1316dVA03);
                    }
                }
                c1316dVA03.A02.set(rect2);
                c1316dVA03.A03.add(new Rect(rect));
                return c1316dVA03;
            }

            private void A04(C1317dW c1317dW) {
                for (C1330dj c1330dj : c1317dW.A01()) {
                    C1316dV c1316dV = this.A06.get(c1330dj.A03);
                    if (c1316dV == null) {
                        InterfaceC1326df interfaceC1326df2 = this.A02;
                        String[] strArr = A08;
                        if (strArr[0].charAt(8) == strArr[2].charAt(8)) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A08;
                        strArr2[0] = "dCpYPRypiVOHB4OlkAqBqk8EySqTLE1k";
                        strArr2[2] = "r3sjB169HJX8vOmMpko73ANLsggTEmi2";
                        if (interfaceC1326df2 != null) {
                            String str = A02(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 36, 10) + c1330dj.A03;
                            throw new NullPointerException(A02(186, 10, 85));
                        }
                    } else {
                        c1316dV.A01 = EnumC1320dZ.A03;
                        c1316dV.A03.clear();
                        c1330dj.A03(this);
                    }
                }
            }

            private void A05(C1317dW c1317dW) {
                Iterator it = c1317dW.A00().iterator();
                while (it.hasNext()) {
                    ((C1330dj) it.next()).A03(this);
                }
            }

            @Override // com.facebook.ads.redexgen.X.G3
            public final void A3I(C1330dj c1330dj, Rect rect, Rect rect2) {
                A01(c1330dj, rect, rect2);
                C1330dj c1330dj2 = c1330dj.A00;
                if (c1330dj2 == C1330dj.A06) {
                    return;
                }
                boolean zA06 = this.A03.A06(c1330dj2);
                C1316dV c1316dVA03 = this.A06.get(c1330dj2.A03);
                if (zA06) {
                    if (c1316dVA03 == null) {
                        c1316dVA03 = C1316dV.A03(this.A00);
                        c1316dVA03.A02.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
                        this.A06.put(c1330dj2.A03, c1316dVA03);
                    } else {
                        c1316dVA03.A03.clear();
                        c1316dVA03.A01 = EnumC1320dZ.A04;
                    }
                }
                c1316dVA03.A03.add(new Rect(rect));
            }

            @Override // com.facebook.ads.redexgen.X.G3
            public final void A3o(long j, List<Rect> list) {
                this.A00 = j;
                this.A05.clear();
                Iterator<Rect> it = list.iterator();
                while (it.hasNext()) {
                    this.A05.add(new Rect(it.next()));
                }
                Iterator it2 = this.A04.A01().iterator();
                while (it2.hasNext()) {
                    this.A06.remove(((C1330dj) it2.next()).A03);
                }
                Iterator it3 = this.A03.A01().iterator();
                while (it3.hasNext()) {
                    this.A06.remove(((C1330dj) it3.next()).A03);
                }
                Iterator<C1316dV> it4 = this.A06.values().iterator();
                while (it4.hasNext()) {
                    it4.next().A03.clear();
                }
                this.A04.A04();
                this.A03.A04();
            }

            @Override // com.facebook.ads.redexgen.X.G3
            public final void A5B() {
                A05(this.A04);
                A04(this.A04);
                A05(this.A03);
                A04(this.A03);
                if (this.A01 != null) {
                    new C1315dU(toString(), this, this.A05, this.A04.A00(), this.A03.A00());
                    throw new NullPointerException(A02(143, 7, 67));
                }
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1319dY
            public final void A6f(C1330dj c1330dj, Rect rect) {
                rect.setEmpty();
                Iterator it = this.A06.get(c1330dj.A03).A03.iterator();
                while (it.hasNext()) {
                    rect.union((Rect) it.next());
                }
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1319dY
            public final EnumC1320dZ A7g(C1330dj c1330dj) {
                return this.A06.get(c1330dj.A03).A01;
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1319dY
            public final void A7h(Rect rect) {
                rect.setEmpty();
                Iterator<Rect> it = this.A05.iterator();
                while (it.hasNext()) {
                    rect.union(it.next());
                }
            }

            @Override // com.facebook.ads.redexgen.X.InterfaceC1319dY
            public final float A7i(C1330dj c1330dj) {
                C1316dV c1316dV = this.A06.get(c1330dj.A03);
                if (c1316dV != null) {
                    Rect rectA00 = A00(c1316dV);
                    int iHeight = rectA00.height() * rectA00.width();
                    int i = 0;
                    for (Rect rect : c1316dV.A03) {
                        int totalPossibleArea = rect.height();
                        int totalVisibleArea = rect.width();
                        i += totalPossibleArea * totalVisibleArea;
                    }
                    return i / iHeight;
                }
                return 0.0f;
            }

            @Override // com.facebook.ads.redexgen.X.G3
            public final void AEY(@Nullable InterfaceC1327dg interfaceC1327dg) {
                this.A01 = interfaceC1327dg;
            }
        });
    }
}
