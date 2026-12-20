package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.ads.internal.exoplayer2.Format;
import com.facebook.ads.internal.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class W1 implements CP {
    public static byte[] A0X;
    public static String[] A0Y = {"bw2Pz5UYSLOOesGIJaWlA3GOzVLZPAg", "gG3", "yjdYoV9UEi8qMqqcqGKRK6SXbov0CwAj", "4kzePG", "OMn6r0AgRGwk9BJzU", "o", "aMFqcwP4FMZJ2yTkvuTBoGT2vGZy4ax", "h66GloOgbywQ1e6PB204dGM9vAJrPucq"};
    public static final CS A0Z;
    public static final int A0a;
    public static final Format A0b;
    public static final byte[] A0c;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public CR A0C;
    public D2 A0D;
    public IV A0E;
    public boolean A0F;
    public boolean A0G;
    public InterfaceC0512Cb[] A0H;
    public InterfaceC0512Cb[] A0I;
    public final int A0J;
    public final SparseArray<D2> A0K;

    @Nullable
    public final DrmInitData A0L;

    @Nullable
    public final InterfaceC0512Cb A0M;

    @Nullable
    public final DB A0N;
    public final IV A0O;
    public final IV A0P;
    public final IV A0Q;
    public final IV A0R;

    @Nullable
    public final C0660Ih A0S;
    public final ArrayDeque<W7> A0T;
    public final ArrayDeque<D1> A0U;
    public final List<Format> A0V;
    public final byte[] A0W;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<Long, WS> A04(IV iv, long j) throws AS {
        long jA0N;
        long jA0N2;
        iv.A0Y(8);
        int iA01 = AbstractC0517Cq.A01(iv.A08());
        iv.A0Z(4);
        long jA0M = iv.A0M();
        if (iA01 == 0) {
            jA0N = iv.A0M();
            jA0N2 = j + iv.A0M();
        } else {
            jA0N = iv.A0N();
            jA0N2 = j + iv.A0N();
        }
        long jA0F = C0664Il.A0F(jA0N, 1000000L, jA0M);
        iv.A0Z(2);
        int iA0I = iv.A0I();
        int[] iArr = new int[iA0I];
        long[] jArr = new long[iA0I];
        long[] jArr2 = new long[iA0I];
        long[] jArr3 = new long[iA0I];
        if (A0Y[2].charAt(18) != 'K') {
            throw new RuntimeException();
        }
        A0Y[5] = "s";
        int i = 0;
        long jA0F2 = jA0F;
        while (i < iA0I) {
            int iA08 = iv.A08();
            if ((Integer.MIN_VALUE & iA08) != 0) {
                throw new AS(A0A(581, 28, 75));
            }
            long jA0M2 = iv.A0M();
            iArr[i] = Integer.MAX_VALUE & iA08;
            jArr[i] = jA0N2;
            jArr3[i] = jA0F2;
            jA0N += jA0M2;
            jA0F2 = C0664Il.A0F(jA0N, 1000000L, jA0M);
            jArr2[i] = jA0F2 - jArr3[i];
            iv.A0Z(4);
            int i2 = iArr[i];
            if (A0Y[3].length() != 6) {
                A0Y[1] = "dhc";
                jA0N2 += (long) i2;
                i += 0;
            } else {
                A0Y[5] = "h";
                jA0N2 += (long) i2;
                i++;
            }
        }
        return Pair.create(Long.valueOf(jA0F), new WS(iArr, jArr, jArr2, jArr3));
    }

    public static String A0A(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0X, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 85);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0X = new byte[]{76, SignedBytes.MAX_POWER_OF_TWO, Ascii.VT, 62, 37, 39, 106, 57, 35, 48, 47, 106, 38, 47, 57, 57, 106, 62, 34, 43, 36, 106, 34, 47, 43, 46, 47, 56, 106, 38, 47, 36, 45, 62, 34, 106, 98, 63, 36, 57, 63, 58, 58, 37, 56, 62, 47, 46, 99, 100, 104, 67, 89, 95, 84, Ascii.CR, 78, 66, 88, 67, 89, Ascii.CR, 68, 67, Ascii.CR, 94, 79, 74, 93, Ascii.CR, Ascii.FF, Ascii.DLE, Ascii.CR, Ascii.FS, Ascii.CR, 5, 88, 67, 94, 88, 93, 93, 66, 95, 89, 72, 73, 4, 3, 5, 46, 52, 50, 57, 96, 35, 47, 53, 46, 52, 96, 41, 46, 96, 51, 39, 48, 36, 96, 97, 125, 96, 113, 96, 104, 53, 46, 51, 53, 48, 48, 47, 50, 52, 37, 36, 105, 110, Ascii.GS, 41, 58, 60, 54, 62, 53, 47, 62, 63, Ascii.SYN, 43, 111, Ascii.RS, 35, 47, 41, 58, 56, 47, 52, 41, 4, 42, 35, 34, 63, 36, 35, 42, 109, 35, 40, 42, 44, 57, 36, 59, 40, 109, 34, 43, 43, 62, 40, 57, 109, 57, 34, 109, 62, 44, 32, 61, 33, 40, 109, 41, 44, 57, 44, 99, 110, 71, 67, 68, 2, 67, 86, 77, 79, 2, 70, 71, 68, 75, 76, 71, 81, 2, 71, 90, 86, 71, 76, 70, 71, 70, 2, 67, 86, 77, 79, 2, 81, 75, 88, 71, 2, 10, 87, 76, 81, 87, 82, 82, 77, 80, 86, 71, 70, Ascii.VT, Ascii.FF, 38, Ascii.SI, Ascii.VT, Ascii.FF, 74, Ascii.VT, Ascii.RS, 5, 7, 74, Ascii.GS, 3, Ascii.RS, 2, 74, 6, Ascii.SI, 4, Ascii.CR, Ascii.RS, 2, 74, 84, 74, 88, 91, 94, 93, 94, 82, 89, 92, 94, 93, 74, 66, Ascii.US, 4, Ascii.EM, Ascii.US, Ascii.SUB, Ascii.SUB, 5, Ascii.CAN, Ascii.RS, Ascii.SI, Ascii.SO, 67, 68, 97, 72, 67, 74, 89, 69, Ascii.CR, SignedBytes.MAX_POWER_OF_TWO, 68, 94, SignedBytes.MAX_POWER_OF_TWO, 76, 89, 78, 69, Ascii.ETB, Ascii.CR, 88, 113, 113, 100, 114, 99, 55, 99, 120, 55, 114, 121, 116, 101, 110, 103, 99, 126, 120, 121, 55, 115, 118, 99, 118, 55, 96, 118, 100, 55, 121, 114, 112, 118, 99, 126, 97, 114, 57, Ascii.SYN, 63, 63, 42, 60, 45, 121, 45, 54, 121, 60, 55, 61, 121, 54, 63, 121, 52, 61, 56, 45, 121, 46, 56, 42, 121, 55, 60, 62, 56, 45, 48, 47, 60, 119, 84, 109, 126, 105, 105, 114, 127, 114, 117, 124, 59, 79, 105, 122, 120, 112, 94, 117, 120, 105, 98, 107, 111, 114, 116, 117, 89, 116, 99, 59, 107, 122, 105, 122, 118, 126, 111, 126, 105, 104, 59, 114, 104, 59, 110, 117, 104, 110, 107, 107, 116, 105, 111, 126, 127, 53, 107, 83, 81, 72, 72, 93, 92, Ascii.CAN, 72, 75, 75, 80, Ascii.CAN, 89, 76, 87, 85, Ascii.CAN, Ascii.DLE, 94, 89, 81, 84, 93, 92, Ascii.CAN, 76, 87, Ascii.CAN, 93, SignedBytes.MAX_POWER_OF_TWO, 76, 74, 89, 91, 76, Ascii.CAN, 77, 77, 81, 92, 17, 105, 81, 83, 74, 74, 83, 84, 93, Ascii.SUB, 91, 78, 85, 87, Ascii.SUB, 77, 83, 78, 82, Ascii.SUB, 86, 95, 84, 93, 78, 82, Ascii.SUB, 4, Ascii.SUB, 8, Ascii.VT, Ascii.SO, Ascii.CR, Ascii.SO, 2, 9, Ascii.FF, Ascii.SO, Ascii.CR, Ascii.SUB, Ascii.DC2, 79, 84, 73, 79, 74, 74, 85, 72, 78, 95, 94, 19, Ascii.DC4, Ascii.VT, 48, 59, 38, 46, 59, 61, 42, 59, 58, 126, 51, 49, 49, 40, 126, 60, 49, 38, 112, 95, 100, 111, 114, 122, 111, 105, 126, 111, 110, 42, 121, 107, 99, 101, 42, 111, 100, 126, 120, 115, 42, 105, 101, 127, 100, 126, 48, 42, 75, 112, 118, 127, 112, 122, 114, 123, 122, 62, 119, 112, 122, 119, 108, 123, 125, 106, 62, 108, 123, 120, 123, 108, 123, 112, 125, 123, 41, Ascii.RS, Ascii.CR, Ascii.SYN, Ascii.RS, Ascii.GS, 19, Ascii.SUB, 95, 19, Ascii.SUB, 17, Ascii.CAN, Ascii.VT, Ascii.ETB, 95, Ascii.ESC, Ascii.SUB, Ascii.FF, Ascii.FS, Ascii.CR, Ascii.SYN, Ascii.SI, Ascii.VT, Ascii.SYN, Ascii.DLE, 17, 95, Ascii.SYN, 17, 95, Ascii.FF, Ascii.CAN, Ascii.SI, Ascii.ESC, 95, Ascii.EM, Ascii.DLE, 10, 17, Ascii.ESC, 95, 87, 10, 17, Ascii.FF, 10, Ascii.SI, Ascii.SI, Ascii.DLE, Ascii.CR, Ascii.VT, Ascii.SUB, Ascii.ESC, 86, 3, Ascii.DC2, Ascii.DC2, Ascii.SO, Ascii.VT, 1, 3, Ascii.SYN, Ascii.VT, Ascii.CR, Ascii.FF, 77, Ascii.SUB, 79, 7, Ascii.SI, 17, 5, 62, 40, 36, 42, 46, 49, 60, 61, 55, 119, 48, 61, 46, 59, 61, 34, 47, 46, 36, 100, 38, 59, 127};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0M(W7 w7, SparseArray<D2> sparseArray, int i, byte[] bArr) throws AS {
        D2 d2A09 = A09(w7.A07(AbstractC0517Cq.A1I).A00, sparseArray);
        if (d2A09 == null) {
            return;
        }
        DD dd = d2A09.A07;
        long jA02 = dd.A06;
        d2A09.A04();
        if (w7.A07(AbstractC0517Cq.A1H) != null && (i & 2) == 0) {
            jA02 = A02(w7.A07(AbstractC0517Cq.A1H).A00);
        }
        A0N(w7, d2A09, jA02, i);
        DC dcA00 = d2A09.A05.A00(dd.A07.A02);
        W6 w6A07 = w7.A07(AbstractC0517Cq.A0u);
        if (w6A07 != null) {
            A0P(dcA00, w6A07.A00, dd);
        }
        W6 w6A08 = w7.A07(AbstractC0517Cq.A0t);
        if (w6A08 != null) {
            A0S(w6A08.A00, dd);
        }
        W6 w6A09 = w7.A07(AbstractC0517Cq.A10);
        if (w6A09 != null) {
            A0T(w6A09.A00, dd);
        }
        W6 w6A010 = w7.A07(AbstractC0517Cq.A0x);
        W6 w6A011 = w7.A07(AbstractC0517Cq.A11);
        if (w6A010 != null && w6A011 != null) {
            A0V(w6A010.A00, w6A011.A00, dcA00 != null ? dcA00.A02 : null, dd);
        }
        int size = w7.A02.size();
        for (int i2 = 0; i2 < size; i2++) {
            W6 w6 = w7.A02.get(i2);
            int i3 = ((AbstractC0517Cq) w6).A00;
            int i4 = AbstractC0517Cq.A1Q;
            if (A0Y[7].charAt(27) != 'r') {
                throw new RuntimeException();
            }
            String[] strArr = A0Y;
            strArr[6] = "tWuQt3qCpORkhzaHtCNFkUwj420xxTd";
            strArr[4] = "yKRRCTery0iDoE3P4";
            if (i3 == i4) {
                A0U(w6.A00, dd, bArr);
            }
        }
    }

    static {
        A0D();
        A0Z = new W2();
        A0a = C0664Il.A08(A0A(682, 4, 24));
        A0c = new byte[]{-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};
        A0b = Format.A02(null, A0A(664, 18, 55), Long.MAX_VALUE);
    }

    public W1() {
        this(0);
    }

    public W1(int i) {
        this(i, null);
    }

    public W1(int i, @Nullable C0660Ih c0660Ih) {
        this(i, c0660Ih, null, null);
    }

    public W1(int i, @Nullable C0660Ih c0660Ih, @Nullable DB db, @Nullable DrmInitData drmInitData) {
        this(i, c0660Ih, db, drmInitData, Collections.emptyList());
    }

    public W1(int i, @Nullable C0660Ih c0660Ih, @Nullable DB db, @Nullable DrmInitData drmInitData, List<Format> closedCaptionFormats) {
        this(i, c0660Ih, db, drmInitData, closedCaptionFormats, null);
    }

    public W1(int i, @Nullable C0660Ih c0660Ih, @Nullable DB db, @Nullable DrmInitData drmInitData, List<Format> list, @Nullable InterfaceC0512Cb interfaceC0512Cb) {
        this.A0J = (db != null ? 8 : 0) | i;
        this.A0S = c0660Ih;
        this.A0N = db;
        this.A0L = drmInitData;
        List<Format> closedCaptionFormats = Collections.unmodifiableList(list);
        this.A0V = closedCaptionFormats;
        this.A0M = interfaceC0512Cb;
        this.A0O = new IV(16);
        this.A0R = new IV(IR.A03);
        this.A0Q = new IV(5);
        this.A0P = new IV();
        this.A0W = new byte[16];
        this.A0T = new ArrayDeque<>();
        this.A0U = new ArrayDeque<>();
        this.A0K = new SparseArray<>();
        this.A08 = C.TIME_UNSET;
        this.A0A = C.TIME_UNSET;
        this.A0B = C.TIME_UNSET;
        A0B();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x0113  */
    public static int A00(D2 d2, int fullAtom, long j, int i, IV iv, int i2) {
        boolean z;
        int iA0H;
        int iA08;
        long j2 = j;
        int sampleOffset = i2;
        iv.A0Y(8);
        int iA00 = AbstractC0517Cq.A00(iv.A08());
        DB db = d2.A05;
        DD dd = d2.A07;
        C0523Cw c0523Cw = dd.A07;
        dd.A0E[fullAtom] = iv.A0H();
        dd.A0G[fullAtom] = dd.A05;
        if ((iA00 & 1) != 0) {
            long[] jArr = dd.A0G;
            jArr[fullAtom] = jArr[fullAtom] + ((long) iv.A08());
        }
        int i3 = iA00 & 4;
        if (A0Y[0].length() != 21) {
            A0Y[3] = "8XvOch";
            boolean z2 = i3 != 0;
            int iA0H2 = c0523Cw.A01;
            if (z2) {
                iA0H2 = iv.A0H();
            }
            int firstSampleFlags = iA00 & 256;
            boolean z3 = firstSampleFlags != 0;
            int firstSampleFlags2 = iA00 & 512;
            boolean z4 = firstSampleFlags2 != 0;
            int i4 = iA00 & 1024;
            String[] strArr = A0Y;
            String str = strArr[6];
            String str2 = strArr[4];
            int length = str.length();
            int firstSampleFlags3 = str2.length();
            if (length == firstSampleFlags3) {
                throw new RuntimeException();
            }
            A0Y[5] = ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
            boolean z5 = i4 != 0;
            int i5 = iA00 & 2048;
            String[] strArr2 = A0Y;
            String str3 = strArr2[6];
            String str4 = strArr2[4];
            int length2 = str3.length();
            int firstSampleFlags4 = str4.length();
            if (length2 != firstSampleFlags4) {
                A0Y[7] = "zasX3ZRNe0snbS49DsjMO0V1ZwarOc1g";
                if (i5 != 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else if (i5 != 0) {
                z = true;
            } else {
                z = false;
            }
            long jA0F = 0;
            if (db.A08 != null) {
                int firstSampleFlags5 = db.A08.length;
                if (firstSampleFlags5 == 1 && db.A08[0] == 0) {
                    jA0F = C0664Il.A0F(db.A09[0], 1000L, db.A06);
                }
            }
            int[] iArr = dd.A0D;
            int[] iArr2 = dd.A0C;
            long[] jArr2 = dd.A0F;
            boolean[] zArr = dd.A0I;
            boolean z6 = db.A03 == 2 && (i & 1) != 0;
            int i6 = sampleOffset + dd.A0E[fullAtom];
            long j3 = db.A06;
            if (fullAtom > 0) {
                j2 = dd.A06;
            }
            if (A0Y[2].charAt(18) != 'K') {
                throw new RuntimeException();
            }
            A0Y[1] = "0M8";
            while (sampleOffset < i6) {
                int iA0H3 = z3 ? iv.A0H() : c0523Cw.A00;
                if (z4) {
                    iA0H = iv.A0H();
                } else {
                    iA0H = c0523Cw.A03;
                    if (A0Y[2].charAt(18) != 'K') {
                        A0Y[7] = "sKwSwUd4PCPXhg8k3ZAVhQXOLBVrWjfV";
                    } else {
                        A0Y[5] = "6";
                    }
                }
                if (sampleOffset == 0 && z2) {
                    iA08 = iA0H2;
                } else {
                    iA08 = z5 ? iv.A08() : c0523Cw.A01;
                }
                if (z) {
                    int sampleSize = iv.A08();
                    iArr2[sampleOffset] = (int) ((((long) sampleSize) * 1000) / j3);
                } else {
                    iArr2[sampleOffset] = 0;
                }
                jArr2[sampleOffset] = C0664Il.A0F(j2, 1000L, j3) - jA0F;
                if (A0Y[5].length() == 1) {
                    A0Y[5] = "r";
                    iArr[sampleOffset] = iA0H;
                    zArr[sampleOffset] = ((iA08 >> 16) & 1) == 0 && (!z6 || sampleOffset == 0);
                    j2 += (long) iA0H3;
                    sampleOffset++;
                }
            }
            dd.A06 = j2;
            return i6;
        }
        throw new RuntimeException();
    }

    public static long A01(IV iv) {
        iv.A0Y(8);
        int version = AbstractC0517Cq.A01(iv.A08());
        return version == 0 ? iv.A0M() : iv.A0N();
    }

    public static long A02(IV iv) {
        iv.A0Y(8);
        return AbstractC0517Cq.A01(iv.A08()) == 1 ? iv.A0N() : iv.A0M();
    }

    public static Pair<Integer, C0523Cw> A03(IV iv) {
        iv.A0Y(12);
        int defaultSampleDuration = iv.A08();
        int defaultSampleFlags = iv.A0H() - 1;
        return Pair.create(Integer.valueOf(defaultSampleDuration), new C0523Cw(defaultSampleFlags, iv.A0H(), iv.A0H(), iv.A08()));
    }

    public static DrmInitData A05(List<W6> list) {
        ArrayList arrayList = null;
        int i = list.size();
        for (int i2 = 0; i2 < i; i2++) {
            W6 w6 = list.get(i2);
            if (((AbstractC0517Cq) w6).A00 == AbstractC0517Cq.A0r) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = w6.A00.A00;
                UUID uuidA03 = D8.A03(bArr);
                if (uuidA03 == null) {
                    Log.w(A0A(128, 22, 14), A0A(437, 42, 109));
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidA03, A0A(696, 9, 30), bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private C0523Cw A06(SparseArray<C0523Cw> sparseArray, int i) {
        if (sparseArray.size() != 1) {
            return (C0523Cw) I6.A01(sparseArray.get(i));
        }
        if (A0Y[7].charAt(27) != 'r') {
            throw new RuntimeException();
        }
        A0Y[3] = "nw8rk4";
        return sparseArray.valueAt(0);
    }

    public static D2 A07(SparseArray<D2> sparseArray) {
        D2 d2 = null;
        long j = Long.MAX_VALUE;
        int i = sparseArray.size();
        for (int i2 = 0; i2 < i; i2++) {
            D2 d2ValueAt = sparseArray.valueAt(i2);
            if (d2ValueAt.A02 != d2ValueAt.A07.A02) {
                long j2 = d2ValueAt.A07.A0G[d2ValueAt.A02];
                if (j2 < j) {
                    d2 = d2ValueAt;
                    j = j2;
                }
            }
        }
        return d2;
    }

    @Nullable
    public static D2 A08(SparseArray<D2> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        D2 d2 = sparseArray.get(i);
        if (A0Y[0].length() == 21) {
            throw new RuntimeException();
        }
        A0Y[1] = "fYJ";
        return d2;
    }

    public static D2 A09(IV iv, SparseArray<D2> sparseArray) {
        int iA0H;
        int iA0H2;
        int iA0H3;
        int iA0H4;
        iv.A0Y(8);
        int iA00 = AbstractC0517Cq.A00(iv.A08());
        int trackId = iv.A08();
        D2 d2A08 = A08(sparseArray, trackId);
        if (d2A08 == null) {
            return null;
        }
        if ((iA00 & 1) != 0) {
            long jA0N = iv.A0N();
            d2A08.A07.A05 = jA0N;
            d2A08.A07.A04 = jA0N;
        }
        C0523Cw c0523Cw = d2A08.A04;
        if ((iA00 & 2) != 0) {
            iA0H = iv.A0H() - 1;
        } else {
            iA0H = c0523Cw.A02;
        }
        int defaultSampleDescriptionIndex = iA00 & 8;
        if (defaultSampleDescriptionIndex != 0) {
            iA0H2 = iv.A0H();
        } else {
            iA0H2 = c0523Cw.A00;
        }
        int defaultSampleDescriptionIndex2 = iA00 & 16;
        if (defaultSampleDescriptionIndex2 != 0) {
            iA0H3 = iv.A0H();
        } else {
            iA0H3 = c0523Cw.A03;
        }
        int defaultSampleSize = iA00 & 32;
        if (defaultSampleSize != 0) {
            iA0H4 = iv.A0H();
        } else {
            iA0H4 = c0523Cw.A01;
        }
        d2A08.A07.A07 = new C0523Cw(iA0H, iA0H2, iA0H3, iA0H4);
        return d2A08;
    }

    private void A0B() {
        this.A02 = 0;
        this.A00 = 0;
    }

    private void A0C() {
        if (this.A0I == null) {
            this.A0I = new InterfaceC0512Cb[2];
            int i = 0;
            InterfaceC0512Cb interfaceC0512Cb = this.A0M;
            if (interfaceC0512Cb != null) {
                int emsgTrackOutputCount = 0 + 1;
                this.A0I[0] = interfaceC0512Cb;
                i = emsgTrackOutputCount;
            }
            int emsgTrackOutputCount2 = this.A0J;
            if ((emsgTrackOutputCount2 & 4) != 0) {
                InterfaceC0512Cb[] interfaceC0512CbArr = this.A0I;
                CR cr = this.A0C;
                int emsgTrackOutputCount3 = this.A0K.size();
                interfaceC0512CbArr[i] = cr.AF1(emsgTrackOutputCount3, 4);
                i++;
            }
            this.A0I = (InterfaceC0512Cb[]) Arrays.copyOf(this.A0I, i);
            for (InterfaceC0512Cb interfaceC0512Cb2 : this.A0I) {
                interfaceC0512Cb2.A5S(A0b);
            }
        }
        if (this.A0H == null) {
            this.A0H = new InterfaceC0512Cb[this.A0V.size()];
            for (int i2 = 0; i2 < this.A0H.length; i2++) {
                InterfaceC0512Cb interfaceC0512CbAF1 = this.A0C.AF1(this.A0K.size() + 1 + i2, 3);
                interfaceC0512CbAF1.A5S(this.A0V.get(i2));
                this.A0H[i2] = interfaceC0512CbAF1;
                String[] strArr = A0Y;
                if (strArr[6].length() == strArr[4].length()) {
                    throw new RuntimeException();
                }
                A0Y[7] = "E0z9VN5IoStoNoHPwfepvpkncforV8p8";
            }
        }
    }

    private void A0E(long j) {
        while (!this.A0U.isEmpty()) {
            D1 d1RemoveFirst = this.A0U.removeFirst();
            this.A03 -= d1RemoveFirst.A00;
            long jA06 = j + d1RemoveFirst.A01;
            C0660Ih c0660Ih = this.A0S;
            if (c0660Ih != null) {
                jA06 = c0660Ih.A06(jA06);
            }
            for (InterfaceC0512Cb interfaceC0512Cb : this.A0I) {
                interfaceC0512Cb.AE5(jA06, 1, d1RemoveFirst.A00, this.A03, null);
            }
        }
    }

    private void A0F(long j) throws AS {
        while (!this.A0T.isEmpty() && this.A0T.peek().A00 == j) {
            A0I(this.A0T.pop());
        }
        A0B();
    }

    private void A0G(CQ cq) throws InterruptedException, IOException {
        int i = ((int) this.A07) - this.A00;
        IV iv = this.A0E;
        if (iv != null) {
            cq.readFully(iv.A00, 8, i);
            A0O(new W6(this.A01, this.A0E), cq.A79());
        } else {
            cq.AEh(i);
        }
        A0F(cq.A79());
    }

    private void A0H(CQ cq) throws InterruptedException, IOException {
        D2 d2ValueAt = null;
        long j = Long.MAX_VALUE;
        int size = this.A0K.size();
        for (int i = 0; i < size; i++) {
            DD dd = this.A0K.valueAt(i).A07;
            if (dd.A0B) {
                long j2 = dd.A04;
                if (A0Y[2].charAt(18) != 'K') {
                    throw new RuntimeException();
                }
                A0Y[3] = "TcDom5";
                if (j2 < j) {
                    j = dd.A04;
                    d2ValueAt = this.A0K.valueAt(i);
                }
            }
        }
        if (d2ValueAt == null) {
            if (A0Y[3].length() != 6) {
                throw new RuntimeException();
            }
            A0Y[2] = "BU1FqSGZUKIp3lmSYzKBGxc2Z86jKcpe";
            this.A02 = 3;
            return;
        }
        long jA79 = j - cq.A79();
        if (A0Y[3].length() != 6) {
            throw new RuntimeException();
        }
        A0Y[0] = "Cvsa72edMITB5GhT";
        int bytesToSkip = (int) jA79;
        if (bytesToSkip >= 0) {
            cq.AEh(bytesToSkip);
            d2ValueAt.A07.A04(cq);
            return;
        }
        throw new AS(A0A(StatusLine.HTTP_TEMP_REDIRECT, 39, 66));
    }

    private void A0I(W7 w7) throws AS {
        if (((AbstractC0517Cq) w7).A00 == AbstractC0517Cq.A0j) {
            A0K(w7);
            return;
        }
        if (((AbstractC0517Cq) w7).A00 == AbstractC0517Cq.A0i) {
            A0J(w7);
            return;
        }
        if (this.A0T.isEmpty()) {
            return;
        }
        ArrayDeque<W7> arrayDeque = this.A0T;
        if (A0Y[1].length() != 3) {
            throw new RuntimeException();
        }
        A0Y[7] = "6RjYlEZz613sKxZIpZ2APlvoVeArWnyB";
        arrayDeque.peek().A08(w7);
    }

    private void A0J(W7 w7) throws AS {
        A0L(w7, this.A0K, this.A0J, this.A0W);
        DrmInitData drmInitDataA05 = this.A0L != null ? null : A05(w7.A02);
        if (drmInitDataA05 != null) {
            int i = this.A0K.size();
            for (int i2 = 0; i2 < i; i2++) {
                this.A0K.valueAt(i2).A06(drmInitDataA05);
            }
        }
        if (this.A0A != C.TIME_UNSET) {
            int size = this.A0K.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.A0K.valueAt(i3).A05(this.A0A);
            }
            this.A0A = C.TIME_UNSET;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A0K(W7 w7) throws AS {
        I6.A06(this.A0N == null, A0A(532, 20, 11));
        DrmInitData drmInitDataA05 = this.A0L;
        if (drmInitDataA05 == null) {
            drmInitDataA05 = A05(w7.A02);
        }
        W7 w7A06 = w7.A06(AbstractC0517Cq.A0m);
        SparseArray sparseArray = new SparseArray();
        long jA01 = C.TIME_UNSET;
        int size = w7A06.A02.size();
        for (int i = 0; i < size; i++) {
            W6 w6 = w7A06.A02.get(i);
            int i2 = ((AbstractC0517Cq) w6).A00;
            if (i2 == AbstractC0517Cq.A1M) {
                Pair<Integer, C0523Cw> pairA03 = A03(w6.A00);
                int i3 = ((Integer) pairA03.first).intValue();
                sparseArray.put(i3, pairA03.second);
            } else {
                int i4 = ((AbstractC0517Cq) w6).A00;
                if (i4 == AbstractC0517Cq.A0f) {
                    jA01 = A01(w6.A00);
                }
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = w7.A01.size();
        for (int i5 = 0; i5 < size2; i5++) {
            W7 w8 = w7.A01.get(i5);
            int i6 = ((AbstractC0517Cq) w8).A00;
            if (i6 == AbstractC0517Cq.A1L) {
                DB dbA0C = C0522Cv.A0C(w8, w7.A07(AbstractC0517Cq.A0n), jA01, drmInitDataA05, (this.A0J & 16) != 0, false);
                if (dbA0C != null) {
                    int i7 = dbA0C.A00;
                    sparseArray2.put(i7, dbA0C);
                }
            }
        }
        int size3 = sparseArray2.size();
        if (this.A0K.size() == 0) {
            for (int i8 = 0; i8 < size3; i8++) {
                DB db = (DB) sparseArray2.valueAt(i8);
                CR cr = this.A0C;
                int i9 = db.A03;
                D2 d2 = new D2(cr.AF1(i8, i9));
                int i10 = db.A00;
                d2.A07(db, A06(sparseArray, i10));
                SparseArray<D2> sparseArray3 = this.A0K;
                int i11 = db.A00;
                sparseArray3.put(i11, d2);
                this.A08 = Math.max(this.A08, db.A04);
            }
            A0C();
            if (A0Y[5].length() != 1) {
                throw new RuntimeException();
            }
            A0Y[5] = "d";
            this.A0C.A5A();
            return;
        }
        I6.A04(this.A0K.size() == size3);
        for (int i12 = 0; i12 < size3; i12++) {
            DB db2 = (DB) sparseArray2.valueAt(i12);
            this.A0K.get(db2.A00).A07(db2, A06(sparseArray, db2.A00));
        }
    }

    public static void A0L(W7 w7, SparseArray<D2> sparseArray, int i, byte[] bArr) throws AS {
        int size = w7.A01.size();
        for (int i2 = 0; i2 < size; i2++) {
            W7 w8 = w7.A01.get(i2);
            if (((AbstractC0517Cq) w8).A00 == AbstractC0517Cq.A1K) {
                A0M(w8, sparseArray, i, bArr);
            }
        }
    }

    public static void A0N(W7 w7, D2 d2, long j, int i) {
        int totalSampleCount = 0;
        int trunSampleCount = 0;
        List<W6> list = w7.A02;
        int leafChildrenSize = list.size();
        for (int totalSampleCount2 = 0; totalSampleCount2 < leafChildrenSize; totalSampleCount2++) {
            W6 w6 = list.get(totalSampleCount2);
            int i2 = ((AbstractC0517Cq) w6).A00;
            int i3 = AbstractC0517Cq.A1N;
            if (A0Y[2].charAt(18) != 'K') {
                throw new RuntimeException();
            }
            A0Y[0] = "HX3CrwnoNkNpp8Diq6RFqVXtJKh";
            if (i2 == i3) {
                IV iv = w6.A00;
                iv.A0Y(12);
                int iA0H = iv.A0H();
                if (iA0H > 0) {
                    trunSampleCount += iA0H;
                    totalSampleCount++;
                }
            }
        }
        d2.A02 = 0;
        d2.A00 = 0;
        d2.A01 = 0;
        d2.A07.A03(totalSampleCount, trunSampleCount);
        int i4 = 0;
        int iA00 = 0;
        if (A0Y[7].charAt(27) == 'r') {
            A0Y[1] = "K2a";
        }
        for (int i5 = 0; i5 < leafChildrenSize; i5++) {
            W6 w8 = list.get(i5);
            if (((AbstractC0517Cq) w8).A00 == AbstractC0517Cq.A1N) {
                iA00 = A00(d2, i4, j, i, w8.A00, iA00);
                i4++;
            }
        }
    }

    private void A0O(W6 w6, long j) throws AS {
        if (!this.A0T.isEmpty()) {
            this.A0T.peek().A09(w6);
            return;
        }
        if (((AbstractC0517Cq) w6).A00 == AbstractC0517Cq.A12) {
            Pair<Long, WS> pairA04 = A04(w6.A00, j);
            this.A0B = ((Long) pairA04.first).longValue();
            this.A0C.AEA((CY) pairA04.second);
            this.A0F = true;
            return;
        }
        if (((AbstractC0517Cq) w6).A00 != AbstractC0517Cq.A0P) {
            return;
        }
        A0Q(w6.A00);
    }

    public static void A0P(DC dc, IV iv, DD dd) throws AS {
        int flags = dc.A00;
        iv.A0Y(8);
        if ((AbstractC0517Cq.A00(iv.A08()) & 1) == 1) {
            iv.A0Z(8);
        }
        int vectorSize = iv.A0E();
        int iA0H = iv.A0H();
        String[] strArr = A0Y;
        if (strArr[6].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A0Y[3] = "qY4fk5";
        if (iA0H == dd.A00) {
            int i = 0;
            if (vectorSize == 0) {
                boolean[] zArr = dd.A0H;
                for (int sampleCount = 0; sampleCount < iA0H; sampleCount++) {
                    int totalSize = iv.A0E();
                    i += totalSize;
                    zArr[sampleCount] = totalSize > flags;
                }
            } else {
                boolean z = vectorSize > flags;
                int i2 = vectorSize * iA0H;
                i = 0 + i2;
                Arrays.fill(dd.A0H, 0, iA0H, z);
            }
            dd.A02(i);
            return;
        }
        throw new AS(A0A(290, 17, 120) + iA0H + A0A(0, 2, 53) + dd.A00);
    }

    private void A0Q(IV iv) {
        InterfaceC0512Cb[] interfaceC0512CbArr = this.A0I;
        if (interfaceC0512CbArr == null || interfaceC0512CbArr.length == 0) {
            return;
        }
        iv.A0Y(12);
        int iA04 = iv.A04();
        iv.A0Q();
        iv.A0Q();
        long jA0M = iv.A0M();
        long timescale = iv.A0M();
        long jA0F = C0664Il.A0F(timescale, 1000000L, jA0M);
        for (InterfaceC0512Cb interfaceC0512Cb : this.A0I) {
            iv.A0Y(12);
            interfaceC0512Cb.AE4(iv, iA04);
        }
        long j = this.A0B;
        if (j != C.TIME_UNSET) {
            long jA06 = j + jA0F;
            C0660Ih c0660Ih = this.A0S;
            if (c0660Ih != null) {
                jA06 = c0660Ih.A06(jA06);
            }
            for (InterfaceC0512Cb interfaceC0512Cb2 : this.A0I) {
                interfaceC0512Cb2.AE5(jA06, 1, iA04, 0, null);
            }
            return;
        }
        this.A0U.addLast(new D1(jA0F, iA04));
        this.A03 += iA04;
    }

    public static void A0R(IV iv, int i, DD dd) throws AS {
        iv.A0Y(i + 8);
        int iA00 = AbstractC0517Cq.A00(iv.A08());
        if ((iA00 & 1) == 0) {
            boolean z = (iA00 & 2) != 0;
            int iA0H = iv.A0H();
            int i2 = dd.A00;
            if (A0Y[2].charAt(18) != 'K') {
                throw new RuntimeException();
            }
            String[] strArr = A0Y;
            strArr[6] = "UNCiZzJs5PDRpvixsYfSSk1mhxuZgiq";
            strArr[4] = "wrSUtL8XPGusZqeHm";
            if (iA0H == i2) {
                Arrays.fill(dd.A0H, 0, iA0H, z);
                int sampleCount = iv.A04();
                dd.A02(sampleCount);
                dd.A05(iv);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(A0A(290, 17, 120));
            sb.append(iA0H);
            sb.append(A0A(0, 2, 53));
            int sampleCount2 = dd.A00;
            sb.append(sampleCount2);
            throw new AS(sb.toString());
        }
        throw new AS(A0A(381, 56, 78));
    }

    public static void A0S(IV iv, DD dd) throws AS {
        iv.A0Y(8);
        int iA08 = iv.A08();
        if ((AbstractC0517Cq.A00(iA08) & 1) == 1) {
            iv.A0Z(8);
        }
        int iA0H = iv.A0H();
        int flags = A0Y[3].length();
        if (flags != 6) {
            throw new RuntimeException();
        }
        A0Y[3] = "xMtqR0";
        if (iA0H == 1) {
            long jA0M = dd.A04 + (AbstractC0517Cq.A01(iA08) == 0 ? iv.A0M() : iv.A0N());
            String[] strArr = A0Y;
            String str = strArr[6];
            String str2 = strArr[4];
            int flags2 = str.length();
            if (flags2 != str2.length()) {
                String[] strArr2 = A0Y;
                strArr2[6] = "QBYjlSuWWzNHcmXjWc7avhw4MqaHk82";
                strArr2[4] = "P5zbNSbq1MUS3wdHf";
                dd.A04 = jA0M;
                return;
            }
            A0Y[7] = "vg5EJJPWiTbIFzTVTJFrvfHkMClrP8RJ";
            dd.A04 = jA0M;
            return;
        }
        throw new AS(A0A(552, 29, 95) + iA0H);
    }

    public static void A0T(IV iv, DD dd) throws AS {
        A0R(iv, 0, dd);
    }

    public static void A0U(IV iv, DD dd, byte[] bArr) throws AS {
        iv.A0Y(8);
        iv.A0c(bArr, 0, 16);
        if (!Arrays.equals(bArr, A0c)) {
            return;
        }
        A0R(iv, 16, dd);
    }

    public static void A0V(IV iv, IV iv2, String str, DD dd) throws AS {
        iv.A0Y(8);
        int iA08 = iv.A08();
        if (iv.A08() != A0a) {
            return;
        }
        if (AbstractC0517Cq.A01(iA08) == 1) {
            iv.A0Z(4);
        }
        int iA09 = iv.A08();
        String[] strArr = A0Y;
        if (strArr[6].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A0Y[3] = "cve2FA";
        if (iA09 == 1) {
            iv2.A0Y(8);
            int iA010 = iv2.A08();
            if (iv2.A08() != A0a) {
                return;
            }
            int iA01 = AbstractC0517Cq.A01(iA010);
            if (A0Y[1].length() != 3) {
                throw new RuntimeException();
            }
            A0Y[7] = "iX8BjoZjE8Q6Igd9BCVMMRG15zWrcCbA";
            if (iA01 == 1) {
                if (iv2.A0M() == 0) {
                    throw new AS(A0A(609, 55, 42));
                }
            } else if (iA01 >= 2) {
                iv2.A0Z(4);
            }
            if (iv2.A0M() == 1) {
                iv2.A0Z(1);
                int iA0E = iv2.A0E();
                int i = (iA0E & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                int i2 = iA0E & 15;
                boolean z = iv2.A0E() == 1;
                if (!z) {
                    return;
                }
                int iA0E2 = iv2.A0E();
                byte[] bArr = new byte[16];
                int perSampleIvSize = bArr.length;
                iv2.A0c(bArr, 0, perSampleIvSize);
                int skipByteBlock = A0Y[7].charAt(27);
                if (skipByteBlock != 114) {
                    throw new RuntimeException();
                }
                A0Y[0] = "v2evuoi5ipUorqJI1yS0NRy";
                byte[] bArr2 = null;
                if (z && iA0E2 == 0) {
                    int iA0E3 = iv2.A0E();
                    bArr2 = new byte[iA0E3];
                    iv2.A0c(bArr2, 0, iA0E3);
                }
                dd.A0A = true;
                dd.A08 = new DC(z, str, iA0E2, bArr, i, i2, bArr2);
                return;
            }
            throw new AS(A0A(89, 39, 21));
        }
        throw new AS(A0A(50, 39, 120));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public static boolean A0W(int i) {
        int i2;
        if (i != AbstractC0517Cq.A0j) {
            int i3 = AbstractC0517Cq.A1L;
            if (A0Y[2].charAt(18) == 'K') {
                A0Y[2] = "T3RhZdPh4OhUklIpt3KHsdu4Qu4SXFxX";
                if (i != i3) {
                    int i4 = AbstractC0517Cq.A0d;
                    if (A0Y[1].length() == 3) {
                        A0Y[0] = ExifInterface.LONGITUDE_WEST;
                        if (i != i4) {
                            if (i != AbstractC0517Cq.A0h) {
                                i2 = AbstractC0517Cq.A0m;
                                if (A0Y[5].length() == 1) {
                                    A0Y[5] = "P";
                                    if (i == i2) {
                                    }
                                }
                            }
                        }
                    } else if (i != i4) {
                        if (i != AbstractC0517Cq.A0h && i != AbstractC0517Cq.A16 && i != AbstractC0517Cq.A0i && i != AbstractC0517Cq.A1K) {
                            i2 = AbstractC0517Cq.A0m;
                            if (A0Y[5].length() == 1) {
                                A0Y[5] = "P";
                                if (i == i2 && i != AbstractC0517Cq.A0N) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return true;
    }

    public static boolean A0X(int i) {
        return i == AbstractC0517Cq.A0V || i == AbstractC0517Cq.A0c || i == AbstractC0517Cq.A0n || i == AbstractC0517Cq.A12 || i == AbstractC0517Cq.A1A || i == AbstractC0517Cq.A1H || i == AbstractC0517Cq.A1I || i == AbstractC0517Cq.A1J || i == AbstractC0517Cq.A1M || i == AbstractC0517Cq.A1N || i == AbstractC0517Cq.A0r || i == AbstractC0517Cq.A0u || i == AbstractC0517Cq.A0t || i == AbstractC0517Cq.A10 || i == AbstractC0517Cq.A1Q || i == AbstractC0517Cq.A0x || i == AbstractC0517Cq.A11 || i == AbstractC0517Cq.A0O || i == AbstractC0517Cq.A0f || i == AbstractC0517Cq.A0P;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e7  */
    private boolean A0Y(CQ cq) throws InterruptedException, IOException {
        if (this.A00 == 0) {
            if (!cq.ADI(this.A0O.A00, 0, 8, true)) {
                return false;
            }
            this.A00 = 8;
            this.A0O.A0Y(0);
            this.A07 = this.A0O.A0M();
            this.A01 = this.A0O.A08();
        }
        long j = this.A07;
        if (j == 1) {
            cq.readFully(this.A0O.A00, 8, 8);
            this.A00 += 8;
            this.A07 = this.A0O.A0N();
        } else if (j == 0) {
            long jA6p = cq.A6p();
            if (A0Y[7].charAt(27) != 'r') {
                throw new RuntimeException();
            }
            A0Y[0] = "LA";
            if (jA6p == -1 && !this.A0T.isEmpty()) {
                jA6p = this.A0T.peek().A00;
            }
            if (jA6p != -1) {
                this.A07 = (jA6p - cq.A79()) + ((long) this.A00);
            }
        }
        if (this.A07 >= this.A00) {
            long jA79 = cq.A79() - ((long) this.A00);
            if (this.A01 == AbstractC0517Cq.A0i) {
                int size = this.A0K.size();
                for (int i = 0; i < size; i++) {
                    DD fragment = this.A0K.valueAt(i).A07;
                    fragment.A03 = jA79;
                    fragment.A04 = jA79;
                    fragment.A05 = jA79;
                }
            }
            if (this.A01 == AbstractC0517Cq.A0b) {
                this.A0D = null;
                long endPosition = this.A07 + jA79;
                if (A0Y[1].length() != 3) {
                    this.A09 = endPosition;
                    if (!this.A0F) {
                        this.A0C.AEA(new WN(this.A08, jA79));
                        this.A0F = true;
                    }
                } else {
                    A0Y[3] = "OzIwjO";
                    this.A09 = endPosition;
                    if (!this.A0F) {
                        this.A0C.AEA(new WN(this.A08, jA79));
                        this.A0F = true;
                    }
                }
                if (A0Y[3].length() != 6) {
                    this.A02 = 2;
                    return true;
                }
                A0Y[2] = "kMQb8Kdhh0k2oCY1DKK8Lkjm8envfnKE";
                this.A02 = 2;
                return true;
            }
            if (A0W(this.A01)) {
                long endPosition2 = (cq.A79() + this.A07) - 8;
                this.A0T.push(new W7(this.A01, endPosition2));
                if (this.A07 == this.A00) {
                    A0F(endPosition2);
                } else {
                    A0B();
                }
            } else if (A0X(this.A01)) {
                if (this.A00 == 8) {
                    long j2 = this.A07;
                    if (j2 <= 2147483647L) {
                        this.A0E = new IV((int) j2);
                        System.arraycopy(this.A0O.A00, 0, this.A0E.A00, 0, 8);
                        this.A02 = 1;
                    } else {
                        throw new AS(A0A(241, 49, 63));
                    }
                } else {
                    throw new AS(A0A(190, 51, 119));
                }
            } else if (this.A07 <= 2147483647L) {
                this.A0E = null;
                if (A0Y[1].length() != 3) {
                    this.A02 = 1;
                } else {
                    String[] strArr = A0Y;
                    strArr[6] = "iPT3XD2rpP2HdkDfuffPKD2oqLdsh6m";
                    strArr[4] = "VJwLHdRxuPwgnotGD";
                    this.A02 = 1;
                }
            } else {
                throw new AS(A0A(479, 53, 111));
            }
            return true;
        }
        throw new AS(A0A(2, 48, 31));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean A0Z(CQ cq) throws InterruptedException, IOException {
        DC dcA00;
        int iAE3;
        int i = 4;
        int i2 = 1;
        int i3 = 0;
        if (this.A02 == 3) {
            if (this.A0D == null) {
                D2 d2A07 = A07(this.A0K);
                if (d2A07 == null) {
                    int iA79 = (int) (this.A09 - cq.A79());
                    if (iA79 >= 0) {
                        cq.AEh(iA79);
                        A0B();
                        return false;
                    }
                    throw new AS(A0A(346, 35, 12));
                }
                int iA710 = (int) (d2A07.A07.A0G[d2A07.A02] - cq.A79());
                if (iA710 < 0) {
                    Log.w(A0A(128, 22, 14), A0A(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 40, 24));
                    iA710 = 0;
                }
                cq.AEh(iA710);
                this.A0D = d2A07;
            }
            this.A06 = this.A0D.A07.A0D[this.A0D.A01];
            if (this.A0D.A01 < this.A0D.A03) {
                cq.AEh(this.A06);
                this.A0D.A01();
                if (!this.A0D.A08()) {
                    this.A0D = null;
                }
                this.A02 = 3;
                return true;
            }
            D2 d2 = this.A0D;
            if (A0Y[3].length() != 6) {
                throw new RuntimeException();
            }
            A0Y[3] = "st8dZG";
            if (d2.A05.A02 == 1) {
                this.A06 -= 8;
                cq.AEh(8);
            }
            this.A04 = this.A0D.A03();
            this.A06 += this.A04;
            this.A02 = 4;
            this.A05 = 0;
        }
        DD dd = this.A0D.A07;
        DB db = this.A0D.A05;
        InterfaceC0512Cb interfaceC0512Cb = this.A0D.A06;
        int i4 = this.A0D.A01;
        long jA00 = dd.A00(i4) * 1000;
        C0660Ih c0660Ih = this.A0S;
        if (c0660Ih != null) {
            jA00 = c0660Ih.A06(jA00);
        }
        if (db.A01 == 0) {
            while (true) {
                int i5 = this.A04;
                int i6 = this.A06;
                if (i5 >= i6) {
                    break;
                }
                this.A04 += interfaceC0512Cb.AE3(cq, i6 - i5, false);
            }
        } else {
            byte[] bArr = this.A0Q.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i7 = db.A01 + 1;
            int i8 = 4 - db.A01;
            while (this.A04 < this.A06) {
                int i9 = this.A05;
                if (i9 == 0) {
                    cq.readFully(bArr, i8, i7);
                    this.A0Q.A0Y(i3);
                    this.A05 = this.A0Q.A0H() - i2;
                    this.A0R.A0Y(i3);
                    interfaceC0512Cb.AE4(this.A0R, i);
                    interfaceC0512Cb.AE4(this.A0Q, i2);
                    this.A0G = this.A0H.length > 0 && IR.A0C(db.A07.A0O, bArr[i]);
                    this.A04 += 5;
                    this.A06 += i8;
                } else {
                    if (this.A0G) {
                        this.A0P.A0W(i9);
                        cq.readFully(this.A0P.A00, i3, this.A05);
                        interfaceC0512Cb.AE4(this.A0P, this.A05);
                        iAE3 = this.A05;
                        int iA02 = IR.A02(this.A0P.A00, this.A0P.A07());
                        this.A0P.A0Y(A0A(686, 10, 13).equals(db.A07.A0O) ? 1 : 0);
                        this.A0P.A0X(iA02);
                        GV.A03(jA00, this.A0P, this.A0H);
                    } else {
                        iAE3 = interfaceC0512Cb.AE3(cq, i9, false);
                    }
                    this.A04 += iAE3;
                    this.A05 -= iAE3;
                    i = 4;
                    i2 = 1;
                    i3 = 0;
                }
            }
        }
        boolean z = dd.A0I[i4];
        C0511Ca c0511Ca = null;
        int i10 = z;
        if (dd.A0A) {
            int i11 = (z ? 1 : 0) | 1073741824;
            if (dd.A08 != null) {
                dcA00 = dd.A08;
            } else {
                dcA00 = db.A00(dd.A07.A02);
            }
            c0511Ca = dcA00.A01;
            i10 = i11;
        }
        interfaceC0512Cb.AE5(jA00, i10, this.A06, 0, c0511Ca);
        A0E(jA00);
        if (!this.A0D.A08()) {
            this.A0D = null;
        }
        this.A02 = 3;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void A8A(CR cr) {
        this.A0C = cr;
        DB db = this.A0N;
        if (db != null) {
            D2 d2 = new D2(cr.AF1(0, db.A03));
            d2.A07(this.A0N, new C0523Cw(0, 0, 0, 0));
            this.A0K.put(0, d2);
            A0C();
            this.A0C.A5A();
        }
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final int ADD(CQ cq, CW cw) throws InterruptedException, IOException {
        while (true) {
            int i = this.A02;
            if (i != 0) {
                if (A0Y[2].charAt(18) != 'K') {
                    throw new RuntimeException();
                }
                A0Y[2] = "Ub8SUYMnE0bQG8CZo0KwdlTNogw2mbM0";
                if (i == 1) {
                    A0G(cq);
                } else if (i != 2) {
                    boolean zA0Z = A0Z(cq);
                    if (A0Y[7].charAt(27) == 'r') {
                        A0Y[5] = "b";
                        if (zA0Z) {
                            return 0;
                        }
                    } else if (zA0Z) {
                        return 0;
                    }
                } else {
                    A0H(cq);
                }
            } else if (!A0Y(cq)) {
                return -1;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void AE9(long j, long j2) {
        int size = this.A0K.size();
        for (int i = 0; i < size; i++) {
            this.A0K.valueAt(i).A04();
        }
        this.A0U.clear();
        this.A03 = 0;
        this.A0A = j2;
        this.A0T.clear();
        A0B();
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final boolean AEj(CQ cq) throws InterruptedException, IOException {
        return D9.A03(cq);
    }
}
