package com.facebook.ads.redexgen.X;

import android.net.TrafficStats;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0618Gr implements InterfaceC0857Qf {
    public static byte[] A07;
    public static String[] A08 = {"Z3ZBH3trhaxMswGoeO0i3WMhBsCqcWgs", "P814sFImmOC", "INcscN3Z5kcfIuBeknVxelrdNm8ANoXs", "RvJjsajerkLdUat3TDI8NPR3DDSWtO", "ZLSXhw", "wxtWSqUF9a7Aw2d1StIocmcoa4QX", "58xAXbC3p", "Zj1UZNXOzFX"};
    public static final String A09;
    public InterfaceC04208l A00;
    public Executor A01;
    public boolean A02;
    public C0862Qk A03;
    public final InterfaceC0872Qu A06;
    public final InterfaceC0867Qp A05 = new HU();
    public InterfaceC0873Qv A04 = new C0617Gq();

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 93);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{Ascii.DLE, Ascii.DC2, 55, 58, 95, 55, 53, 74, 71, Ascii.SO, 74, 72, Ascii.SI, 76, 90, 93, 67, Ascii.SI, Ascii.SO, 71, 93, Ascii.SO, SignedBytes.MAX_POWER_OF_TWO, 65, 90, Ascii.SO, 79, Ascii.SO, 88, 79, 66, 71, 74, Ascii.SO, 123, 124, 98, Ascii.SO, 65, 72, Ascii.SO, 94, 102, 106, 9, Ascii.RS, 106, 119, 106, Ascii.FS, Ascii.DLE, 98, 100, Ascii.DLE, Ascii.CR, Ascii.DLE, 55, 59, 111, 105, 98, 114, 117, 124, 59, 81, 17, 59, 50, 63, 46, 45, 59, 58, 94, 42, 55, 51, 59, 94, 67, 94, 1, 35, 50, 50, 47, 40, 33, 102, 50, 46, 35, 102, 46, 50, 50, 54, 102, 52, 35, 53, 54, 41, 40, 53, 35, 102, 50, 47, 43, 35, 34, 102, 41, 51, 50, 61, 60, 46, 69, 80, Ascii.SYN, 7, 7, Ascii.ESC, Ascii.RS, Ascii.DC4, Ascii.SYN, 3, Ascii.RS, Ascii.CAN, Ascii.EM, 88, Ascii.SI, 90, 0, 0, 0, 90, 17, Ascii.CAN, 5, Ascii.SUB, 90, 2, 5, Ascii.ESC, Ascii.DC2, Ascii.EM, Ascii.DC4, Ascii.CAN, 19, Ascii.DC2, 19, 76, Ascii.DC4, Ascii.US, Ascii.SYN, 5, 4, Ascii.DC2, 3, 74, 34, 35, 49, 90, 79, 120, 110, 105, 119, 59, 54, 112, 59, 54, 114, 36, 56, 56, 60, 98, 60, 62, 35, 52, 53, 4, 35, 63, 56, Ascii.CAN, 4, 4, 0, 94, 0, 2, Ascii.US, 8, 9, 32, Ascii.US, 2, 4, 121, 114, 99, 96, 120, 101, 124};
    }

    static {
        A0A();
        A09 = InterfaceC0857Qf.class.getSimpleName();
    }

    public C0618Gr(C0862Qk c0862Qk, InterfaceC04208l interfaceC04208l, Executor executor) {
        A0B();
        this.A03 = c0862Qk;
        this.A06 = new HT() { // from class: com.facebook.ads.redexgen.X.4F
        };
        this.A01 = executor;
        this.A00 = interfaceC04208l;
    }

    private final int A00(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        OutputStream outputStreamACk = null;
        try {
            outputStreamACk = this.A06.ACk(httpURLConnection);
            if (outputStreamACk != null) {
                this.A06.AFX(outputStreamACk, bArr);
            }
            return httpURLConnection.getResponseCode();
        } finally {
            if (outputStreamACk != null) {
                try {
                    outputStreamACk.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0055  */
    private final InterfaceC0856Qe A01(AbstractC0869Qr abstractC0869Qr) throws C0870Qs {
        C0870Qs c0870Qs;
        boolean pinKeys;
        InterfaceC0856Qe c0619Gs;
        String strA07 = A07(207, 7, 74);
        HttpURLConnection httpURLConnection = null;
        InterfaceC0856Qe interfaceC0856QeA05 = null;
        boolean z = false;
        try {
            try {
                this.A02 = false;
                boolean isE2E = LJ.A04();
                HttpURLConnection httpURLConnectionA08 = A08(abstractC0869Qr.A05(), isE2E ? A09() : Proxy.NO_PROXY);
                A0H(httpURLConnectionA08, abstractC0869Qr);
                A0G(httpURLConnectionA08, abstractC0869Qr);
                boolean isE2E2 = this.A04.A8R();
                if (isE2E2) {
                    this.A04.A95(httpURLConnectionA08, abstractC0869Qr.A06());
                }
                httpURLConnectionA08.connect();
                this.A02 = true;
                Set<String> setA01 = this.A03.A01();
                Set<String> setA02 = this.A03.A02();
                if (setA01 != null) {
                    boolean isE2E3 = setA01.isEmpty();
                    if (isE2E3) {
                        pinKeys = false;
                    } else {
                        pinKeys = true;
                    }
                } else {
                    pinKeys = false;
                }
                if (setA02 != null) {
                    boolean pinCerts = setA02.isEmpty();
                    if (!pinCerts) {
                        z = true;
                    }
                }
                boolean pinCerts2 = httpURLConnectionA08 instanceof HttpsURLConnection;
                if (pinCerts2 && (pinKeys || z)) {
                    try {
                        C0874Qw.A03((HttpsURLConnection) httpURLConnectionA08, setA01, setA02);
                    } catch (CertificateException e) {
                        this.A00.A98(strA07, C04218m.A1n, new C04228n(e));
                    } catch (Exception e2) {
                        this.A00.A98(strA07, C04218m.A1m, new C04228n(e2));
                    }
                }
                boolean pinCerts3 = httpURLConnectionA08.getDoOutput();
                if (pinCerts3 && abstractC0869Qr.A06() != null) {
                    A00(httpURLConnectionA08, abstractC0869Qr.A06());
                }
                boolean pinCerts4 = httpURLConnectionA08.getDoInput();
                if (pinCerts4) {
                    c0619Gs = A06(httpURLConnectionA08);
                } else {
                    c0619Gs = new C0619Gs(httpURLConnectionA08, null);
                }
                if (this.A04.A8R()) {
                    this.A04.A96(c0619Gs);
                }
                httpURLConnectionA08.disconnect();
                return c0619Gs;
            } catch (Throwable th) {
                if (this.A04.A8R()) {
                    this.A04.A96(interfaceC0856QeA05);
                }
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Exception ee) {
            try {
                try {
                    interfaceC0856QeA05 = A05(null);
                    if (interfaceC0856QeA05 == null || interfaceC0856QeA05.A7U() <= 0) {
                        c0870Qs = new C0870Qs(ee, interfaceC0856QeA05);
                        throw c0870Qs;
                    }
                    if (this.A04.A8R()) {
                        this.A04.A96(interfaceC0856QeA05);
                    }
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    return interfaceC0856QeA05;
                } catch (Throwable unused) {
                    if (interfaceC0856QeA05 != null && interfaceC0856QeA05.A7U() > 0) {
                        boolean pinCerts5 = this.A04.A8R();
                        if (pinCerts5) {
                            this.A04.A96(interfaceC0856QeA05);
                        }
                        if (0 != 0) {
                            httpURLConnection.disconnect();
                        }
                        return interfaceC0856QeA05;
                    }
                    throw new C0870Qs(ee, interfaceC0856QeA05);
                }
            } catch (Exception unused2) {
                ee.printStackTrace();
                if (interfaceC0856QeA05 != null && interfaceC0856QeA05.A7U() > 0) {
                    boolean pinCerts6 = this.A04.A8R();
                    if (pinCerts6) {
                        this.A04.A96(interfaceC0856QeA05);
                    }
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    return interfaceC0856QeA05;
                }
                c0870Qs = new C0870Qs(ee, interfaceC0856QeA05);
            }
        }
    }

    @Nullable
    private final InterfaceC0856Qe A02(AbstractC0869Qr abstractC0869Qr) {
        if (this.A03.A04()) {
            A0C(abstractC0869Qr);
        }
        InterfaceC0856Qe interfaceC0856QeA01 = null;
        try {
            interfaceC0856QeA01 = A01(abstractC0869Qr);
            return interfaceC0856QeA01;
        } catch (C0870Qs e) {
            this.A06.AAY(e);
            return interfaceC0856QeA01;
        } catch (Exception e2) {
            this.A06.AAY(new C0870Qs(e2, interfaceC0856QeA01));
            return interfaceC0856QeA01;
        }
    }

    @Nullable
    private final InterfaceC0856Qe A03(String str, C0871Qt c0871Qt, C0865Qn c0865Qn) {
        return A02(new H7(str, c0871Qt, c0865Qn));
    }

    @Nullable
    private final InterfaceC0856Qe A04(String str, String str2, byte[] bArr, C0865Qn c0865Qn) {
        return A02(new H2(str, null, str2, bArr, c0865Qn));
    }

    private final InterfaceC0856Qe A05(HttpURLConnection httpURLConnection) throws Exception {
        InputStream errorStream = null;
        byte[] bArrADK = null;
        try {
            errorStream = httpURLConnection.getErrorStream();
            if (errorStream != null) {
                bArrADK = this.A06.ADK(errorStream);
            }
            return new C0619Gs(httpURLConnection, bArrADK);
        } finally {
            if (errorStream != null) {
                try {
                    errorStream.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    private final InterfaceC0856Qe A06(HttpURLConnection httpURLConnection) throws Exception {
        InputStream inputStreamACj = null;
        byte[] bArrADK = null;
        try {
            inputStreamACj = this.A06.ACj(httpURLConnection);
            if (inputStreamACj != null) {
                bArrADK = this.A06.ADK(inputStreamACj);
            }
            return new C0619Gs(httpURLConnection, bArrADK);
        } finally {
            if (inputStreamACj != null) {
                try {
                    inputStreamACj.close();
                } catch (Exception unused) {
                }
            }
        }
    }

    private final HttpURLConnection A08(String str, Proxy proxy) throws IOException {
        try {
            new URL(str);
            TrafficStats.setThreadStatsTag(61453);
            return this.A06.ACi(str, proxy);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(str + A07(18, 19, 115), e);
        }
    }

    public static Proxy A09() {
        Proxy proxy = Proxy.NO_PROXY;
        String property = System.getProperty(A07(179, 14, 17));
        String property2 = System.getProperty(A07(193, 14, 45));
        int i = -1;
        if (property2 != null) {
            try {
                i = Integer.parseInt(property2);
            } catch (NumberFormatException unused) {
                return proxy;
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(property);
        String[] strArr = A08;
        String portStr = strArr[0];
        String proxyAddress = strArr[2];
        if (portStr.charAt(28) == proxyAddress.charAt(28)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[3] = "UW2PAxLqNCWQ7bdKo0A7Pw4nSyNkIv";
        strArr2[6] = "26yRDH09B";
        if (!zIsEmpty && i > 0 && i <= 65535) {
            return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(property, i));
        }
        return proxy;
    }

    public static synchronized void A0B() {
        if (CookieHandler.getDefault() == null) {
            CookieHandler.setDefault(new CookieManager());
        }
    }

    private void A0C(AbstractC0869Qr abstractC0869Qr) {
        StringBuilder sb = new StringBuilder(A07(169, 10, 70));
        boolean zEquals = abstractC0869Qr.A03().equals(EnumC0868Qq.A06);
        String strA07 = A07(41, 1, 33);
        if (zEquals && abstractC0869Qr.A06() != null) {
            sb.append(A07(7, 5, 55));
            sb.append(new String(abstractC0869Qr.A06(), Charset.forName(A07(117, 5, 53))));
            sb.append(strA07);
        }
        Map<String, String> mapA06 = abstractC0869Qr.A02().A06();
        String[] strArr = A08;
        if (strArr[1].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[3] = "s0c02ga9sXqOOqZgqzjFkG4II3gfLx";
        strArr2[6] = "iECV1gT3x";
        for (Map.Entry<String, String> entry : mapA06.entrySet()) {
            sb.append(A07(2, 5, 74));
            sb.append(entry.getKey());
            sb.append(A07(66, 1, 118));
            sb.append(entry.getValue());
            sb.append(strA07);
        }
        sb.append(A07(0, 2, 109));
        sb.append(abstractC0869Qr.A05());
        sb.append(strA07);
        String string = sb.toString();
        A0E(string, 1, (string.length() / 4000) + 1);
    }

    private void A0D(AbstractC0869Qr abstractC0869Qr, InterfaceC0858Qg interfaceC0858Qg) {
        this.A05.A5h(this, interfaceC0858Qg, this.A01).A5E(abstractC0869Qr);
        if (this.A03.A04()) {
            A0C(abstractC0869Qr);
        }
    }

    private void A0E(String str, int i, int i2) {
        String str2 = A09 + A07(12, 6, 114) + i + A07(65, 1, 35) + i2;
        if (str.length() > 4000) {
            str.substring(0, 4000);
            A0E(str.substring(4000), i + 1, i2);
        }
    }

    private void A0F(String str, String str2, byte[] bArr, InterfaceC0858Qg interfaceC0858Qg, C0865Qn c0865Qn) {
        A0D(new H2(str, null, str2, bArr, c0865Qn), interfaceC0858Qg);
    }

    private void A0G(HttpURLConnection httpURLConnection, AbstractC0869Qr abstractC0869Qr) {
        Map<String, String> mapA06 = abstractC0869Qr.A02().A06();
        InterfaceC0855Qd interfaceC0855QdA05 = abstractC0869Qr.A02().A05();
        for (String str : mapA06.keySet()) {
            String name = mapA06.get(str);
            httpURLConnection.setRequestProperty(str, name);
        }
        if (interfaceC0855QdA05 != null) {
            Map<String, String> mapA5T = interfaceC0855QdA05.A5T(this.A03.A03());
            for (String str2 : mapA5T.keySet()) {
                String value = mapA5T.get(str2);
                httpURLConnection.setRequestProperty(str2, value);
            }
        }
    }

    private final void A0H(HttpURLConnection httpURLConnection, AbstractC0869Qr abstractC0869Qr) throws IOException {
        C0865Qn c0865QnA02 = abstractC0869Qr.A02();
        httpURLConnection.setConnectTimeout(c0865QnA02.A00());
        httpURLConnection.setReadTimeout(c0865QnA02.A02());
        this.A06.AD0(httpURLConnection, abstractC0869Qr.A03(), abstractC0869Qr.A04());
    }

    private final boolean A0I(Throwable th, long j, AbstractC0869Qr abstractC0869Qr) {
        C0865Qn c0865QnA02 = abstractC0869Qr.A02();
        long jCurrentTimeMillis = (System.currentTimeMillis() - j) + 10;
        if (this.A04.A8R()) {
            this.A04.A8h(A07(67, 15, 35) + jCurrentTimeMillis + A07(42, 7, 23) + c0865QnA02.A00() + A07(49, 7, 109) + c0865QnA02.A02());
        }
        if (this.A02) {
            return jCurrentTimeMillis >= ((long) c0865QnA02.A02());
        }
        long jA00 = c0865QnA02.A00();
        if (A08[5].length() != 28) {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[3] = "UT6xnSlzbr9JaeC9T1uoRQiwoDXC3Y";
        strArr[6] = "g5URFCrsk";
        return jCurrentTimeMillis >= jA00;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x012a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0132  */
    /* JADX WARN: Code duplicated, block: B:47:0x0147  */
    /* JADX WARN: Code duplicated, block: B:49:0x0155  */
    /* JADX WARN: Code duplicated, block: B:61:0x0188  */
    /* JADX WARN: Code duplicated, block: B:63:0x0199  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x011c A[SYNTHETIC] */
    public final InterfaceC0856Qe A0J(AbstractC0869Qr abstractC0869Qr) throws C0870Qs {
        long j;
        boolean isRecoverable;
        InterfaceC0856Qe interfaceC0856QeA00;
        long length;
        long endTimeMillis;
        int iA7U;
        byte[] bArrA5l;
        int i;
        long length2;
        int i2 = 0;
        long startTime = System.currentTimeMillis();
        int iA01 = abstractC0869Qr.A02().A01();
        long jA03 = abstractC0869Qr.A02().A03();
        long jCurrentTimeMillis = System.currentTimeMillis() + ((long) abstractC0869Qr.A02().A04());
        while (true) {
            if (i2 < iA01) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (A08[5].length() != 28) {
                    throw new RuntimeException();
                }
                String[] strArr = A08;
                strArr[1] = "w7CndVwumsN";
                strArr[7] = "Wx3tR5uVNB4";
                if (jCurrentTimeMillis > jCurrentTimeMillis2) {
                    try {
                        if (this.A04.A8R()) {
                            this.A04.A8h((i2 + 1) + A07(37, 4, 115) + iA01 + A07(56, 9, 70) + abstractC0869Qr.A05());
                        }
                        startTime = System.currentTimeMillis();
                        try {
                            InterfaceC0856Qe interfaceC0856QeA01 = A01(abstractC0869Qr);
                            if (interfaceC0856QeA01 != null) {
                                InterfaceC04208l interfaceC04208l = this.A00;
                                long jCurrentTimeMillis3 = System.currentTimeMillis() - startTime;
                                long length3 = interfaceC0856QeA01.A5l().length;
                                if (abstractC0869Qr.A04 == null) {
                                    length2 = 0;
                                } else {
                                    length2 = abstractC0869Qr.A04.length;
                                    if (A08[5].length() == 28) {
                                        A08[5] = "MaIX15CFtbyRTCgSwX4E1qAS9DeU";
                                    }
                                }
                                interfaceC04208l.A8z(startTime, jCurrentTimeMillis3, length3, length2, interfaceC0856QeA01.A7U(), null);
                                return interfaceC0856QeA01;
                            }
                            continue;
                        } catch (C0870Qs e) {
                            e = e;
                            if (!A0I(e, startTime, abstractC0869Qr)) {
                                isRecoverable = this.A06.AAY(e);
                                if (isRecoverable) {
                                    i = iA01 - 1;
                                    if (A08[5].length() != 28) {
                                        throw new RuntimeException();
                                    }
                                    String[] strArr2 = A08;
                                    strArr2[1] = "l1qtzOEwA58";
                                    strArr2[7] = "YwbiT1tGtPK";
                                    if (i2 < i) {
                                        long j2 = 0;
                                        if (jA03 > 0) {
                                            Thread.sleep(jA03);
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                                interfaceC0856QeA00 = e.A00();
                                InterfaceC04208l interfaceC04208l2 = this.A00;
                                long jCurrentTimeMillis4 = System.currentTimeMillis() - startTime;
                                if (interfaceC0856QeA00 != null) {
                                    bArrA5l = interfaceC0856QeA00.A5l();
                                    if (A08[4].length() == 10) {
                                        throw new RuntimeException();
                                    }
                                    A08[4] = "TEyoiCytVC1tTBwzPYE";
                                    if (bArrA5l == null) {
                                        length = 0;
                                    } else {
                                        length = interfaceC0856QeA00.A5l().length;
                                    }
                                } else {
                                    length = 0;
                                }
                                if (abstractC0869Qr.A04 == null) {
                                    endTimeMillis = 0;
                                } else {
                                    int numTries = abstractC0869Qr.A04.length;
                                    endTimeMillis = numTries;
                                }
                                if (interfaceC0856QeA00 == null) {
                                    iA7U = 0;
                                } else {
                                    iA7U = interfaceC0856QeA00.A7U();
                                }
                                interfaceC04208l2.A8z(startTime, jCurrentTimeMillis4, length, endTimeMillis, iA7U, e);
                                throw e;
                            }
                            int i3 = iA01 - 1;
                            String[] strArr3 = A08;
                            if (strArr3[3].length() != strArr3[6].length()) {
                                A08[5] = "5zGihRv0GXktBIsysHbk9bX5FynZ";
                                if (i2 >= i3) {
                                    isRecoverable = this.A06.AAY(e);
                                    if (isRecoverable) {
                                        i = iA01 - 1;
                                        if (A08[5].length() != 28) {
                                            throw new RuntimeException();
                                        }
                                        String[] strArr4 = A08;
                                        strArr4[1] = "l1qtzOEwA58";
                                        strArr4[7] = "YwbiT1tGtPK";
                                        if (i2 < i) {
                                            long j3 = 0;
                                            if (jA03 > 0) {
                                                try {
                                                    Thread.sleep(jA03);
                                                } catch (InterruptedException e2) {
                                                    InterfaceC04208l interfaceC04208l3 = this.A00;
                                                    long jCurrentTimeMillis5 = System.currentTimeMillis() - startTime;
                                                    if (abstractC0869Qr.A04 != null) {
                                                        int numTries2 = abstractC0869Qr.A04.length;
                                                        j3 = numTries2;
                                                    }
                                                    interfaceC04208l3.A8z(startTime, jCurrentTimeMillis5, 0L, j3, 0, e2);
                                                    throw e;
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                    interfaceC0856QeA00 = e.A00();
                                    InterfaceC04208l interfaceC04208l4 = this.A00;
                                    long jCurrentTimeMillis6 = System.currentTimeMillis() - startTime;
                                    if (interfaceC0856QeA00 != null) {
                                        bArrA5l = interfaceC0856QeA00.A5l();
                                        if (A08[4].length() == 10) {
                                            throw new RuntimeException();
                                        }
                                        A08[4] = "TEyoiCytVC1tTBwzPYE";
                                        if (bArrA5l == null) {
                                            length = 0;
                                        } else {
                                            length = interfaceC0856QeA00.A5l().length;
                                        }
                                    } else {
                                        length = 0;
                                    }
                                    if (abstractC0869Qr.A04 == null) {
                                        endTimeMillis = 0;
                                    } else {
                                        int numTries3 = abstractC0869Qr.A04.length;
                                        endTimeMillis = numTries3;
                                    }
                                    if (interfaceC0856QeA00 == null) {
                                        iA7U = 0;
                                    } else {
                                        iA7U = interfaceC0856QeA00.A7U();
                                    }
                                    interfaceC04208l4.A8z(startTime, jCurrentTimeMillis6, length, endTimeMillis, iA7U, e);
                                    throw e;
                                }
                                continue;
                            } else {
                                A08[5] = "fqIjKwbeYbDMXnQaOc49X5RkZCGi";
                                if (i2 >= i3) {
                                    isRecoverable = this.A06.AAY(e);
                                    if (isRecoverable) {
                                        i = iA01 - 1;
                                        if (A08[5].length() != 28) {
                                            throw new RuntimeException();
                                        }
                                        String[] strArr5 = A08;
                                        strArr5[1] = "l1qtzOEwA58";
                                        strArr5[7] = "YwbiT1tGtPK";
                                        if (i2 < i) {
                                            long j4 = 0;
                                            if (jA03 > 0) {
                                                Thread.sleep(jA03);
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                    interfaceC0856QeA00 = e.A00();
                                    InterfaceC04208l interfaceC04208l5 = this.A00;
                                    long jCurrentTimeMillis7 = System.currentTimeMillis() - startTime;
                                    if (interfaceC0856QeA00 != null) {
                                        bArrA5l = interfaceC0856QeA00.A5l();
                                        if (A08[4].length() == 10) {
                                            throw new RuntimeException();
                                        }
                                        A08[4] = "TEyoiCytVC1tTBwzPYE";
                                        if (bArrA5l == null) {
                                            length = 0;
                                        } else {
                                            length = interfaceC0856QeA00.A5l().length;
                                        }
                                    } else {
                                        length = 0;
                                    }
                                    if (abstractC0869Qr.A04 == null) {
                                        endTimeMillis = 0;
                                    } else {
                                        int numTries4 = abstractC0869Qr.A04.length;
                                        endTimeMillis = numTries4;
                                    }
                                    if (interfaceC0856QeA00 == null) {
                                        iA7U = 0;
                                    } else {
                                        iA7U = interfaceC0856QeA00.A7U();
                                    }
                                    interfaceC04208l5.A8z(startTime, jCurrentTimeMillis7, length, endTimeMillis, iA7U, e);
                                    throw e;
                                }
                                continue;
                            }
                        }
                    } catch (C0870Qs e3) {
                        e = e3;
                        String[] strArr6 = A08;
                        if (strArr6[1].length() == strArr6[7].length()) {
                            A08[5] = "zjCcSqcqQCV1DKlppK5B8d9XgS0n";
                        }
                    }
                    i2++;
                }
            }
            InterfaceC04208l interfaceC04208l6 = this.A00;
            long jCurrentTimeMillis8 = System.currentTimeMillis() - startTime;
            if (abstractC0869Qr.A04 == null) {
                j = 0;
            } else {
                int numTries5 = abstractC0869Qr.A04.length;
                j = numTries5;
            }
            interfaceC04208l6.A8z(startTime, jCurrentTimeMillis8, 0L, j, 0, new TimeoutException(A07(82, 35, 27)));
            return null;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0857Qf
    @Nullable
    @Deprecated
    public final InterfaceC0856Qe ACs(String str, Map<String, String> map) {
        return A03(str, new C0871Qt(map), this.A03.A00());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0857Qf
    @Nullable
    @Deprecated
    public final InterfaceC0856Qe ACt(String str, byte[] bArr) {
        return A04(str, A07(122, 47, 42), bArr, this.A03.A00());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0857Qf
    public final void ACu(String str, byte[] bArr, InterfaceC0858Qg interfaceC0858Qg) {
        A0F(str, A07(122, 47, 42), bArr, interfaceC0858Qg, this.A03.A00());
    }
}
