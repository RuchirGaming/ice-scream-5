package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.net.TrafficStats;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7J, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C7J {
    public static AnonymousClass00 A0A;
    public static List<String> A0B;
    public static byte[] A0C;
    public static String[] A0D = {"8gkZjHnxCvZyg7TzwjjGeSdvls9L7Gam", "fcbSC3ja3K2jNylkxCBC51G6bXitMdQ0", "2foOCT", "ocB0m3", "KfMQJM794wt5IuG", "feDb68pnVWWOEqV45c", "KnEa0S3Tnigt4irEXno07XBXpnYxFsFq", "aK1UKkDbG3zR1xh0x3umKxUvmkPLseuR"};
    public static final String A0E;
    public static final Map<String, AnonymousClass06> A0F;
    public long A00;
    public C0678Jb A01;
    public final C7K A03;
    public final C8J A04;
    public final boolean A08;
    public final boolean A09;
    public final Map<String, Bitmap> A07 = Collections.synchronizedMap(new HashMap());
    public final Handler A02 = new Handler(Looper.getMainLooper());
    public final List<Callable<Boolean>> A05 = new ArrayList();
    public final List<Callable<Boolean>> A06 = new ArrayList();

    public static String A08(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A0C = new byte[]{123, 127, -80, -128, -82, 124, 126, -128, 105, 107, 110, 102, 109, -102, 109, -101, 81, -125, 127, 126, 127, 126, -128, 126, -119, -89, -87, -82, -85, 102, -71, -70, -89, -72, -70, -85, -86, 116, -113, -83, -81, -76, -75, -70, -77, 108, -81, -69, -71, -68, -72, -79, -64, -79, 127, -99, -97, -92, -91, -86, -93, 92, -94, -99, -91, -88, -95, -96, 100, -126, -124, -119, -118, -113, -120, 65, -108, -107, -126, -109, -107, -122, -123, 79, 79, 79, -116, -65, -86, -84, -73, -69, -80, -74, -75, 103, -66, -81, -80, -77, -84, 103, -84, -65, -84, -86, -68, -69, -80, -75, -82, 103, -86, -88, -86, -81, -84, 103, -85, -74, -66, -75, -77, -74, -88, -85, -70, 117, -79, -81, -79, -74, -77, -111, -67, -69, -66, -70, -77, -62, -73, -67, -68, -106, -67, -67, -71, 120, 118, 120, 125, 122, 91, 118, 126, -127, -118, -121, 122, 93, -124, -124, -128, -120, -101, -120, -122, -104, -105, -120, -24, -21, -35, -32, -27, -24, -38, -35, -40, -19, -30, -26, -34, -40, -26, -20, -96, -107, -100, -92};
    }

    static {
        A0E();
        A0E = C7J.class.getSimpleName();
        A0F = Collections.synchronizedMap(new HashMap());
    }

    public C7J(C8J c8j) {
        this.A04 = c8j;
        this.A03 = C7K.A06(c8j.A00());
        this.A08 = JD.A1q(c8j);
        this.A09 = JD.A1x(c8j, QJ.A03());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.facebook.ads.redexgen.X.07] */
    public static synchronized AnonymousClass00 A03(XS xs) {
        if (A0A == null) {
            A0A = AnonymousClass01.A00(xs, new Object() { // from class: com.facebook.ads.redexgen.X.07
                public int A00;
                public int A01;
                public boolean A02;
                public boolean A03;
                public boolean A04;

                public final AnonymousClass07 A00(int i) {
                    this.A00 = i;
                    return this;
                }

                public final AnonymousClass07 A01(int i) {
                    this.A01 = i;
                    return this;
                }

                public final AnonymousClass07 A02(boolean z) {
                    this.A02 = z;
                    return this;
                }

                public final AnonymousClass07 A03(boolean z) {
                    this.A03 = z;
                    return this;
                }

                public final AnonymousClass07 A04(boolean z) {
                    this.A04 = z;
                    return this;
                }

                public final AnonymousClass08 A05() {
                    return new AnonymousClass08(this.A00, this.A02, this.A01, this.A03, this.A04);
                }
            }.A00(JD.A04(xs)).A02(xs.A03().A8H()).A01(-1).A03(JD.A0j(xs)).A04(JD.A1w(xs)).A05(), A05(xs));
        }
        return A0A;
    }

    public static AnonymousClass06 A04(C8J c8j, String str) {
        AnonymousClass06 anonymousClass06 = A0F.get(str);
        if (C7M.A06(c8j) && anonymousClass06 != null) {
            return new AnonymousClass06(anonymousClass06);
        }
        return new AnonymousClass06(str);
    }

    public static C0L A05(XS xs) {
        return new XW(xs);
    }

    public static synchronized List<String> A09(C8J c8j) {
        if (A0B == null) {
            A0B = new ArrayList();
            A0H(A0B, c8j);
        }
        return A0B;
    }

    public static AtomicBoolean A0C(ArrayList<Callable<Boolean>> arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator<Callable<Boolean>> it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A0D;
            if (strArr[3].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            A0D[5] = "";
            if (zHasNext) {
                arrayList2.add(MA.A02().submit(it.next()));
            } else {
                AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                try {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Boolean bool = (Boolean) ((Future) it2.next()).get();
                        atomicBoolean.set(atomicBoolean.get() && bool != null && bool.booleanValue());
                    }
                } catch (InterruptedException | ExecutionException e) {
                    Log.e(A0E, A08(86, 42, 61), e);
                    atomicBoolean.set(false);
                }
                return atomicBoolean;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(EnumC0677Ja enumC0677Ja) {
        if (this.A01 == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(A08(174, 12, 111), C0749Ly.A04(this.A00));
        this.A01.A02(enumC0677Ja, map);
    }

    public static void A0H(List<String> list, C8J c8j) {
        A0I(list, C1308dM.A01(c8j));
        A0I(list, C7K.A07(c8j));
    }

    public static void A0I(List<String> list, File file) {
        String path;
        if (file == null || (path = file.getPath()) == null) {
            return;
        }
        String[] strArr = A0D;
        if (strArr[3].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0D;
        strArr2[3] = "Vghlgc";
        strArr2[2] = "qwUey9";
        if (path != A08(0, 0, 127)) {
            list.add(path.toLowerCase(Locale.getDefault()));
        }
    }

    @Nullable
    public final Bitmap A0K(String str) {
        return this.A07.get(str);
    }

    @Nullable
    public final Bitmap A0L(String str, int i, int i2) {
        if (this.A08) {
            AnonymousClass06 anonymousClass06A04 = A04(this.A04, str);
            anonymousClass06A04.A03 = A08(186, 4, 35);
            anonymousClass06A04.A01 = i2;
            anonymousClass06A04.A00 = i;
            return A03(this.A04.A00()).ADm(anonymousClass06A04, true).A00();
        }
        return this.A03.A0E(this.A04, str, i, i2, A08(170, 4, 114));
    }

    @Nullable
    public final File A0M(String str) {
        AnonymousClass06 anonymousClass06A04 = A04(this.A04, str);
        anonymousClass06A04.A03 = A08(186, 4, 35);
        return A03(this.A04.A00()).ADn(anonymousClass06A04);
    }

    @Nullable
    public final File A0N(String str) {
        if (this.A08) {
            return A0M(str);
        }
        return this.A03.A0F(str);
    }

    public final String A0O(String str) {
        if (this.A08) {
            return A0P(str);
        }
        return this.A03.A0G(str);
    }

    public final String A0P(String cachedUrl) {
        AnonymousClass06 anonymousClass06A04 = A04(this.A04, cachedUrl);
        anonymousClass06A04.A03 = A08(186, 4, 35);
        String strADp = A03(this.A04.A00()).ADp(anonymousClass06A04);
        return strADp != null ? strADp : cachedUrl;
    }

    public final String A0Q(String str) {
        if (this.A09) {
            return str;
        }
        return A0P(str);
    }

    public final void A0R() {
        KI.A05(A08(128, 19, 68), A08(38, 16, 66), A08(16, 8, 19));
    }

    public final void A0S() {
        KI.A05(A08(147, 16, 11), A08(54, 14, 50), A08(0, 8, 64));
    }

    public final void A0T() {
        this.A07.clear();
    }

    public final void A0U(@Nullable C7B c7b, C7C c7c) {
        KI.A05(A08(163, 7, 25), A08(68, 18, 23), A08(8, 8, 44));
        this.A00 = System.currentTimeMillis();
        C7M.A02(this.A04, c7c, C7M.A07, A08(24, 14, 60), -1L);
        MA.A03().execute(new XX(this, new ArrayList(this.A05), c7b, c7c, new ArrayList(this.A06)));
        this.A05.clear();
        this.A06.clear();
    }

    public final void A0V(final C7G c7g) {
        Callable<Boolean> callable = new Callable<Boolean>(c7g) { // from class: com.facebook.ads.redexgen.X.7H
            public static byte[] A02;
            public static String[] A03 = {"jwTNBF52XqMGgcVEiQTwvXvSBsl43Bcu", "zl9XISU", "9LwyCiCzMXmNgkxTRjX8XUqiNT4UlidW", "Jar4Zz8ck96tLH67JFbLbWmYESMeU49V", "Yd8bjyjazIom6Oxe2tnjIAJyfdSlHwWG", "VgUZ5KaBAYbzt3oMIew8EQ4BA2c", "hXTgBapwd4emagenALPcDOSBW5zmdf3H", "17k"};
            public final C7G A00;

            public static String A01(int i, int i2, int i3) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
                int i4 = 0;
                while (true) {
                    int length = bArrCopyOfRange.length;
                    if (A03[1].length() == 32) {
                        throw new RuntimeException();
                    }
                    A03[3] = "";
                    if (i4 >= length) {
                        return new String(bArrCopyOfRange);
                    }
                    bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 48);
                    i4++;
                }
            }

            public static void A02() {
                A02 = new byte[]{-20, -16, -28, -22, -24};
            }

            static {
                A02();
            }

            {
                this.A00 = c7g;
            }

            private final Boolean A00() throws Throwable {
                if (C0715Kn.A02(this)) {
                    return null;
                }
                try {
                    TrafficStats.setThreadStatsTag(61453);
                    AnonymousClass06 anonymousClass06 = new AnonymousClass06(this.A00.A07, this.A00.A06, this.A00.A05, A01(0, 5, 83), this.A00.A01, this.A00.A02);
                    anonymousClass06.A01 = this.A00.A04;
                    anonymousClass06.A00 = this.A00.A03;
                    if (C7M.A06(this.A01.A04)) {
                        C7J.A0F.put(this.A00.A07, anonymousClass06);
                    }
                    boolean z = this.A01.A08;
                    boolean zA01 = false;
                    if (A03[3].length() != 5) {
                        A03[4] = "CZcPy1KhLDdCOlGcBT5xxsnRB32IUDMD";
                        if (z) {
                            zA01 = C7J.A03(this.A01.A04.A00()).ADm(anonymousClass06, false).A01();
                        } else if (this.A01.A03.A0D(this.A00) != null) {
                            zA01 = true;
                        }
                        C7O c7o = this.A00.A00;
                        if (c7o != null && c7o.A02()) {
                            int iA00 = c7o.A00();
                            int iA01 = c7o.A01();
                            if (iA00 <= 0 || iA01 <= 0) {
                                if (this.A01.A08) {
                                    A04(this.A00.A07, anonymousClass06);
                                } else {
                                    int i = this.A00.A03;
                                    int width = this.A00.A04;
                                    A03(i, width);
                                }
                            } else if (this.A01.A08) {
                                anonymousClass06.A00 = iA00;
                                anonymousClass06.A01 = iA01;
                                A04(this.A00.A07, anonymousClass06);
                            } else {
                                A03(iA00, iA01);
                            }
                        }
                        return Boolean.valueOf(zA01);
                    }
                    throw new RuntimeException();
                } catch (Throwable th) {
                    C0715Kn.A00(th, this);
                    return null;
                }
            }

            private void A03(int i, int i2) {
                Bitmap bitmapA0E = this.A01.A03.A0E(this.A01.A04, this.A00.A07, i, i2, this.A00.A01);
                if (bitmapA0E == null) {
                    return;
                }
                this.A01.A07.put(this.A00.A07, bitmapA0E);
            }

            private void A04(String str, AnonymousClass06 anonymousClass06) {
                Bitmap bitmapA00 = C7J.A03(this.A01.A04.A00()).ADm(anonymousClass06, true).A00();
                if (bitmapA00 == null) {
                    return;
                }
                this.A01.A07.put(str, bitmapA00);
            }

            @Override // java.util.concurrent.Callable
            public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
                if (C0715Kn.A02(this)) {
                    return null;
                }
                try {
                    return A00();
                } catch (Throwable th) {
                    C0715Kn.A00(th, this);
                    return null;
                }
            }
        };
        if (!c7g.A02) {
            this.A05.add(callable);
        } else {
            this.A06.add(callable);
        }
    }

    public final void A0W(C7G c7g) {
        c7g.A02 = true;
        A0V(c7g);
    }

    public final void A0X(C7I c7i) {
        this.A05.add(new C7F(this, c7i));
    }

    public final void A0Y(C7I c7i) {
        c7i.A05 = true;
        this.A06.add(new C7F(this, c7i));
    }

    public final void A0Z(C7I c7i) {
        c7i.A05 = true;
        if (this.A09) {
            this.A06.add(new C7E(this, c7i));
        } else {
            this.A06.add(new C7F(this, c7i));
        }
    }

    public final void A0a(C7I c7i) {
        if (this.A09) {
            this.A05.add(new C7E(this, c7i));
        } else {
            this.A05.add(new C7F(this, c7i));
        }
    }

    public final void A0b(C0678Jb c0678Jb) {
        this.A01 = c0678Jb;
    }
}
