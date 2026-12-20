package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class C1321da {
    public static byte[] A0C;
    public static String[] A0D = {"YcCIPLCDTe1wGTKdO7xqYhpFwQzvmXtt", "FfIdHaSVTal814YVh5tJNVr21T0wsSAo", "HLDls6wic6LzndIKtUvgWnGJ4QMP07cO", "ccYpD8PuArRKO9YkPTuVfhIh5pDN1br2", "LFFD576NBTVByEN649EglQB81U0zBBuc", "sO5gz1O188I9hNkbLLxzl8j4JWiDgVKK", "Hord6YvHX1lmSPmhXyMRW660HCYjcXOm", "5HbQDpK1pfSpB47EOovGOWVGJlrw1BSl"};

    @Nullable
    public InterfaceC1325de A00;
    public boolean A01;
    public final Rect A02;
    public final Rect A03;
    public final Handler A04;
    public final InterfaceC0891Rn A05;
    public final InterfaceC1332dl A06;
    public final C1323dc A07;
    public final G3 A08;
    public final Runnable A09;
    public final List<Rect> A0A;
    public final List<View> A0B;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 73);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0C = new byte[]{-4, -5, -32, -16, -18, -5, -46, -5, -15};
    }

    static {
        A04();
    }

    public C1321da(InterfaceC1332dl interfaceC1332dl, InterfaceC0891Rn interfaceC0891Rn, G3 g3, C1323dc c1323dc, Handler handler) {
        this(interfaceC1332dl, interfaceC0891Rn, g3, c1323dc, handler, 100);
    }

    public C1321da(InterfaceC1332dl interfaceC1332dl, InterfaceC0891Rn interfaceC0891Rn, G3 g3, C1323dc c1323dc, Handler handler, int i) {
        this.A03 = new Rect();
        this.A02 = new Rect();
        this.A0B = new ArrayList();
        this.A0A = new ArrayList();
        this.A01 = false;
        this.A06 = interfaceC1332dl;
        this.A05 = interfaceC0891Rn;
        this.A08 = g3;
        this.A07 = c1323dc;
        this.A04 = handler;
        this.A09 = new RunnableC1322db(this, i);
    }

    private void A05(long j) {
        if (this.A0B.isEmpty()) {
            this.A06.A7j(this.A0A);
            this.A08.A3o(j, this.A0A);
            this.A08.A5B();
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06(long j) {
        this.A06.A7j(this.A0A);
        this.A08.A3o(j, this.A0A);
        if (this.A0B.isEmpty()) {
            this.A07.A03(this.A0B);
            for (View view : this.A0B) {
                C1330dj c1330djA00 = this.A07.A00(view);
                for (Rect rect : this.A0A) {
                    Rect rect2 = this.A03;
                    Rect containerRect = this.A02;
                    if (C1314dT.A00(view, rect2, containerRect, rect) && c1330djA00 != C1330dj.A06) {
                        G3 g3 = this.A08;
                        Rect rect3 = this.A03;
                        Rect rect4 = this.A02;
                        if (A0D[0].charAt(21) != 'h') {
                            throw new RuntimeException();
                        }
                        A0D[6] = "BhrT0c14O8Thrmtg3HRzOfRcpCyh5HNl";
                        g3.A3I(c1330djA00, rect3, rect4);
                    }
                }
            }
            this.A08.A5B();
            if (this.A00 != null) {
                throw new NullPointerException(A03(0, 9, 68));
            }
            this.A0B.clear();
            String[] strArr = A0D;
            if (strArr[1].charAt(9) != strArr[3].charAt(9)) {
                String[] strArr2 = A0D;
                strArr2[1] = "lmQ3TWUKEycrXTOUs6diKoA3HcDn9Pdd";
                strArr2[3] = "T2sieqBmgvCwHjMtYcExspPM2F3LyLlD";
                return;
            }
            throw new RuntimeException();
        }
        throw new IllegalStateException();
    }

    public final void A09() {
        if (this.A01) {
            this.A04.removeCallbacks(this.A09);
            A05(this.A05.A9Y());
        }
        this.A01 = false;
    }

    public final void A0A() {
        if (!this.A01) {
            this.A01 = true;
            this.A04.post(this.A09);
        }
    }

    public final void A0B(@Nullable InterfaceC1327dg interfaceC1327dg) {
        this.A08.AEY(interfaceC1327dg);
    }

    public final void A0C(@Nullable InterfaceC1325de interfaceC1325de) {
        this.A00 = interfaceC1325de;
    }
}
