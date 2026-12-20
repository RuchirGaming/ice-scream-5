package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class RunnableC03123x implements Runnable {
    public static Comparator<C03113w> A04;
    public static byte[] A05;
    public static String[] A06 = {"C", "g", "thIgEQWd9nx", "UJ", "nKFIv9xSQBz", "WKzZJ6F0j2u08DpGCnjDR9E", "2Nt4JwZoKXCf4OpJNcF1oxTto7W5gJbD", "RW"};
    public static final ThreadLocal<RunnableC03123x> A07;
    public long A00;
    public long A01;
    public ArrayList<C0569Eq> A02 = new ArrayList<>();
    public ArrayList<C03113w> A03 = new ArrayList<>();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{97, 101, 47, 93, 116, -126, -125, 116, 115, 47, 95, -127, 116, 117, 116, -125, 114, 119, 92, 96, 42, 90, 124, 111, 112, 111, 126, 109, 114};
    }

    static {
        A03();
        A07 = new ThreadLocal<>();
        A04 = new Comparator<C03113w>() { // from class: com.facebook.ads.redexgen.X.3v
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final int compare(C03113w c03113w, C03113w c03113w2) {
                if ((c03113w.A03 == null) != (c03113w2.A03 == null)) {
                    return c03113w.A03 == null ? 1 : -1;
                }
                if (c03113w.A04 != c03113w2.A04) {
                    return c03113w.A04 ? -1 : 1;
                }
                int i = c03113w2.A02 - c03113w.A02;
                if (i != 0) {
                    return i;
                }
                int i2 = c03113w.A00 - c03113w2.A00;
                if (i2 != 0) {
                    return i2;
                }
                return 0;
            }
        };
    }

    private AbstractC03194e A00(C0569Eq c0569Eq, int i, long j) {
        if (A08(c0569Eq, i)) {
            return null;
        }
        C4U c4u = c0569Eq.A0r;
        try {
            c0569Eq.A1L();
            AbstractC03194e abstractC03194eA0I = c4u.A0I(i, false, j);
            if (abstractC03194eA0I != null) {
                if (abstractC03194eA0I.A0a() && !abstractC03194eA0I.A0b()) {
                    c4u.A0X(abstractC03194eA0I.A0H);
                } else {
                    c4u.A0d(abstractC03194eA0I, false);
                }
            }
            return abstractC03194eA0I;
        } finally {
            c0569Eq.A1q(false);
        }
    }

    private void A02() {
        C03113w task;
        int i = this.A02.size();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            C0569Eq c0569Eq = this.A02.get(i3);
            int totalTaskCount = c0569Eq.getWindowVisibility();
            if (totalTaskCount == 0) {
                c0569Eq.A02.A04(c0569Eq, false);
                int totalTaskCount2 = c0569Eq.A02.A00;
                i2 += totalTaskCount2;
            }
        }
        this.A03.ensureCapacity(i2);
        int i4 = 0;
        String[] strArr = A06;
        String str = strArr[3];
        String str2 = strArr[7];
        int length = str.length();
        int totalTaskCount3 = str2.length();
        if (length != totalTaskCount3) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[3] = "OH";
        strArr2[7] = "7S";
        for (int i5 = 0; i5 < i; i5++) {
            C0569Eq c0569Eq2 = this.A02.get(i5);
            int totalTaskCount4 = c0569Eq2.getWindowVisibility();
            if (totalTaskCount4 == 0) {
                C1211bf c1211bf = c0569Eq2.A02;
                int iAbs = Math.abs(c1211bf.A01) + Math.abs(c1211bf.A02);
                for (int i6 = 0; i6 < c1211bf.A00 * 2; i6 += 2) {
                    if (i4 >= this.A03.size()) {
                        task = new C03113w();
                        this.A03.add(task);
                    } else {
                        task = this.A03.get(i4);
                    }
                    int j = i6 + 1;
                    int i7 = c1211bf.A03[j];
                    task.A04 = i7 <= iAbs;
                    task.A02 = iAbs;
                    task.A00 = i7;
                    task.A03 = c0569Eq2;
                    int j2 = c1211bf.A03[i6];
                    task.A01 = j2;
                    i4++;
                }
            }
        }
        Collections.sort(this.A03, A04);
    }

    private void A04(long j) {
        for (int i = 0; i < this.A03.size(); i++) {
            C03113w c03113w = this.A03.get(i);
            if (c03113w.A03 == null) {
                return;
            }
            A06(c03113w, j);
            c03113w.A00();
        }
    }

    private final void A05(long j) {
        A02();
        A04(j);
    }

    private void A06(C03113w c03113w, long j) {
        AbstractC03194e abstractC03194eA00 = A00(c03113w.A03, c03113w.A01, c03113w.A04 ? Long.MAX_VALUE : j);
        if (abstractC03194eA00 != null && abstractC03194eA00.A09 != null && abstractC03194eA00.A0a() && !abstractC03194eA00.A0b()) {
            A07(abstractC03194eA00.A09.get(), j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064 A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x006e, blocks: (B:13:0x0030, B:14:0x0043, B:19:0x0064), top: B:27:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0077 A[EDGE_INSN: B:29:0x0077->B:25:0x0077 BREAK  A[LOOP:0: B:14:0x0043->B:31:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private void A07(@Nullable C0569Eq c0569Eq, long j) {
        C1211bf c1211bf;
        int i;
        int i2;
        if (c0569Eq == null) {
            return;
        }
        if (c0569Eq.A0C) {
            C02993k c02993k = c0569Eq.A01;
            if (A06[5].length() != 17) {
                A06[6] = "t2x0aSlbBonOFe0N5m1ttILNz4IaYpUW";
                if (c02993k.A06() != 0) {
                    c0569Eq.A1O();
                }
                c1211bf = c0569Eq.A02;
                c1211bf.A04(c0569Eq, true);
                if (c1211bf.A00 != 0) {
                    try {
                        C2O.A01(A01(0, 18, 7));
                        c0569Eq.A0s.A05(c0569Eq.A04);
                        i = 0;
                        while (true) {
                            i2 = c1211bf.A00 * 2;
                            if (A06[6].charAt(8) != 'I') {
                                break;
                            }
                            String[] strArr = A06;
                            strArr[3] = "nG";
                            strArr[7] = "TD";
                            if (i < i2) {
                                A00(c0569Eq, c1211bf.A03[i], j);
                                i += 2;
                            } else {
                                C2O.A00();
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        C2O.A00();
                        throw th;
                    }
                } else {
                    return;
                }
            }
        } else {
            c1211bf = c0569Eq.A02;
            c1211bf.A04(c0569Eq, true);
            if (c1211bf.A00 != 0) {
                C2O.A01(A01(0, 18, 7));
                c0569Eq.A0s.A05(c0569Eq.A04);
                i = 0;
                while (true) {
                    i2 = c1211bf.A00 * 2;
                    if (A06[6].charAt(8) != 'I') {
                        break;
                        break;
                    }
                    String[] strArr2 = A06;
                    strArr2[3] = "nG";
                    strArr2[7] = "TD";
                    if (i < i2) {
                        A00(c0569Eq, c1211bf.A03[i], j);
                        i += 2;
                    } else {
                        C2O.A00();
                        return;
                    }
                }
            } else {
                return;
            }
        }
        throw new RuntimeException();
    }

    public static boolean A08(C0569Eq c0569Eq, int i) {
        int iA06 = c0569Eq.A01.A06();
        for (int i2 = 0; i2 < iA06; i2++) {
            View attachedView = c0569Eq.A01.A0A(i2);
            AbstractC03194e abstractC03194eA0G = C0569Eq.A0G(attachedView);
            if (abstractC03194eA0G.A03 == i && !abstractC03194eA0G.A0b()) {
                return true;
            }
        }
        return false;
    }

    public final void A09(C0569Eq c0569Eq) {
        this.A02.add(c0569Eq);
    }

    public final void A0A(C0569Eq c0569Eq) {
        this.A02.remove(c0569Eq);
    }

    public final void A0B(C0569Eq c0569Eq, int i, int i2) {
        if (c0569Eq.isAttachedToWindow() && this.A01 == 0) {
            this.A01 = c0569Eq.getNanoTime();
            c0569Eq.post(this);
        }
        c0569Eq.A02.A03(i, i2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C2O.A01(A01(18, 11, 2));
            if (this.A02.isEmpty()) {
                this.A01 = 0L;
                C2O.A00();
                return;
            }
            int size = this.A02.size();
            long jMax = 0;
            for (int i = 0; i < size; i++) {
                C0569Eq c0569Eq = this.A02.get(i);
                int i2 = c0569Eq.getWindowVisibility();
                if (i2 == 0) {
                    jMax = Math.max(c0569Eq.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.A01 = 0L;
                if (A06[5].length() == 17) {
                    throw new RuntimeException();
                }
                A06[5] = "H4nD1dOrFb1";
                C2O.A00();
                return;
            }
            long latestFrameVsyncMs = TimeUnit.MILLISECONDS.toNanos(jMax);
            A05(latestFrameVsyncMs + this.A00);
            this.A01 = 0L;
            C2O.A00();
        } catch (Throwable th) {
            this.A01 = 0L;
            C2O.A00();
            throw th;
        }
    }
}
