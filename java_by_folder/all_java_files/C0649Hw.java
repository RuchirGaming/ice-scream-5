package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0649Hw {
    public static String[] A00 = {"v79OOCD3rFDrBH3Sw8ccat0nkfR9Jk8K", "zaqJSCMgPr8q8xIyOc2JWspWFv3JOD4h", "Sqp2xVCvxFHsc", "s8GBWRpegr", "t6Y6wcH7Q091ZQl7CdWm1Bgnnklpnco", "XVr0n", "MY0M4GS8ICKTpGygoaRzgsCYiOraPhWK", "Pkt85Yo8hwIimoTAGZdJTyJAkZ2fE06T"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0088: INVOKE (r3 I:com.facebook.ads.redexgen.X.HR) STATIC call: com.facebook.ads.redexgen.X.Il.A0W(com.facebook.ads.redexgen.X.HR):void A[MD:(com.facebook.ads.redexgen.X.HR):void (m)], block:B:32:0x0088 */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0092: INVOKE (r3 I:com.facebook.ads.redexgen.X.HR) STATIC call: com.facebook.ads.redexgen.X.Il.A0W(com.facebook.ads.redexgen.X.HR):void A[MD:(com.facebook.ads.redexgen.X.HR):void (m)], block:B:36:0x0092 */
    public static long A00(HV hv, long j, long j2, HR hr, byte[] bArr, @Nullable IZ iz, int i, C0648Hv c0648Hv) throws InterruptedException, IOException {
        HR hrA0W;
        HR hrA0W2;
        while (true) {
            if (iz != null) {
                iz.A01(i);
            }
            try {
                break;
            } catch (IY unused) {
                C0664Il.A0W(hrA0W2);
            } catch (Throwable th) {
                C0664Il.A0W(hrA0W);
                throw th;
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        HV hv2 = new HV(hv.A04, hv.A06, j, (hv.A03 + j) - hv.A01, -1L, hv.A05, hv.A00 | 2);
        long jACf = hr.ACf(hv2);
        if (c0648Hv.A01 == -1 && jACf != -1) {
            c0648Hv.A01 = hv2.A01 + jACf;
        }
        long j3 = 0;
        while (j3 != j2) {
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            int i2 = hr.read(bArr, 0, j2 != -1 ? (int) Math.min(bArr.length, j2 - j3) : bArr.length);
            if (i2 == -1) {
                if (c0648Hv.A01 != -1) {
                    break;
                }
                c0648Hv.A01 = hv2.A01 + j3;
                break;
            }
            j3 += (long) i2;
            c0648Hv.A02 += (long) i2;
        }
        C0664Il.A0W(hr);
        return j3;
    }

    public static String A01(Uri uri) {
        return uri.toString();
    }

    public static String A02(HV hv) {
        return hv.A05 != null ? hv.A05 : A01(hv.A04);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x005f A[SYNTHETIC] */
    public static void A03(HV hv, InterfaceC0643Hq interfaceC0643Hq, UN un, byte[] bArr, @Nullable IZ iz, int i, @Nullable C0648Hv c0648Hv, @Nullable AtomicBoolean atomicBoolean, boolean z) throws InterruptedException, IOException {
        long left;
        long j;
        long jA5s;
        long j2;
        String[] strArr;
        C0648Hv counters = c0648Hv;
        I6.A01(un);
        I6.A01(bArr);
        if (counters != null) {
            A04(hv, interfaceC0643Hq, counters);
        } else {
            counters = new C0648Hv();
        }
        String key = A02(hv);
        long j3 = hv.A01;
        if (hv.A02 != -1) {
            left = hv.A02;
        } else {
            left = interfaceC0643Hq.A64(key);
        }
        while (true) {
            long j4 = 0;
            if (left != 0) {
                if (atomicBoolean != null) {
                    boolean z2 = atomicBoolean.get();
                    if (A00[5].length() != 1) {
                        A00[5] = "EAlW89nW7uOIImzUc5SW8CQaYz84C";
                        if (z2) {
                            throw new InterruptedException();
                        }
                        if (left != -1) {
                            j = left;
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        jA5s = interfaceC0643Hq.A5s(key, j3, j);
                        if (jA5s <= 0) {
                            j2 = -jA5s;
                            strArr = A00;
                            if (strArr[6].length() != strArr[1].length()) {
                                A00[2] = "OFDha7Ysfl6kB";
                                jA5s = j2;
                                if (A00(hv, j3, j2, un, bArr, iz, i, counters) < jA5s) {
                                    if (z || left == -1) {
                                        return;
                                    } else {
                                        throw new EOFException();
                                    }
                                }
                            }
                        }
                        j3 += jA5s;
                        if (left == -1) {
                            j4 = jA5s;
                        }
                        left -= j4;
                    }
                } else {
                    if (left != -1) {
                        j = left;
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    jA5s = interfaceC0643Hq.A5s(key, j3, j);
                    if (jA5s <= 0) {
                        j2 = -jA5s;
                        strArr = A00;
                        if (strArr[6].length() != strArr[1].length()) {
                            A00[2] = "OFDha7Ysfl6kB";
                            jA5s = j2;
                            if (A00(hv, j3, j2, un, bArr, iz, i, counters) < jA5s) {
                                if (z) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                    }
                    j3 += jA5s;
                    if (left == -1) {
                        j4 = jA5s;
                    }
                    left -= j4;
                }
                throw new RuntimeException();
            }
            return;
        }
    }

    public static void A04(HV hv, InterfaceC0643Hq interfaceC0643Hq, C0648Hv c0648Hv) {
        long jA64;
        String strA02 = A02(hv);
        long j = hv.A01;
        if (hv.A02 != -1) {
            jA64 = hv.A02;
        } else {
            jA64 = interfaceC0643Hq.A64(strA02);
        }
        c0648Hv.A01 = jA64;
        if (A00[5].length() == 1) {
            throw new RuntimeException();
        }
        A00[4] = "nu";
        c0648Hv.A00 = 0L;
        c0648Hv.A02 = 0L;
        while (jA64 != 0) {
            long start = interfaceC0643Hq.A5s(strA02, j, jA64 != -1 ? jA64 : Long.MAX_VALUE);
            if (start > 0) {
                c0648Hv.A00 += start;
            } else {
                start = -start;
                if (start == Long.MAX_VALUE) {
                    return;
                }
            }
            j += start;
            if (jA64 == -1) {
                start = 0;
            }
            jA64 -= start;
        }
    }

    public static void A05(InterfaceC0643Hq interfaceC0643Hq, String str) {
        for (C0647Hu c0647Hu : interfaceC0643Hq.A5t(str)) {
            if (A00[2].length() != 13) {
                throw new RuntimeException();
            }
            A00[4] = "R4HmvLUlpWi57h";
            try {
                interfaceC0643Hq.ADd(c0647Hu);
            } catch (C0641Ho unused) {
            }
        }
    }
}
