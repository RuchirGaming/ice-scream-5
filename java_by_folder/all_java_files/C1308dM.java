package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@SuppressLint({"BadMethodUse-java.lang.String.length"})
public final class C1308dM implements AnonymousClass00 {
    public static byte[] A09;
    public static String[] A0A = {"2hmAfzTadn", "1uDqsMr9wv4o5ZghfCOZg4FuDp7sllqp", "nT1KYDstdBBAZ5nN", "UVqk4rMzzgqbiyaJgpoGMOUy0jQCoEBq", "ewXxsmpHr", "rT44HeCpkJQ", "C3kiv90mrVS0BL1BSM5Dfu9lHf0n3Csl", "grgxNBq6hb"};
    public static final String A0B;
    public final int A00;
    public final int A01;
    public final AnonymousClass08 A02;
    public final C0L A04;
    public final C8J A05;
    public final boolean A08;
    public final Map<String, File> A06 = Collections.synchronizedMap(new HashMap());
    public final Map<String, Semaphore> A07 = new HashMap();
    public final C0A A03 = new C0A();

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = bArrCopyOfRange[i4] - i3;
            String[] strArr = A0A;
            if (strArr[5].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[5] = "m9U6X0moZlc";
            strArr2[7] = "IfCNkNm6kG";
            bArrCopyOfRange[i4] = (byte) (i5 - 76);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A09 = new byte[]{-105, -33, -40, -22, -105, -39, -36, -36, -27, -105, -32, -27, -21, -36, -23, -23, -20, -25, -21, -36, -37, -91, -63, -75, -5, -2, 1, -6, -75, -8, 1, -6, -10, 3, -6, -7, -49, -75, -125, 117, -106, -55, -55, -70, -62, -59, -55, -113, 117, -7, Ascii.ETB, Ascii.EM, Ascii.RS, Ascii.US, 36, Ascii.GS, -42, Ascii.FS, Ascii.US, 34, Ascii.ESC, -42, Ascii.EM, 37, 35, 38, 34, Ascii.ESC, 42, Ascii.ESC, -42, 4, 34, 36, 41, 42, 47, 40, -31, 39, 42, 45, 38, -31, 47, 48, 53, -31, 36, 48, 46, 49, 45, 38, 53, 38, -31, -91, -61, -59, -54, -53, -48, -55, -126, -47, -56, -126, -32, -2, Ascii.VT, -60, 17, -67, 0, 9, Ascii.FF, Ascii.DLE, 2, -67, 0, -2, 0, 5, 2, -67, 3, 6, 9, 2, -53, -80, -50, -37, -108, -31, -115, -33, -46, -50, -47, -115, -50, -32, -32, -46, -31, -32, -101, -69, -39, -26, -97, -20, -104, -22, -35, -39, -36, -104, -28, -35, -26, -33, -20, -32, -104, -25, -34, -104, -72, -39, -32, -39, -24, -35, -30, -37, -108, -41, -43, -41, -36, -39, -108, -38, -35, -32, -39, -108, -43, -38, -24, -39, -26, -108, -39, -20, -41, -39, -39, -40, -35, -30, -37, -108, -26, -39, -24, -26, -19, -108, -43, -24, -24, -39, -31, -28, -24, -25, -82, -108, -43, 2, 2, -1, 2, -80, -13, -15, -13, -8, -7, -2, -9, -80, 4, -8, -11, -80, -10, -7, -4, -11, -54, -9, -9, -12, -9, -91, -24, -15, -22, -26, -13, -18, -13, -20, -91, -21, -18, -15, -22, -72, -27, -27, -30, -27, -109, -42, -33, -30, -26, -36, -31, -38, -109, -26, -30, -24, -27, -42, -40, -72, -35, -46, -34, -36, -33, -37, -44, -29, -44, -113, -31, -44, -30, -33, -34, -35, -30, -44, -99, -65, -35, -28, -44, -39, -46, -117, -33, -38, -117, -35, -48, -52, -49, -117, -73, -70, -60, -51, -125, -68, -65, -62, -69, -125, -71, -73, -71, -66, -69, -18, 0, 0, -14, 1, -57, -68, -68, -68, 5, 8, Ascii.VT, 4, -39, -50, -50, -50, 0, Ascii.CR, 3, 17, Ascii.SO, 8, 3, -2, 0, Ascii.DC2, Ascii.DC2, 4, 19, -50};
        String[] strArr = A0A;
        if (strArr[1].charAt(5) == strArr[3].charAt(5)) {
            throw new RuntimeException();
        }
        A0A[6] = "1YrvosXM8zHw8wsMUb3ulJ8Xgx5scBHO";
    }

    static {
        A04();
        A0B = C1308dM.class.getSimpleName();
    }

    public C1308dM(C8J c8j, AnonymousClass08 anonymousClass08, C0L c0l) {
        this.A05 = c8j;
        this.A08 = anonymousClass08.A02();
        this.A00 = anonymousClass08.A00();
        this.A04 = c0l;
        this.A01 = anonymousClass08.A01();
        this.A02 = anonymousClass08;
    }

    public static C0K A00(Context context, String str) throws C0H {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamOpen.read(bArr, 0, bArr.length);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    return new C1306dK(byteArrayOutputStream.toByteArray());
                }
            }
        } catch (IOException e) {
            throw new C0H(A03(131, 18, 33), e);
        }
    }

    public static File A01(Context context) {
        return new File(context.getCacheDir(), A03(318, 15, 10));
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0100: INVOKE 
      (r9v1 ?? I:com.facebook.ads.redexgen.X.0L)
      (r10 I:java.lang.String)
      (r11 I:int)
      (r12 I:java.lang.String)
      (r13 I:java.lang.Integer)
      (r14 I:java.lang.Long)
      (r15 I:com.facebook.ads.redexgen.X.06)
     INTERFACE call: com.facebook.ads.redexgen.X.0L.ADL(java.lang.String, int, java.lang.String, java.lang.Integer, java.lang.Long, com.facebook.ads.redexgen.X.06):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Integer, java.lang.Long, com.facebook.ads.redexgen.X.06):void (m)], block:B:40:0x00f5 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x011a: INVOKE 
      (r9v0 ?? I:com.facebook.ads.redexgen.X.0L)
      (r10 I:java.lang.String)
      (r11 I:int)
      (r12 I:java.lang.String)
      (r13 I:java.lang.Integer)
      (r14 I:java.lang.Long)
      (r15 I:com.facebook.ads.redexgen.X.06)
     INTERFACE call: com.facebook.ads.redexgen.X.0L.ADL(java.lang.String, int, java.lang.String, java.lang.Integer, java.lang.Long, com.facebook.ads.redexgen.X.06):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Integer, java.lang.Long, com.facebook.ads.redexgen.X.06):void (m)], block:B:46:0x010f */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00ff: MOVE (r15 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:73636), block:B:40:0x00f5 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0119: MOVE (r15 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:73643), block:B:46:0x010f */
    @Nullable
    private File A02(AnonymousClass06 anonymousClass06, String str, String str2, int i, AnonymousClass09 anonymousClass09) throws Throwable {
        AnonymousClass06 anonymousClass07;
        String strADL;
        AnonymousClass06 anonymousClass08;
        String strADL2;
        C1304dI c1304dI;
        String strA03 = A03(222, 22, 68);
        try {
            String str3 = str;
            long jCurrentTimeMillis = System.currentTimeMillis();
            File file = new File(A01(this.A05), str2);
            C1304dI c1304dI2 = new C1304dI(file, new G1(JD.A0L(this.A05)));
            if (c1304dI2.A09()) {
                if (this.A08) {
                    String str4 = A03(49, 22, 106) + c1304dI2.A00.getName();
                }
                this.A06.put(str3, file);
                c1304dI2.A06();
                this.A04.ADM(str3, true, anonymousClass06);
                return file;
            }
            if (this.A08) {
                String str5 = A03(71, 26, 117) + c1304dI2.A00.getName();
            }
            if (!anonymousClass09.A04()) {
                return null;
            }
            int i2 = 0;
            this.A04.ADM(str3, false, anonymousClass06);
            while (i2 < this.A00) {
                try {
                    str3 = str3;
                    c1304dI = c1304dI2;
                    try {
                        A05(this.A05, c1304dI2, str3, i, i2, jCurrentTimeMillis);
                        int iA03 = c1304dI.A03();
                        c1304dI.A06();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        anonymousClass09.A00().A49(file, this.A04);
                        this.A06.put(str3, file);
                        this.A04.ADL(str3, 2112, null, Integer.valueOf(iA03), Long.valueOf(jCurrentTimeMillis2), anonymousClass06);
                        return file;
                    } catch (C0H e) {
                        e = e;
                        if (i2 == this.A00 - 1) {
                            A06(c1304dI);
                            if (!(e instanceof C1305dJ)) {
                                if (e instanceof C1302dG) {
                                    throw ((C1302dG) e);
                                }
                            } else {
                                throw ((C1305dJ) e);
                            }
                        }
                        i2++;
                        c1304dI2 = c1304dI;
                    }
                } catch (C0H e2) {
                    e = e2;
                    c1304dI = c1304dI2;
                }
            }
            c1304dI = c1304dI2;
            int iA04 = c1304dI.A03();
            c1304dI.A06();
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            anonymousClass09.A00().A49(file, this.A04);
            this.A06.put(str3, file);
            this.A04.ADL(str3, 2112, null, Integer.valueOf(iA04), Long.valueOf(jCurrentTimeMillis3), anonymousClass06);
            return file;
        } catch (C1302dG e3) {
            this.A04.ADL(strADL2, 2113, e3.toString(), null, null, anonymousClass08);
            if (this.A08) {
                Log.e(A0B, strA03, e3);
                return null;
            }
            return null;
        } catch (C1305dJ e4) {
            this.A04.ADL(strADL, 2119, e4.toString(), null, null, anonymousClass07);
            if (this.A08) {
                Log.e(A0B, strA03, e4);
                return null;
            }
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009c  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b6 A[Catch: all -> 0x0142, 0H -> 0x0144, TRY_ENTER, TryCatch #15 {0H -> 0x0144, blocks: (B:12:0x0079, B:36:0x00fe, B:42:0x0111, B:34:0x00f8, B:26:0x00b6, B:28:0x00be), top: B:98:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00be A[Catch: all -> 0x0142, 0H -> 0x0144, TryCatch #15 {0H -> 0x0144, blocks: (B:12:0x0079, B:36:0x00fe, B:42:0x0111, B:34:0x00f8, B:26:0x00b6, B:28:0x00be), top: B:98:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea A[Catch: all -> 0x015a, 0H -> 0x015c, TRY_ENTER, TryCatch #13 {0H -> 0x015c, blocks: (B:9:0x0051, B:15:0x0085, B:40:0x010b, B:43:0x0118, B:37:0x0102, B:39:0x0108, B:31:0x00ea, B:32:0x00f1), top: B:102:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f8 A[Catch: all -> 0x0142, 0H -> 0x0144, LOOP:0: B:32:0x00f1->B:34:0x00f8, LOOP_END, TRY_ENTER, TryCatch #15 {0H -> 0x0144, blocks: (B:12:0x0079, B:36:0x00fe, B:42:0x0111, B:34:0x00f8, B:26:0x00b6, B:28:0x00be), top: B:98:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00fe A[ADDED_TO_REGION, Catch: all -> 0x0142, 0H -> 0x0144, REMOVE, TRY_LEAVE, TryCatch #15 {0H -> 0x0144, blocks: (B:12:0x0079, B:36:0x00fe, B:42:0x0111, B:34:0x00f8, B:26:0x00b6, B:28:0x00be), top: B:98:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0102 A[Catch: all -> 0x015a, 0H -> 0x015c, TRY_ENTER, TryCatch #13 {0H -> 0x015c, blocks: (B:9:0x0051, B:15:0x0085, B:40:0x010b, B:43:0x0118, B:37:0x0102, B:39:0x0108, B:31:0x00ea, B:32:0x00f1), top: B:102:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0111 A[Catch: all -> 0x0142, 0H -> 0x0144, TRY_ENTER, TRY_LEAVE, TryCatch #15 {0H -> 0x0144, blocks: (B:12:0x0079, B:36:0x00fe, B:42:0x0111, B:34:0x00f8, B:26:0x00b6, B:28:0x00be), top: B:98:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:94:0x0165 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x00be, please report this as an issue */
    private void A05(Context context, C1304dI c1304dI, String str, int i, int i2, long j) throws Throwable {
        C0K source;
        int iA06;
        int iA03;
        int length;
        boolean z;
        boolean zA07;
        boolean cleaned;
        byte[] bArr;
        int i3;
        int iA07;
        String strA03 = A03(263, 20, 39);
        String strA04 = A03(342, 22, 83);
        if (str.startsWith(strA04)) {
            source = A00(context, str.substring(strA04.length()));
        } else {
            String strA05 = A03(333, 9, 65);
            if (str.startsWith(strA05)) {
                source = A00(context, str.substring(strA05.length()));
            } else {
                source = new C1303dH(str, i);
            }
        }
        try {
            if (this.A08) {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(A03(303, 15, 31));
                    sb.append(str);
                    sb.append(A03(38, 11, 9));
                    try {
                        sb.append(i2);
                        sb.toString();
                        iA03 = c1304dI.A03();
                        length = source.length();
                        if (A0A[2].length() != 16) {
                            throw new RuntimeException();
                        }
                        String[] strArr = A0A;
                        strArr[1] = "eTbeym3Ey2TfwhNFyBG6ZkfAKtzQxWab";
                        strArr[3] = "sd4JUTjhNLXLgefrlj4RQDt9w4Pjz5Uj";
                        if (length < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            zA07 = A07(c1304dI);
                            cleaned = this.A08;
                            if (cleaned) {
                                String str2 = A03(149, 21, 44) + str + A03(22, 16, 73) + zA07;
                            }
                        }
                        try {
                            try {
                                if (!z || iA03 < length) {
                                    source.ACg(iA03);
                                    bArr = new byte[8192];
                                    while (true) {
                                        i3 = source.read(bArr);
                                        if (i3 == -1) {
                                            break;
                                        } else {
                                            c1304dI.A08(bArr, i3);
                                        }
                                    }
                                    if (!z || c1304dI.A03() == length) {
                                        c1304dI.A07();
                                        iA07 = 0;
                                        if (source instanceof C1303dH) {
                                            iA07 = ((C1303dH) source).A06();
                                        }
                                        InterfaceC04208l interfaceC04208lA06 = this.A05.A06();
                                        long jCurrentTimeMillis = System.currentTimeMillis() - j;
                                        int code = c1304dI.A03();
                                        interfaceC04208lA06.A8z(j, jCurrentTimeMillis, code, 0L, iA07, null);
                                        source.close();
                                        return;
                                    }
                                    throw new C1305dJ(A03(283, 20, 35));
                                }
                                source.close();
                                return;
                            } catch (C0H | IllegalArgumentException e) {
                                if (this.A08) {
                                    Log.e(A0B, strA03, e);
                                    return;
                                }
                                return;
                            }
                            if (!z) {
                                c1304dI.A07();
                            } else {
                                throw new C1305dJ(A03(283, 20, 35));
                            }
                            iA07 = 0;
                            if (source instanceof C1303dH) {
                                iA07 = ((C1303dH) source).A06();
                            }
                            InterfaceC04208l interfaceC04208lA07 = this.A05.A06();
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                            int code2 = c1304dI.A03();
                            interfaceC04208lA07.A8z(j, jCurrentTimeMillis2, code2, 0L, iA07, null);
                        } catch (C0H e2) {
                            e = e2;
                        }
                    } catch (C0H e3) {
                        e = e3;
                    }
                } catch (C0H e4) {
                    e = e4;
                }
                iA06 = 0;
                if (source instanceof C1303dH) {
                    iA06 = ((C1303dH) source).A06();
                }
                try {
                    this.A05.A06().A8z(j, System.currentTimeMillis() - j, 0L, 0L, iA06, null);
                    throw e;
                } catch (Throwable th) {
                    th = th;
                }
            } else {
                iA03 = c1304dI.A03();
                length = source.length();
                if (A0A[2].length() != 16) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0A;
                strArr2[1] = "eTbeym3Ey2TfwhNFyBG6ZkfAKtzQxWab";
                strArr2[3] = "sd4JUTjhNLXLgefrlj4RQDt9w4Pjz5Uj";
                if (length < 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    zA07 = A07(c1304dI);
                    cleaned = this.A08;
                    if (cleaned) {
                        String str3 = A03(149, 21, 44) + str + A03(22, 16, 73) + zA07;
                    }
                }
                if (!z) {
                    source.ACg(iA03);
                    bArr = new byte[8192];
                    while (true) {
                        i3 = source.read(bArr);
                        if (i3 == -1) {
                            break;
                        } else {
                            c1304dI.A08(bArr, i3);
                        }
                    }
                    if (!z) {
                        c1304dI.A07();
                    } else {
                        throw new C1305dJ(A03(283, 20, 35));
                    }
                    iA07 = 0;
                    if (source instanceof C1303dH) {
                        iA07 = ((C1303dH) source).A06();
                    }
                    InterfaceC04208l interfaceC04208lA08 = this.A05.A06();
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - j;
                    int code3 = c1304dI.A03();
                    interfaceC04208lA08.A8z(j, jCurrentTimeMillis3, code3, 0L, iA07, null);
                    source.close();
                    return;
                }
                source.ACg(iA03);
                bArr = new byte[8192];
                while (true) {
                    i3 = source.read(bArr);
                    if (i3 == -1) {
                        break;
                    } else {
                        c1304dI.A08(bArr, i3);
                    }
                }
                if (!z) {
                    c1304dI.A07();
                } else {
                    throw new C1305dJ(A03(283, 20, 35));
                }
                iA07 = 0;
                if (source instanceof C1303dH) {
                    iA07 = ((C1303dH) source).A06();
                }
                InterfaceC04208l interfaceC04208lA09 = this.A05.A06();
                long jCurrentTimeMillis4 = System.currentTimeMillis() - j;
                int code4 = c1304dI.A03();
                interfaceC04208lA09.A8z(j, jCurrentTimeMillis4, code4, 0L, iA07, null);
                source.close();
                return;
                if (!z) {
                    c1304dI.A07();
                } else {
                    throw new C1305dJ(A03(283, 20, 35));
                }
                iA07 = 0;
                if (source instanceof C1303dH) {
                    iA07 = ((C1303dH) source).A06();
                }
                InterfaceC04208l interfaceC04208lA010 = this.A05.A06();
                long jCurrentTimeMillis5 = System.currentTimeMillis() - j;
                int code5 = c1304dI.A03();
                interfaceC04208lA010.A8z(j, jCurrentTimeMillis5, code5, 0L, iA07, null);
                source.close();
                return;
                iA06 = 0;
                if (source instanceof C1303dH) {
                    iA06 = ((C1303dH) source).A06();
                }
                this.A05.A06().A8z(j, System.currentTimeMillis() - j, 0L, 0L, iA06, null);
                throw e;
            }
        } catch (C0H e5) {
            e = e5;
        }
        try {
            source.close();
        } catch (C0H | IllegalArgumentException e6) {
            boolean z2 = this.A08;
            String[] strArr3 = A0A;
            if (strArr3[5].length() != strArr3[7].length()) {
                A0A[6] = "T9HhHUPHmRtDRYih6csTBmWckuigXZik";
                if (z2) {
                    Log.e(A0B, strA03, e6);
                }
            } else if (z2) {
                Log.e(A0B, strA03, e6);
            }
        }
        throw th;
    }

    @SuppressLint({"CatchGeneralException"})
    private void A06(C1304dI c1304dI) {
        try {
            File fileA04 = c1304dI.A04();
            if (fileA04.exists()) {
                c1304dI.A06();
                boolean zDelete = fileA04.delete();
                if (this.A08) {
                    Log.i(A0B, A03(170, 52, 40) + zDelete);
                }
            }
        } catch (Exception e) {
            if (this.A08) {
                Log.e(A0B, A03(108, 23, 81), e);
            }
        }
    }

    private boolean A07(C1304dI c1304dI) {
        try {
            c1304dI.A05();
            return true;
        } catch (C1302dG e) {
            boolean z = this.A08;
            if (A0A[6].charAt(7) == 'U') {
                throw new RuntimeException();
            }
            A0A[6] = "AEs2mSbxTVyMZvMH4XlDgcN9VznTkYzp";
            if (z) {
                Log.e(A0B, A03(244, 19, 57), e);
                return false;
            }
            return false;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<T> */
    public final <T> AnonymousClass02<T> A08(AnonymousClass06 anonymousClass06, AnonymousClass09<T> anonymousClass09) {
        Semaphore semaphore;
        if (anonymousClass09.A03()) {
            File file = this.A06.get(anonymousClass06.A09);
            if (file != null) {
                C0L c0l = this.A04;
                String str = anonymousClass06.A09;
                if (A0A[6].charAt(7) == 'U') {
                    throw new RuntimeException();
                }
                String[] strArr = A0A;
                strArr[0] = "ARXa8ML4Mz";
                strArr[4] = "7SNAJeIyn";
                c0l.ADM(str, true, anonymousClass06);
                return anonymousClass09.A00().A39(file, this.A04);
            }
            this.A04.ADM(anonymousClass06.A09, false, anonymousClass06);
            return new AnonymousClass02<>(false, null);
        }
        String str2 = anonymousClass06.A09;
        String str3 = this.A03.A03(str2) + anonymousClass06.A04;
        synchronized (this.A07) {
            semaphore = this.A07.get(str3);
            if (semaphore == null) {
                semaphore = new Semaphore(1);
                this.A07.put(str3, semaphore);
            }
            try {
            } catch (Throwable th) {
                semaphore.release();
                synchronized (this.A07) {
                    this.A07.remove(str3);
                    throw th;
                }
            }
        }
        try {
            semaphore.acquire();
            File fileA02 = A02(anonymousClass06, str2, str3, this.A01, anonymousClass09);
            if (fileA02 != null) {
                AnonymousClass02<T> anonymousClass02A39 = anonymousClass09.A00().A39(fileA02, this.A04);
                semaphore.release();
                synchronized (this.A07) {
                    this.A07.remove(str3);
                }
                return anonymousClass02A39;
            }
            AnonymousClass02<T> anonymousClass02 = new AnonymousClass02<>(false, null);
            semaphore.release();
            synchronized (this.A07) {
                this.A07.remove(str3);
            }
            return anonymousClass02;
        } catch (InterruptedException unused) {
            if (this.A08) {
                String str4 = A03(97, 11, 22) + str2 + A03(0, 22, 43);
            }
            AnonymousClass02<T> anonymousClass03 = new AnonymousClass02<>(false, null);
            semaphore.release();
            synchronized (this.A07) {
                this.A07.remove(str3);
                return anonymousClass03;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    public final AnonymousClass02<Bitmap> ADm(AnonymousClass06 anonymousClass06, boolean z) {
        return A08(anonymousClass06, new AnonymousClass09(new C1311dP(anonymousClass06.A01, anonymousClass06.A00, this.A02.A04(), this.A02.A03(), z)));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<java.io.File> */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    @Nullable
    public final File ADn(AnonymousClass06 anonymousClass06) {
        AnonymousClass09 anonymousClass09 = new AnonymousClass09(new C1310dO());
        anonymousClass09.A01(true);
        anonymousClass09.A02(false);
        return (File) A08(anonymousClass06, anonymousClass09).A00();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    @Nullable
    public final String ADo(AnonymousClass06 anonymousClass06) {
        return (String) A08(anonymousClass06, new AnonymousClass09(new C1309dN())).A00();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<java.lang.String> */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    @Nullable
    public final String ADp(AnonymousClass06 anonymousClass06) {
        AnonymousClass09 anonymousClass09 = new AnonymousClass09(new C1309dN());
        anonymousClass09.A01(true);
        anonymousClass09.A02(false);
        return (String) A08(anonymousClass06, anonymousClass09).A00();
    }
}
