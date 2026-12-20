package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ms, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0768Ms implements InterfaceC0741Lq<Bundle> {
    public static byte[] A0D;
    public static String[] A0E = {"nkjKj1MvUJoP2SJPYcgbaBjYPy4EsWOF", "UEaFlSlVJfgDxU2HAGuUlGjRHCZL3UC5", "HKOtxcgqDUvcB7Zt0rEFxuoEqCvYEtNO", "rowCAjgGiKT2zEBSq3xmGSL0Kf3UrlyG", "EJAz0i2eNdRPLBpGYGjYpv17GQTuD6uU", "hVbT72qq2pp8XHiEw", "RwROuq5e2nKVw7hJaeybV0hHAIDx5UQQ", "neuOh54FNoDLqHEFUxNtW4G7fWRiy4GW"};
    public int A00;
    public int A01;

    @Nullable
    public String A02;

    @Nullable
    public String A03;
    public boolean A04;
    public final C1230c0 A05;
    public final XT A06;
    public final JT A07;
    public final InterfaceC0829Pd A08;
    public final C0834Pi A09;
    public final Object A0A;
    public final String A0B;

    @Nullable
    public final Map<String, String> A0C;

    public static String A0G(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 48);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0O() {
        A0D = new byte[]{Ascii.VT, Ascii.CR, Ascii.RS, 19, Ascii.EM, Ascii.CAN, -82, -79, -98, -62, -82, -71, -74, -63, -58, -102, -82, -69, -82, -76, -78, -65, -18, 1, -10, -6, -14, -20, -6, 0, -96, -77, -86, -85, -89, -100, -76, -96, -83, -56, -67, -49, -48, -98, -53, -47, -54, -64, -67, -50, -43, -80, -59, -55, -63, -87, -81, -98, -109, -91, -90, -126, -92, -95, -103, -92, -105, -91, -91, -122, -101, -97, -105, 127, -123, -21, -31, -33, -14, -35, -21, -15, -23, -33, -14, -16, -37, -23, -17, Ascii.DC4, Ascii.FF, -33, -37, -45, -43, -56, -45, Ascii.SUB, Ascii.RS, Ascii.CR, 17, 6, 10, 2, Ascii.ESC, 34, -87, -98, -94, -102, 37, Ascii.ESC, Ascii.DLE, -16, -26, -25, 19, 9, 10, -2, Ascii.NAK, -64, -70, -78, 10, 4, Ascii.VT, 5, 3, -8, -4, -12, -18, -4, 2, -64, -63, -87, -82, 0, 1, -23, -4, -3, -8, -9, -8, -30, 5, 6, -4, -74, -73, -83, -95, -72, -21, -35, -30, -40, -29, -21};
    }

    static {
        A0O();
    }

    public C0768Ms(XT xt, JT jt, InterfaceC0829Pd interfaceC0829Pd, List<AnonymousClass27> list, String str, boolean z) {
        this(xt, jt, interfaceC0829Pd, list, str, z, null);
    }

    public C0768Ms(XT xt, JT jt, InterfaceC0829Pd interfaceC0829Pd, List<AnonymousClass27> list, String str, boolean z, @Nullable Bundle bundle) {
        this(xt, jt, interfaceC0829Pd, list, str, z, bundle, null);
    }

    public C0768Ms(XT xt, JT jt, InterfaceC0829Pd interfaceC0829Pd, List<AnonymousClass27> list, String str, boolean z, @Nullable Bundle bundle, @Nullable Map<String, String> map) {
        this.A0A = new Object();
        this.A01 = 0;
        this.A00 = 0;
        this.A02 = null;
        this.A03 = null;
        this.A06 = xt;
        this.A07 = jt;
        this.A08 = interfaceC0829Pd;
        this.A0B = str;
        this.A0C = map;
        this.A04 = z;
        list.add(new N4(this, 0.5d, -1.0d, 2.0d, true));
        list.add(new C0769Mt(this, 1.0E-7d, -1.0d, 0.001d, false));
        if (bundle != null) {
            this.A05 = new C1230c0(interfaceC0829Pd.getView(), list, bundle.getBundle(A0G(6, 16, 29)), xt);
            this.A01 = bundle.getInt(A0G(57, 18, 2));
            this.A00 = bundle.getInt(A0G(39, 18, 44));
        } else {
            this.A05 = new C1230c0(interfaceC0829Pd.getView(), list, xt);
        }
        this.A09 = new C0834Pi(new Handler(), this);
    }

    private final float A0E() {
        return M2.A00(this.A06) * this.A08.getVolume();
    }

    private Map<String, String> A0I(int i) {
        HashMap<String, String> map = new HashMap<>();
        M2.A03(map, this.A08.getVideoStartReason() == EnumC0835Pj.A03, !this.A08.A8O());
        A0R(map);
        A0Q(map);
        A0T(map, i);
        A0S(map);
        A0P(map);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A0J(EnumC0830Pe enumC0830Pe) {
        return A0K(enumC0830Pe, this.A08.getCurrentPositionInMillis());
    }

    private Map<String, String> A0K(EnumC0830Pe enumC0830Pe, int i) {
        Map<String, String> mapA0I = A0I(i);
        mapA0I.put(A0G(0, 6, 122), String.valueOf(enumC0830Pe.A00));
        return mapA0I;
    }

    private void A0M() {
        this.A07.A9H(this.A0B, A0J(EnumC0830Pe.A04));
    }

    private void A0N() {
        this.A07.A9H(this.A0B, A0J(EnumC0830Pe.A0A));
    }

    private void A0P(HashMap<String, String> map) {
        Map<String, String> map2 = this.A0C;
        if (map2 != null) {
            map.putAll(map2);
        }
    }

    private void A0Q(Map<String, String> map) {
        AnonymousClass29 anonymousClass29A03 = this.A05.A03();
        AnonymousClass28 anonymousClass28A00 = anonymousClass29A03.A00();
        map.put(A0G(145, 3, 81), String.valueOf(anonymousClass28A00.A00()));
        map.put(A0G(148, 3, 95), String.valueOf(anonymousClass28A00.A05()));
        map.put(A0G(151, 5, 16), String.valueOf(anonymousClass28A00.A02()));
        map.put(A0G(127, 8, 95), String.valueOf(anonymousClass28A00.A01() * 1000.0d));
        map.put(A0G(82, 7, 76), String.valueOf(anonymousClass28A00.A03() * 1000.0d));
        String str = this.A02;
        if (str != null) {
            map.put(A0G(TsExtractor.TS_STREAM_TYPE_E_AC3, 4, 26), str);
        }
        String str2 = this.A03;
        if (str2 != null) {
            map.put(A0G(139, 6, 90), str2);
        }
        AnonymousClass28 anonymousClass28A01 = anonymousClass29A03.A01();
        map.put(A0G(110, 3, 127), String.valueOf(anonymousClass28A01.A00()));
        map.put(A0G(113, 3, 74), String.valueOf(anonymousClass28A01.A05()));
        map.put(A0G(116, 5, 109), String.valueOf(anonymousClass28A01.A02()));
        map.put(A0G(22, 8, 93), String.valueOf(anonymousClass28A01.A01() * 1000.0d));
        map.put(A0G(75, 7, 78), String.valueOf(anonymousClass28A01.A03() * 1000.0d));
    }

    private void A0R(Map<String, String> map) {
        map.put(A0G(30, 9, 11), String.valueOf(this.A08.A8L()));
        map.put(A0G(93, 4, 51), Long.toString(this.A08.getInitialBufferTime()));
    }

    private void A0S(Map<String, String> map) {
        Rect rect = new Rect();
        this.A08.getGlobalVisibleRect(rect);
        map.put(A0G(97, 2, 122), String.valueOf(rect.top));
        map.put(A0G(91, 2, 63), String.valueOf(rect.left));
        map.put(A0G(89, 2, 116), String.valueOf(this.A08.getMeasuredHeight()));
        map.put(A0G(104, 2, 123), String.valueOf(this.A08.getMeasuredWidth()));
        WindowManager windowManager = (WindowManager) this.A06.getSystemService(A0G(156, 6, 68));
        DisplayMetrics metrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(metrics);
        map.put(A0G(121, 3, 26), String.valueOf(metrics.heightPixels));
        map.put(A0G(124, 3, 100), String.valueOf(metrics.widthPixels));
    }

    private void A0T(Map<String, String> map, int i) {
        map.put(A0G(99, 5, 109), String.valueOf(this.A00 / 1000.0f));
        map.put(A0G(106, 4, 5), String.valueOf(i / 1000.0f));
    }

    public final int A0U() {
        return this.A01;
    }

    public final Bundle A0V() {
        A0e(A0U(), A0U());
        Bundle bundle = new Bundle();
        bundle.putInt(A0G(57, 18, 2), this.A01);
        bundle.putInt(A0G(39, 18, 44), this.A00);
        bundle.putBundle(A0G(6, 16, 29), this.A05.A02());
        return bundle;
    }

    public final void A0W() {
        this.A05.A04();
        this.A07.A9H(this.A0B, A0J(EnumC0830Pe.A05));
    }

    public final void A0X() {
        this.A07.A9H(this.A0B, A0J(EnumC0830Pe.A07));
    }

    public final void A0Y() {
        this.A07.A9H(this.A0B, A0J(EnumC0830Pe.A08));
    }

    public final void A0Z() {
        if (A0E() < 0.05d) {
            synchronized (this.A0A) {
                if (this.A04) {
                    A0M();
                    this.A04 = false;
                }
            }
            return;
        }
        synchronized (this.A0A) {
            if (!this.A04) {
                A0N();
                this.A04 = true;
            }
        }
    }

    public final void A0a() {
        this.A06.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.A09);
    }

    public final void A0b() {
        this.A06.getContentResolver().unregisterContentObserver(this.A09);
    }

    public final void A0c(int i) {
        A0f(i, false, false);
    }

    public final void A0d(int i) {
        A0f(i, true, false);
        this.A00 = 0;
        this.A01 = 0;
        this.A05.A05();
        this.A05.A04();
    }

    public final void A0e(int i, int i2) {
        A0f(i, true, false);
        this.A00 = i2;
        this.A01 = i2;
        this.A05.A05();
        this.A05.A04();
    }

    public final void A0f(int i, boolean z, boolean z2) {
        int i2;
        if (i <= 0.0d || i < (i2 = this.A01)) {
            return;
        }
        if (i > i2) {
            this.A05.A06((i - i2) / 1000.0f, A0E());
            this.A01 = i;
            if (z2 || i - this.A00 >= 5000) {
                JT jt = this.A07;
                String str = this.A0B;
                Map<String, String> mapA0K = A0K(EnumC0830Pe.A09, i);
                if (A0E[5].length() == 0) {
                    throw new RuntimeException();
                }
                String[] strArr = A0E;
                strArr[1] = "IXDsMs8MiMzYVjpFmNZXbOdNx8hS7U1p";
                strArr[6] = "KaqaEYbZ8TBX2kyM8fVmd1OK78kemUif";
                jt.A9H(str, mapA0K);
                this.A00 = this.A01;
                this.A05.A05();
                return;
            }
        }
        if (z) {
            this.A07.A9H(this.A0B, A0K(EnumC0830Pe.A09, i));
        }
    }
}
