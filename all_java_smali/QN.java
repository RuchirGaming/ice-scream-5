package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.internal.exoplayer2.offline.DownloadAction;
import com.google.common.base.Ascii;
import java.io.File;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class QN {
    public static QN A09;
    public static byte[] A0A;
    public static String[] A0B = {"688Ud0WFcmtoZguZNYMQvcz7Ljs", "nPELSPwzrl0V6IBXdfGSyJY", "V1hbmPEna1XhhewDQ0tbDQdr9h5aChAO", "TQqT5oCJg2dLoA7GlYM3aQ", "u27pUDvoszRTHHiSsQOFNRfLPBfceTs8", "ATiE4qOK4Q4Yex0MbemwEb7mKStAZOqp", "bMYeiabzwxfEm1FBemkFwtc", "vCUl1zlXyex2u5GmhzPd2ypZUlS"};
    public static final DownloadAction.Deserializer[] A0C;
    public C0566En A00;

    @Nullable
    public InterfaceC0643Hq A01;
    public File A02;
    public boolean A03;
    public final Context A04;
    public final Handler A05 = new Handler(Looper.getMainLooper());
    public final SparseArray<QL> A06 = new SparseArray<>();
    public final Runnable A08 = new QK(this);
    public final InterfaceC0559Eg A07 = new C0637Hk(this);

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 103);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A0A = new byte[]{-103, -69, -14, -19, -34, -20, -77, -103, -69, -3, Ascii.DC4, Ascii.SI, 0, Ascii.SO, -69, -24, 19, Ascii.ESC, Ascii.DC2, Ascii.DLE, 19, 5, 8, 9, 8, -46, -60, -9, Ascii.CAN, 5, Ascii.CAN, 9, -34, -60, Ascii.ESC, 72, 72, 69, 72, 4, -10, 41, 74, 55, 74, 59, Ascii.DLE, -10, -44, -31, -13, -21, 33, 36, 46, 55, -19, 33, 35, 52, 41, 47, 46, 51, -40, -37, -27, -18, -92, -37, -26, -18, -27, -29, -26, -40, -37, -22, 33, 36, 51};
    }

    static {
        A0B();
        A0C = new DownloadAction.Deserializer[]{VC.A03};
    }

    @VisibleForTesting
    public QN(Context context, @Nullable C0566En c0566En) {
        this.A04 = context;
        if (c0566En != null) {
            this.A00 = c0566En;
            c0566En.A0Q(this.A07);
        }
        A01().A0P();
    }

    private synchronized C0566En A01() {
        if (this.A00 == null) {
            this.A00 = new C0566En(new C0571Es(A03(), A02()), 10, 5, new File(A06(), A07(52, 12, 89)), A0C);
            this.A00.A0Q(this.A07);
        }
        return this.A00;
    }

    private UX A02() {
        return new C2G(A07(78, 3, 89), null);
    }

    private final synchronized InterfaceC0643Hq A03() {
        InterfaceC0643Hq interfaceC0643Hq;
        if (this.A01 == null) {
            this.A01 = new UJ(new File(A06(), A07(64, 14, 16)), new B2(JD.A0N(this.A04)));
        }
        interfaceC0643Hq = this.A01;
        String[] strArr = A0B;
        if (strArr[6].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A0B[5] = "O4H7XzH8kHHYhvbNpS10DOnxTEfi7R6X";
        return interfaceC0643Hq;
    }

    public static UM A04(C0959Ud c0959Ud, InterfaceC0643Hq interfaceC0643Hq) {
        return new UM(interfaceC0643Hq, c0959Ud, new UZ(), null, 2, null);
    }

    public static synchronized QN A05(Context context) {
        if (A09 == null) {
            A09 = new QN(context.getApplicationContext(), null);
        }
        return A09;
    }

    private File A06() {
        if (this.A02 == null) {
            this.A02 = this.A04.getCacheDir();
        }
        return this.A02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08() {
        for (C0565Em c0565Em : A01().A0S()) {
            int state = c0565Em.A02;
            QL ql = this.A06.get(state);
            if (ql != null) {
                int i = c0565Em.A01;
                if (i == 2 || c0565Em.A03 > ql.A00) {
                    String str = A07(15, 19, 61) + i + A07(0, 8, 18) + c0565Em.A03;
                    ql.A01.AAM();
                    this.A06.remove(state);
                } else if (i == 4 || i == 3) {
                    String str2 = A07(34, 14, 111) + i;
                    ql.A01.AAV();
                    this.A06.remove(state);
                }
            }
            String str3 = A07(48, 4, 25) + state + A07(8, 7, 52) + c0565Em.A03;
        }
    }

    private void A09() {
        if (!this.A03) {
            this.A03 = true;
            this.A05.post(this.A08);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A() {
        this.A05.removeCallbacks(this.A08);
        this.A03 = false;
    }

    public final HQ A0E(Context context) {
        return A04(new C0959Ud(context, (InterfaceC0639Hm<? super HR>) null, A02()), A03());
    }

    public final void A0F(Uri uri, QM qm, long j) {
        this.A06.put(A01().A0O(new VC(uri, false, null, null)), new QL(qm, j, null));
        A09();
    }
}
