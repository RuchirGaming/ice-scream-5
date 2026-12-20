package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.drm.DrmInitData;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class Cl {
    public static byte[] A0h;
    public static String[] A0i = {"8TpqgOaNUSLeAK", "gH4cNYX0T", "RxL", "kj1UdyKUA", "aiTHi296we72LwNhd9xiUHTfsQD7UP14", "nYCZaclp", "WtVme8bpEWm7CPp05BwAvQTPTn4MSMoI", "2CEJS7GQKAShoAR5BcckvYDLq4kjdsx3"};
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public int A0M;
    public int A0N;
    public int A0O;
    public int A0P;
    public int A0Q;
    public int A0R;
    public long A0S;
    public long A0T;
    public DrmInitData A0U;
    public C0511Ca A0V;
    public InterfaceC0512Cb A0W;

    @Nullable
    public Cm A0X;
    public String A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public byte[] A0d;
    public byte[] A0e;
    public byte[] A0f;
    public String A0g;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0h, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0i;
            if (strArr[2].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0i;
            strArr2[3] = "YyA2yq7rE";
            strArr2[1] = "s5NQwzdwS";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 50);
            i4++;
        }
    }

    public static void A04() {
        A0h = new byte[]{102, 88, -117, -99, -84, -84, -95, -90, -97, 88, -91, -95, -91, -99, -116, -79, -88, -99, 88, -84, -89, 88, -89, -59, -89, -89, -87, -57, -27, -57, -55, -71, -24, 6, -21, -5, -6, 118, -108, 121, -119, -120, 100, 122, -115, -123, -121, 122, -120, -120, -104, -74, -101, -85, -86, -122, -93, -90, -86, -86, -93, -100, -86, -86, -119, -89, -115, -119, -117, 123, -55, -25, -50, -44, -55, -53, -88, -58, -76, -73, -84, -82, -106, -77, -103, -120, -90, -108, -105, -116, -114, 118, -109, 122, -96, -66, -84, -78, -114, -96, -94, -84, -67, -37, -53, -52, -47, -49, -86, -56, -71, -84, -74, -104, -78, -73, -67, -104, -75, -78, -67, -88, -58, -69, -71, -68, -84, -81, -85, -42, -12, -21, -28, -25, -41, -34, -24, -84, -39, -39, -42, -39, -121, -41, -56, -39, -38, -48, -43, -50, -121, -83, -42, -36, -39, -86, -86, -121, -41, -39, -48, -35, -56, -37, -52, -121, -53, -56, -37, -56, -124, -79, -79, -82, -79, 95, -81, -96, -79, -78, -88, -83, -90, 95, -116, -110, 110, -128, -126, -116, 95, -94, -82, -93, -92, -94, 95, -81, -79, -88, -75, -96, -77, -92, -12, 33, 33, Ascii.RS, 33, -49, Ascii.US, Ascii.DLE, 33, 34, Ascii.CAN, Ascii.GS, Ascii.SYN, -49, 37, Ascii.RS, 33, 17, Ascii.CAN, 34, -49, Ascii.DC2, Ascii.RS, 19, Ascii.DC4, Ascii.DC2, -49, Ascii.US, 33, Ascii.CAN, 37, Ascii.DLE, 35, Ascii.DC4, -27, 0, 8, Ascii.VT, 4, 3, -65, 19, Ascii.SO, -65, 5, 8, Ascii.CR, 3, -65, -27, Ascii.SO, Ascii.DC4, 17, -30, -30, -65, -11, -30, -48, -65, 8, Ascii.CR, 8, 19, 8, 0, Ascii.VT, 8, Ascii.EM, 0, 19, 8, Ascii.SO, Ascii.CR, -65, 3, 0, 19, 0, -73, -53, -34, -36, -39, -35, -43, -53, -81, -30, -34, -36, -53, -51, -34, -39, -36, -71, -38, -39, -104, -69, -82, -72, -117, -72, -66, -102, -84, -82, -72, -117, -44, -34, -117, -32, -39, -34, -32, -37, -37, -38, -35, -33, -48, -49, -103, -117, -66, -48, -33, -33, -44, -39, -46, -117, -40, -44, -40, -48, -65, -28, -37, -48, -117, -33, -38, -117, -89, -77, -104, -86, -106, -89, -87, -106, -27, -15, -38, -42, -33, -24, -63, -30, -39, -27, -29, -17, -28, -43, -24, -28, -65, -47, -29, -29, -121, -109, -120, 121, -116, -120, 99, -119, -120, 122, 108, -61, -49, -58, -65, -78, -61, -59, -78, -39, -14, -23, -4, -12, -23, -25, -8, -23, -24, -92, -47, -51, -47, -55, -92, -8, -3, -12, -23, -78, 3, Ascii.FS, Ascii.EM, Ascii.FS, Ascii.GS, 37, Ascii.FS, -50, -12, Ascii.GS, 35, 32, -15, -15, -36, -50, 1, 19, 34, 34, Ascii.ETB, Ascii.FS, Ascii.NAK, -50, Ascii.ESC, Ascii.ETB, Ascii.ESC, 19, 2, 39, Ascii.RS, 19, -50, 34, Ascii.GS, -50, 36, Ascii.ETB, Ascii.DC2, 19, Ascii.GS, -35, 38, -37, 35, Ascii.FS, Ascii.EM, Ascii.FS, Ascii.GS, 37, Ascii.FS, -79, -54, -50, -63, -65, -53, -61, -54, -59, -42, -63, -64, 124, -65, -53, -64, -63, -65, 124, -59, -64, -63, -54, -48, -59, -62, -59, -63, -50, -118, -58, -33, -28, -26, -31, -31, -32, -29, -27, -42, -43, -111, -63, -76, -66, -111, -45, -38, -27, -111, -43, -42, -31, -27, -39, -85, -111, -98, -89, -107, -104, -115, -113, 122, -32, -23, -41, -38, -49, -47, -66, -71, -45, -35, -39, -71, -53, -38, -85, -76, -94, -91, -102, -100, -119, -124, -98, -88, -92, -124, -106, -88, -91, -110, -101, -119, -116, -127, -125, 112, 107, -123, -113, -117, 107, 125, -110, 127, -40, -31, -49, -46, -57, -55, -74, -79, -53, -43, -47, -79, -43, -46, -72, -63, -81, -78, -89, -87, -86, -111, -85, -75, -79, -111, -86, -89, -72, -91, -50, -41, -59, -53, -89, -50, -66, -49, -89, -66, -57, -51, -54, -69, -69, -51, -42, -53, -65, -68, -58, -55, -72, -120, -111, -120, -126, 106, -59, -50, -59, -65, -88, -104, -89, -89, -93, -96, -102, -104, -85, -96, -90, -91, 102, -101, -83, -103, -86, -84, -103, -86, -84, -69, -69, -73, -76, -82, -84, -65, -76, -70, -71, 122, -69, -78, -66, -80, -65, -65, -69, -72, -78, -80, -61, -72, -66, -67, 126, -59, -66, -79, -62, -60, -79, -69, -54, -54, -58, -61, -67, -69, -50, -61, -55, -56, -119, -46, -121, -51, -49, -68, -52, -61, -54, -51, -31, -48, -43, -37, -101, -51, -49, -97, -94, -74, -91, -86, -80, 112, -90, -94, -92, 116, -76, -56, -73, -68, -62, -126, -71, -65, -76, -74, -55, -35, -52, -47, -41, -105, -43, -40, -100, -55, -107, -44, -55, -36, -43, -67, -47, -64, -59, -53, -117, -55, -52, -63, -61, -88, -68, -85, -80, -74, 118, -76, -73, -84, -82, 116, -109, 121, -51, -31, -48, -43, -37, -101, -37, -36, -31, -33, -20, 0, -17, -12, -6, -70, -3, -20, 2, -4, Ascii.DLE, -1, 4, 10, -54, Ascii.SI, Ascii.CR, Ascii.DLE, 0, -56, 3, -1, -32, -12, -29, -24, -18, -82, -11, -19, -29, -83, -29, -13, -14, -52, -32, -49, -44, -38, -102, -31, -39, -49, -103, -49, -33, -34, -103, -45, -49, -97, -77, -94, -89, -83, 109, -76, -83, -80, -96, -89, -79, -86, -66, -83, -78, -72, 120, -63, 118, -66, -73, -76, -73, -72, -64, -73, -26, -17, -24, -12, -27, -8, -12, -81, -8, -83, -13, -13, -31, 8, -5, -10, -9, 1, -63, -59, -7, 2, 2, Ascii.RS, 17, Ascii.FF, Ascii.CR, Ascii.ETB, -41, 9, Ascii.RS, Ascii.VT, -17, -30, -35, -34, -24, -88, -31, -34, -17, -36, -61, -74, -79, -78, -68, 124, -70, -67, -127, -61, 122, -78, -64, -44, -57, -62, -61, -51, -115, -53, -50, -61, -59, -112, 19, 6, 1, 2, Ascii.FF, -52, Ascii.DC4, 19, 0, -50, -79, -92, -97, -96, -86, 106, -77, 104, -80, -87, -90, -87, -86, -78, -87, 7, -6, -11, -10, 0, -64, 9, -66, 7, -1, -11, -65, 0, -1, -61, -65, 7, 1, -55, 6, -7, -12, -11, -1, -65, 8, -67, 6, -2, -12, -66, -1, -2, -62, -66, 6, 0, -55};
    }

    static {
        A04();
    }

    public Cl() {
        this.A0R = -1;
        this.A0J = -1;
        this.A0I = -1;
        this.A0G = -1;
        this.A0H = 0;
        this.A0e = null;
        this.A0P = -1;
        this.A0b = false;
        this.A0D = -1;
        this.A0E = -1;
        this.A0C = -1;
        this.A0K = 1000;
        this.A0L = 200;
        this.A06 = -1.0f;
        this.A07 = -1.0f;
        this.A04 = -1.0f;
        this.A05 = -1.0f;
        this.A02 = -1.0f;
        this.A03 = -1.0f;
        this.A08 = -1.0f;
        this.A09 = -1.0f;
        this.A00 = -1.0f;
        this.A01 = -1.0f;
        this.A0B = 1;
        this.A0A = -1;
        this.A0O = 8000;
        this.A0S = 0L;
        this.A0T = 0L;
        this.A0Z = true;
        this.A0g = A01(868, 3, 79);
    }

    public /* synthetic */ Cl(WD wd) {
        this();
    }

    public static Pair<String, List<byte[]>> A00(IV iv) throws AS {
        try {
            iv.A0Z(16);
            long jA0K = iv.A0K();
            if (jA0K == 1482049860) {
                return new Pair<>(A01(881, 10, 96), null);
            }
            if (jA0K == 826496599) {
                byte[] bArr = iv.A00;
                for (int iA06 = iv.A06() + 20; iA06 < bArr.length - 4; iA06++) {
                    if (bArr[iA06] == 0 && bArr[iA06 + 1] == 0) {
                        int offset = bArr[iA06 + 2];
                        if (offset == 1) {
                            int offset2 = bArr[iA06 + 3];
                            if (offset2 == 15) {
                                byte[] bufferData = Arrays.copyOfRange(bArr, iA06, bArr.length);
                                return new Pair<>(A01(934, 10, 107), Collections.singletonList(bufferData));
                            }
                        } else {
                            continue;
                        }
                    }
                }
                throw new AS(A01(238, 45, 109));
            }
            Log.w(A01(283, 17, 56), A01(419, 51, 124));
            return new Pair<>(A01(944, 15, 9), null);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new AS(A01(137, 33, 53));
        }
    }

    public static List<byte[]> A03(byte[] bArr) throws AS {
        String strA01 = A01(204, 34, 125);
        try {
            if (bArr[0] == 2) {
                int i = 1;
                int i2 = 0;
                while (bArr[i] == -1) {
                    i2 += 255;
                    i++;
                }
                int vorbisSkipLength = i + 1;
                int i3 = i2 + bArr[i];
                int i4 = 0;
                while (bArr[vorbisSkipLength] == -1) {
                    i4 += 255;
                    vorbisSkipLength++;
                }
                int i5 = vorbisSkipLength + 1;
                int offset = bArr[vorbisSkipLength];
                int i6 = i4 + offset;
                int vorbisSkipLength2 = bArr[i5];
                if (vorbisSkipLength2 == 1) {
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(bArr, i5, bArr2, 0, i3);
                    int i7 = i5 + i3;
                    int vorbisSkipLength3 = bArr[i7];
                    if (vorbisSkipLength3 == 3) {
                        int i8 = i7 + i6;
                        int vorbisSkipLength4 = bArr[i8];
                        if (vorbisSkipLength4 == 5) {
                            int offset2 = bArr.length;
                            byte[] bArr3 = new byte[offset2 - i8];
                            int offset3 = bArr.length;
                            System.arraycopy(bArr, i8, bArr3, 0, offset3 - i8);
                            ArrayList arrayList = new ArrayList(2);
                            arrayList.add(bArr2);
                            arrayList.add(bArr3);
                            return arrayList;
                        }
                        throw new AS(strA01);
                    }
                    throw new AS(strA01);
                }
                throw new AS(strA01);
            }
            throw new AS(strA01);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new AS(strA01);
        }
    }

    public static boolean A05(IV iv) throws AS {
        try {
            int iA0C = iv.A0C();
            if (iA0C == 1) {
                return true;
            }
            if (iA0C != 65534) {
                return false;
            }
            iv.A0Y(24);
            return iv.A0L() == WB.A0s.getMostSignificantBits() && iv.A0L() == WB.A0s.getLeastSignificantBits();
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new AS(A01(170, 34, 13));
        }
    }

    private byte[] A06() {
        if (this.A06 == -1.0f || this.A07 == -1.0f) {
            return null;
        }
        float f = this.A04;
        String[] strArr = A0i;
        if (strArr[0].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0i;
        strArr2[2] = "mbc";
        strArr2[4] = "GijrUN633WOPM1ihGB7sVJQ0vA2mo6CS";
        if (f == -1.0f || this.A05 == -1.0f || this.A02 == -1.0f || this.A03 == -1.0f || this.A08 == -1.0f || this.A09 == -1.0f || this.A00 == -1.0f || this.A01 == -1.0f) {
            return null;
        }
        byte[] bArr = new byte[25];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.put((byte) 0);
        byteBufferWrap.putShort((short) ((this.A06 * 50000.0f) + 0.5f));
        byteBufferWrap.putShort((short) ((this.A07 * 50000.0f) + 0.5f));
        byteBufferWrap.putShort((short) ((this.A04 * 50000.0f) + 0.5f));
        byteBufferWrap.putShort((short) ((this.A05 * 50000.0f) + 0.5f));
        byteBufferWrap.putShort((short) ((this.A02 * 50000.0f) + 0.5f));
        byteBufferWrap.putShort((short) ((this.A03 * 50000.0f) + 0.5f));
        byteBufferWrap.putShort((short) ((this.A08 * 50000.0f) + 0.5f));
        byteBufferWrap.putShort((short) ((this.A09 * 50000.0f) + 0.5f));
        byteBufferWrap.putShort((short) (this.A00 + 0.5f));
        byteBufferWrap.putShort((short) (this.A01 + 0.5f));
        byteBufferWrap.putShort((short) this.A0K);
        byteBufferWrap.putShort((short) this.A0L);
        return bArr;
    }

    public final void A07() {
        Cm cm = this.A0X;
        if (cm != null) {
            cm.A02(this);
        }
    }

    public final void A08() {
        Cm cm = this.A0X;
        if (cm != null) {
            cm.A00();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x048b  */
    /* JADX WARN: Code duplicated, block: B:105:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:106:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:11:0x0060  */
    /* JADX WARN: Code duplicated, block: B:12:0x006c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0618  */
    /* JADX WARN: Code duplicated, block: B:14:0x007a  */
    /* JADX WARN: Code duplicated, block: B:15:0x007d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0083  */
    /* JADX WARN: Code duplicated, block: B:17:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:18:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:19:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:20:0x00de  */
    /* JADX WARN: Code duplicated, block: B:21:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:22:0x013c  */
    /* JADX WARN: Code duplicated, block: B:23:0x014e  */
    /* JADX WARN: Code duplicated, block: B:24:0x015c  */
    /* JADX WARN: Code duplicated, block: B:25:0x016a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0176  */
    /* JADX WARN: Code duplicated, block: B:27:0x0182  */
    /* JADX WARN: Code duplicated, block: B:28:0x0195  */
    /* JADX WARN: Code duplicated, block: B:29:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:30:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:31:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:33:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:35:0x01de  */
    /* JADX WARN: Code duplicated, block: B:36:0x0206  */
    /* JADX WARN: Code duplicated, block: B:37:0x022e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0246  */
    /* JADX WARN: Code duplicated, block: B:41:0x025e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0285  */
    /* JADX WARN: Code duplicated, block: B:43:0x0290  */
    /* JADX WARN: Code duplicated, block: B:44:0x029b  */
    /* JADX WARN: Code duplicated, block: B:45:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:46:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:49:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:4:0x0018  */
    /* JADX WARN: Code duplicated, block: B:52:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x0318  */
    /* JADX WARN: Code duplicated, block: B:57:0x031e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0323  */
    /* JADX WARN: Code duplicated, block: B:61:0x0334  */
    /* JADX WARN: Code duplicated, block: B:63:0x033a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0348  */
    /* JADX WARN: Code duplicated, block: B:68:0x0350  */
    /* JADX WARN: Code duplicated, block: B:72:0x035a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0379  */
    /* JADX WARN: Code duplicated, block: B:7:0x0038  */
    /* JADX WARN: Code duplicated, block: B:80:0x0389  */
    /* JADX WARN: Code duplicated, block: B:82:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:84:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:86:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x040c  */
    /* JADX WARN: Code duplicated, block: B:92:0x041c  */
    /* JADX WARN: Code duplicated, block: B:93:0x044a  */
    /* JADX WARN: Code duplicated, block: B:95:0x045a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0477  */
    /* JADX WARN: Code duplicated, block: B:99:0x047d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0048  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Iterative traversal limit reached: limit: 1020, visitor: jadx.core.dex.visitors.regions.IfRegionVisitor$RemoveRedundantElseVisitor, blocks count: 204
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:51)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:46)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final void A09(com.facebook.ads.redexgen.X.CR r28, int r29) throws com.facebook.ads.redexgen.X.AS {
        /*
            Method dump skipped, instruction units count: 2118
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.Cl.A09(com.facebook.ads.redexgen.X.CR, int):void");
    }
}
