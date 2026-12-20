package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.util.Log;
import android.util.Pair;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@SuppressLint({"InlinedApi"})
@TargetApi(16)
public final class C0551Dy {
    public static int A00;
    public static byte[] A01;
    public static String[] A02 = {"PUk6Ycp3IyZuDM2vxEClNB7s", "Cor2Bf7UAjKBCW6KQ3kJAY2", "tBvhUMYEWbjuF5bg8fuW6r", TtmlNode.TAG_P, "", "fIpZ4gAxwncTaI4Qx56KLzmZZ7uUPeai", "EGElOHn6uGhmkRxS9uXWLb9eFH9So4cV", "7k7mDGZCg"};
    public static final SparseIntArray A03;
    public static final SparseIntArray A04;
    public static final C0540Dn A05;
    public static final HashMap<C0548Dv, List<C0540Dn>> A06;
    public static final Map<String, Integer> A07;
    public static final Pattern A08;

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A01 = new byte[]{-73, -65, -87, -79, -17, -22, -14, -11, -18, -19, -87, -3, -8, -87, -6, -2, -18, -5, 2, -87, -20, -22, -7, -22, -21, -14, -11, -14, -3, -14, -18, -4, -78, -115, -59, -73, -40, 10, 10, Ascii.FF, 4, 0, 5, -2, -47, -73, -40, Ascii.GS, Ascii.SI, Ascii.CR, Ascii.US, Ascii.FS, Ascii.SI, -46, -83, -58, -62, -58, -27, -43, -67, -67, -65, -64, -31, -33, -21, -32, -31, -18, -22, -40, -36, -41, -37, -105, -123, -119, -124, -119, -10, -28, -23, -29, -25, -78, -96, -91, -97, -92, -18, -31, -31, -37, -35, -107, -120, -120, -126, -123, -11, -24, -24, -30, -24, -53, -66, -66, -71, -66, -75, -69, -62, -77, -77, -75, -74, -41, -43, -31, -42, -41, -28, -16, -10, -3, -18, -6, -1, -5, -17, -15, Ascii.DC2, Ascii.DLE, Ascii.FS, 17, Ascii.DC2, Ascii.US, -80, -74, -67, -70, -67, -96, -79, -46, -48, -36, -47, -46, -33, -76, -70, -63, -57, -32, -29, -45, -38, -28, -75, -42, -44, -32, -43, -42, -29, -77, -50, -42, -39, -46, -47, -115, -31, -36, -115, -34, -30, -46, -33, -26, -115, -48, -36, -47, -46, -48, -115, -7, -30, -29, -31, -55, -78, -77, -76, -70, -93, -89, -94, -4, -27, -23, -25, -93, -116, -112, -111, 10, -13, -6, -14, -71, -94, -87, -92, -16, -39, -32, -34, -5, -26, -29, -10, -28, -34, -48, -66, -69, Ascii.DC2, 3, -6, -47, -62, -68, -86, -81, Ascii.VT, 41, 48, 49, 52, 43, 48, 41, -30, 47, 35, 46, 40, 49, 52, 47, 39, 38, -30, 3, Ascii.CAN, 5, -30, 37, 49, 38, 39, 37, -30, 53, 54, 52, 43, 48, 41, -4, -30, -36, -6, 1, 2, 5, -4, 1, -6, -77, 0, -12, -1, -7, 2, 5, 0, -8, -9, -77, -37, -40, -23, -42, -77, -10, 2, -9, -8, -10, -77, 6, 7, 5, -4, 1, -6, -51, -77, -34, -61, -60, -62, -78, -105, -104, -103, -24, -51, -47, -52, -82, -109, -105, -107, -17, -44, -40, -39, -70, -97, -90, -98, -66, -93, -86, -91, -81, -108, -101, -103, -42, -67, -70, 4, -21, -18, 32, -93, -115, -121, -21, -43, -46, -37, -56, -65, -15, -34, -40, -62, -59, -88, -71, -38, -40, -28, -39, -38, -25, 7, Ascii.US, Ascii.RS, 35, Ascii.ESC, -3, 41, Ascii.RS, Ascii.US, Ascii.GS, 6, 35, 45, 46, -38, -5, 10, 3, -38, Ascii.RS, 35, Ascii.RS, 40, -31, 46, -38, 38, 35, 45, 46, -38, 45, Ascii.US, Ascii.GS, 47, 44, Ascii.US, -38, Ascii.RS, Ascii.US, Ascii.GS, 41, Ascii.RS, Ascii.US, 44, -38, 32, 41, 44, -12, -38, -28, -4, -5, 0, -8, -38, 6, -5, -4, -6, -20, Ascii.VT, 0, 3, -91, -68, -49, -52, -54, 119, -120, -121, -10, -21, -7, -10, -16, -21, -44, -1, -4, -38, -77, -79, -68, -110, -87, -36, -35, -46, -45, -41, -110, -91, -91, -89, -110, -88, -55, -57, -45, -56, -55, -42, Ascii.EM, Ascii.ETB, 34, -8, Ascii.SI, 66, 67, 56, 57, 61, -8, Ascii.VT, 32, Ascii.CR, -8, Ascii.SO, 47, 45, 57, 46, 47, 60, Ascii.NAK, 19, Ascii.RS, -12, Ascii.VT, 62, 63, 52, 53, 57, -12, 7, Ascii.FS, 9, -12, 10, 43, 41, 53, 42, 43, 56, -12, 57, 43, 41, 59, 56, 43, 3, 1, Ascii.FF, -30, 1, 8, -1, -30, -11, 9, -8, -3, 3, -30, -8, -7, -9, 3, -8, -7, 6, -30, -11, -11, -9, -20, -22, -11, -53, -22, -15, -24, -53, -34, -14, -31, -26, -20, -53, -31, -30, -32, -20, -31, -30, -17, -53, -31, -16, -19, -34, -32, -48, -38, -40, -29, -71, -40, -33, -42, -71, -52, -32, -49, -44, -38, -71, -49, -48, -50, -38, -49, -48, -35, -71, -35, -52, -30, -23, -25, -14, -56, -19, -33, -35, -56, -25, -22, -51, -56, -34, -1, -3, 9, -2, -1, Ascii.FF, -61, -63, -52, -94, -57, -71, -73, -94, -43, -43, -41, -94, -40, -39, -41, -89, -91, -80, -122, -85, -99, -101, -122, -50, -56, -112, -122, -68, -67, -69, -43, -45, -34, -76, -19, -11, -11, -19, -14, -21, -76, -8, -25, -3, -76, -22, -21, -23, -11, -22, -21, -8, Ascii.CAN, Ascii.SYN, 33, -9, 58, 44, 56, 54, -9, 42, 62, 45, 50, 56, -9, 45, 46, 44, 56, 45, 46, 59, -9, 42, 42, 44, -87, -89, -78, -120, -53, -67, -55, -57, -120, -69, -49, -66, -61, -55, -120, -66, -65, -67, -55, -66, -65, -52, -120, -57, -54, -115, -84, -86, -75, -117, -50, -64, -52, -54, -117, -45, -58, -63, -62, -52, -117, -63, -62, -64, -52, -63, -62, -49, -117, -45, -51, -107, -51, -67, -89, -86, -82, -63, -67, -83, -105, -102, -97, -79, 33, 17, 36, 1, -1, 5, 1, -33, -30, -28, -9, -21, 3, 1, 8, 8, 1, 6, -1, -72, -5, 7, -4, -3, -5, -72, -20, 5, 2, 5, 6, Ascii.SO, 5, -73, -40, -19, -38, -73, 3, -4, Ascii.CR, -4, 3, -47, -73, -78, -53, -56, -53, -52, -44, -53, 125, -98, -77, -96, 125, -51, -49, -52, -61, -58, -55, -62, -105, 125, Ascii.ETB, 48, 45, 48, 49, 57, 48, -30, 10, 7, Ascii.CAN, 5, -30, 46, 39, 56, 39, 46, -30, 53, 54, 52, 43, 48, 41, -4, -30, -30, -5, -8, -5, -4, 4, -5, -83, -43, -46, -29, -48, -83, -3, -1, -4, -13, -10, -7, -14, -83, 0, 1, -1, -10, -5, -12, -57, -83, -37, -20, -28, -14, -16, -20, -2, -48, -8, -10, -34, -39, -62, -10, -2, -59, -61, -66, Ascii.VT, -31, -38, 34, 54, 37, 42, 48, -16, 38, 34, 36, -12, -56, -36, -53, -48, -42, -106, -52, -56, -54, -102, -108, -47, -42, -54, 38, 59, 40, -10, 9, Ascii.RS, Ascii.VT, -38, -15, -65, -32, -24, -12, -15, -4, -6, -6, -44, -47, -30, -99, -7, 7, -12, -62, 7, 3, 9, 17, 2, Ascii.EM, Ascii.CR, Ascii.RS, Ascii.NAK, Ascii.SUB, 17, Ascii.CAN, 32, 17, Ascii.CR, 32, 32, 52, 54, 51, 56, 51, 57, -30, -48, -36, -30, -28, -35, -42, -52, -70, -57, -51, -56, -52, Ascii.SI, 1, Ascii.SO, 
        Ascii.SO, -3, 10, Ascii.VT, Ascii.ESC, -41, -42, -55, -60, -59, -49, -113, -63, -42, -61, Ascii.EM, Ascii.FF, Ascii.SI, Ascii.SI, 8, 57, 44, 47, 47, 40, 38, -11, 7, -6, -3, -3, -10, 1, -3, 6, 4, -41, -62, -53, -55, -47, -62, 55, 34, 47, 44, 35, 41, 49, 34, 51, Ascii.RS, 43, 40, 37, 45, Ascii.RS};
    }

    static {
        A0A();
        A05 = C0540Dn.A01(A07(657, 22, 55));
        A08 = Pattern.compile(A07(899, 10, 75));
        A06 = new HashMap<>();
        A00 = -1;
        A04 = new SparseIntArray();
        A04.put(66, 1);
        A04.put(77, 2);
        A04.put(88, 4);
        A04.put(100, 8);
        A03 = new SparseIntArray();
        A03.put(10, 1);
        A03.put(11, 4);
        A03.put(12, 8);
        A03.put(13, 16);
        A03.put(20, 32);
        A03.put(21, 64);
        A03.put(22, 128);
        A03.put(30, 256);
        A03.put(31, 512);
        A03.put(32, 1024);
        A03.put(40, 2048);
        A03.put(41, 4096);
        A03.put(42, 8192);
        A03.put(50, 16384);
        A03.put(51, 32768);
        A03.put(52, 65536);
        A07 = new HashMap();
        A07.put(A07(345, 3, 59), 1);
        A07.put(A07(352, 3, 8), 4);
        A07.put(A07(355, 3, 80), 16);
        A07.put(A07(358, 3, 64), 64);
        A07.put(A07(361, 3, 86), 256);
        A07.put(A07(313, 4, 67), 1024);
        A07.put(A07(317, 4, 23), 4096);
        A07.put(A07(321, 4, 77), 16384);
        A07.put(A07(325, 4, 19), 65536);
        A07.put(A07(329, 4, 84), 262144);
        A07.put(A07(333, 4, 31), 1048576);
        A07.put(A07(337, 4, 35), 4194304);
        A07.put(A07(341, 4, 20), 16777216);
        A07.put(A07(221, 3, 100), 2);
        A07.put(A07(224, 3, 95), 8);
        A07.put(A07(227, 3, 57), 32);
        A07.put(A07(230, 3, 123), 128);
        A07.put(A07(233, 3, 58), 512);
        A07.put(A07(PsExtractor.PRIVATE_STREAM_1, 4, 98), 2048);
        A07.put(A07(193, 4, 50), 8192);
        A07.put(A07(197, 4, 35), 32768);
        A07.put(A07(201, 4, 101), 131072);
        A07.put(A07(205, 4, 12), 524288);
        A07.put(A07(209, 4, 115), 2097152);
        A07.put(A07(213, 4, 34), 8388608);
        A07.put(A07(217, 4, 89), 33554432);
    }

    public static int A00() throws C0549Dw {
        if (A00 == -1) {
            int iMax = 0;
            C0540Dn c0540DnA06 = A06(A07(1006, 9, 17), false);
            if (c0540DnA06 != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrA0J = c0540DnA06.A0J();
                String[] strArr = A02;
                String str = strArr[6];
                String str2 = strArr[5];
                int result = str.charAt(20);
                if (result != str2.charAt(20)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A02;
                strArr2[6] = "KZ3htwrCZaN4pnqbUvwqLO4F2z8ifUlK";
                strArr2[5] = "b2BkF0yBOqWKoYmDncjILGp6agQJiwPk";
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrA0J) {
                    iMax = Math.max(A01(codecProfileLevel.level), iMax);
                }
                iMax = Math.max(iMax, C0664Il.A02 >= 21 ? 345600 : 172800);
            }
            A00 = iMax;
        }
        return A00;
    }

    public static int A01(int i) {
        if (i == 1 || i == 2) {
            return 25344;
        }
        switch (i) {
            case 8:
                return 101376;
            case 16:
                return 101376;
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
                return 414720;
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
                return 2097152;
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
                return 9437184;
            case 65536:
                return 9437184;
            default:
                return -1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0021 A[ADDED_TO_REGION] */
    public static Pair<Integer, Integer> A02(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(A07(897, 2, 83));
        byte b = 0;
        String str2 = strArrSplit[0];
        switch (str2.hashCode()) {
            case 3006243:
                String strA07 = A07(936, 4, 118);
                String[] strArr = A02;
                if (strArr[2].length() == strArr[3].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A02;
                strArr2[6] = "URe3HeFimxZDPUOt0d5oLD2A6pzKN2og";
                strArr2[5] = "XxvGV8PZkl56DMpAUShQLpZcYfSVK56v";
                if (str2.equals(strA07)) {
                    b = 2;
                } else {
                    b = -1;
                }
                if (b != 0 || b == 1) {
                    return A04(str, strArrSplit);
                }
                if (b != 2 && b != 3) {
                    return null;
                }
                return A03(str, strArrSplit);
            case 3006244:
                if (str2.equals(A07(940, 4, 89))) {
                    b = 3;
                } else {
                    b = -1;
                }
                if (b != 0) {
                }
                return A04(str, strArrSplit);
            case 3199032:
                if (!str2.equals(A07(953, 4, 29))) {
                    b = -1;
                }
                if (b != 0) {
                }
                return A04(str, strArrSplit);
            case 3214780:
                if (str2.equals(A07(957, 4, 66))) {
                    b = 1;
                } else {
                    b = -1;
                }
                if (b != 0) {
                }
                return A04(str, strArrSplit);
            default:
                b = -1;
                if (b != 0) {
                }
                return A04(str, strArrSplit);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00df, code lost:
    
        if (r0 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e1, code lost:
    
        android.util.Log.w(r4, A07(795, 19, 72) + r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00fd, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0102, code lost:
    
        if (r0 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0112, code lost:
    
        return new android.util.Pair<>(java.lang.Integer.valueOf(r6), java.lang.Integer.valueOf(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> A03(java.lang.String r11, java.lang.String[] r12) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0551Dy.A03(java.lang.String, java.lang.String[]):android.util.Pair");
    }

    public static Pair<Integer, Integer> A04(String str, String[] strArr) {
        int i;
        int length = strArr.length;
        String strA07 = A07(275, 38, 68);
        String strA08 = A07(425, 14, 72);
        if (length < 4) {
            Log.w(strA08, strA07 + str);
            return null;
        }
        Matcher matcher = A08.matcher(strArr[1]);
        if (!matcher.matches()) {
            Log.w(strA08, strA07 + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (A07(53, 1, 82).equals(strGroup)) {
            i = 1;
        } else if (A07(54, 1, 44).equals(strGroup)) {
            i = 2;
        } else {
            Log.w(strA08, A07(862, 29, 62) + strGroup);
            return null;
        }
        Integer num = A07.get(strArr[3]);
        if (num == null) {
            Log.w(strA08, A07(835, 27, 115) + matcher.group(1));
            return null;
        }
        return new Pair<>(Integer.valueOf(i), num);
    }

    public static C0540Dn A05() {
        return A05;
    }

    @Nullable
    public static C0540Dn A06(String str, boolean z) throws C0549Dw {
        List<C0540Dn> listA09 = A09(str, z);
        if (listA09.isEmpty()) {
            return null;
        }
        return listA09.get(0);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x009e A[Catch: Exception -> 0x010f, TRY_ENTER, TryCatch #0 {Exception -> 0x010f, blocks: (B:6:0x0022, B:8:0x002a, B:10:0x0032, B:31:0x008e, B:34:0x009e, B:36:0x00a4, B:40:0x00d5, B:41:0x010b, B:37:0x00cc, B:38:0x00d0), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static ArrayList<C0540Dn> A08(C0548Dv c0548Dv, InterfaceC0550Dx interfaceC0550Dx, String str) throws C0549Dw {
        int i;
        String strA07;
        boolean secure;
        try {
            ArrayList<C0540Dn> arrayList = new ArrayList<>();
            String str2 = c0548Dv.A00;
            int iA62 = interfaceC0550Dx.A62();
            boolean zAE7 = interfaceC0550Dx.AE7();
            for (int i2 = 0; i2 < iA62; i2++) {
                MediaCodecInfo mediaCodecInfoA63 = interfaceC0550Dx.A63(i2);
                String name = mediaCodecInfoA63.getName();
                try {
                    if (A0C(mediaCodecInfoA63, name, zAE7, str)) {
                        for (String str3 : mediaCodecInfoA63.getSupportedTypes()) {
                            if (str3.equalsIgnoreCase(str2)) {
                                try {
                                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoA63.getCapabilitiesForType(str3);
                                    boolean zA8X = interfaceC0550Dx.A8X(str2, capabilitiesForType);
                                    boolean zA0D = A0D(name);
                                    if (zAE7) {
                                        try {
                                            boolean secure2 = c0548Dv.A01;
                                            if (secure2 != zA8X) {
                                                if (!zAE7) {
                                                    try {
                                                        secure = c0548Dv.A01;
                                                        if (!secure) {
                                                            try {
                                                                arrayList.add(C0540Dn.A02(name, str2, capabilitiesForType, zA0D, false));
                                                            } catch (Exception e) {
                                                                e = e;
                                                                i = C0664Il.A02;
                                                                strA07 = A07(425, 14, 72);
                                                                if (i > 23) {
                                                                }
                                                                Log.e(strA07, A07(167, 22, 30) + name + A07(0, 2, 72) + str3 + A07(33, 1, 21));
                                                                throw e;
                                                            }
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        i = C0664Il.A02;
                                                        strA07 = A07(425, 14, 72);
                                                        if (i > 23) {
                                                        }
                                                        Log.e(strA07, A07(167, 22, 30) + name + A07(0, 2, 72) + str3 + A07(33, 1, 21));
                                                        throw e;
                                                    }
                                                }
                                                if (!zAE7 && zA8X) {
                                                    arrayList.add(C0540Dn.A02(name + A07(46, 7, 91), str2, capabilitiesForType, zA0D, true));
                                                    return arrayList;
                                                }
                                            } else {
                                                arrayList.add(C0540Dn.A02(name, str2, capabilitiesForType, zA0D, false));
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            i = C0664Il.A02;
                                            strA07 = A07(425, 14, 72);
                                            if (i > 23 && !arrayList.isEmpty()) {
                                                Log.e(strA07, A07(780, 15, 73) + name + A07(2, 31, 58));
                                            } else {
                                                Log.e(strA07, A07(167, 22, 30) + name + A07(0, 2, 72) + str3 + A07(33, 1, 21));
                                                throw e;
                                            }
                                        }
                                    } else {
                                        if (!zAE7) {
                                            secure = c0548Dv.A01;
                                            if (!secure) {
                                                arrayList.add(C0540Dn.A02(name, str2, capabilitiesForType, zA0D, false));
                                            }
                                        }
                                        if (!zAE7) {
                                            continue;
                                        }
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                }
                            }
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    throw new C0549Dw(e);
                }
            }
            return arrayList;
        } catch (Exception e6) {
            e = e6;
        }
    }

    public static synchronized List<C0540Dn> A09(String str, boolean z) throws C0549Dw {
        C0548Dv c0548Dv = new C0548Dv(str, z);
        List<C0540Dn> list = A06.get(c0548Dv);
        if (list != null) {
            return list;
        }
        InterfaceC0550Dx vm = C0664Il.A02 >= 21 ? new VM(z) : new VN();
        ArrayList<C0540Dn> arrayListA08 = A08(c0548Dv, vm, str);
        if (z && arrayListA08.isEmpty() && 21 <= C0664Il.A02 && C0664Il.A02 <= 23) {
            vm = new VN();
            arrayListA08 = A08(c0548Dv, vm, str);
            if (!arrayListA08.isEmpty()) {
                Log.w(A07(425, 14, 72), A07(374, 51, 107) + str + A07(34, 12, 72) + arrayListA08.get(0).A02);
            }
        }
        if (A07(922, 14, 24).equals(str)) {
            C0548Dv eac3Key = new C0548Dv(A07(912, 10, 114), c0548Dv.A01);
            arrayListA08.addAll(A08(eac3Key, vm, str));
        }
        A0B(arrayListA08);
        List<C0540Dn> listUnmodifiableList = Collections.unmodifiableList(arrayListA08);
        A06.put(c0548Dv, listUnmodifiableList);
        return listUnmodifiableList;
    }

    public static void A0B(List<C0540Dn> list) {
        if (C0664Il.A02 < 26 && list.size() > 1) {
            if (A07(583, 25, 60).equals(list.get(0).A02)) {
                int i = 1;
                while (true) {
                    int size = list.size();
                    String[] strArr = A02;
                    String str = strArr[2];
                    String str2 = strArr[3];
                    int i2 = str.length();
                    if (i2 == str2.length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A02;
                    strArr2[2] = "0x3TFANg8Ut6JiiOQttPnD";
                    strArr2[3] = TtmlNode.TAG_P;
                    if (i < size) {
                        C0540Dn c0540Dn = list.get(i);
                        if (A07(657, 22, 55).equals(c0540Dn.A02)) {
                            list.remove(i);
                            list.add(0, c0540Dn);
                            return;
                        }
                        i++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:112:0x0329  */
    /* JADX WARN: Code duplicated, block: B:114:0x033b  */
    /* JADX WARN: Code duplicated, block: B:116:0x034c  */
    /* JADX WARN: Code duplicated, block: B:118:0x035d  */
    /* JADX WARN: Code duplicated, block: B:98:0x02bc  */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x036c, code lost:
    
        if (A07(769, 5, 127).equals(com.facebook.ads.redexgen.X.C0664Il.A03) != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009b, code lost:
    
        if (A07(364, 10, 38).equals(r8) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x011e, code lost:
    
        if (r3 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x012d, code lost:
    
        if (r3 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x022e, code lost:
    
        if (A07(774, 6, 99).equals(com.facebook.ads.redexgen.X.C0664Il.A03) != false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x028c, code lost:
    
        if (A07(85, 5, 32).equals(com.facebook.ads.redexgen.X.C0664Il.A03) != false) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean A0C(android.media.MediaCodecInfo r7, java.lang.String r8, boolean r9, java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 1106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0551Dy.A0C(android.media.MediaCodecInfo, java.lang.String, boolean, java.lang.String):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    public static boolean A0D(String str) {
        if (C0664Il.A02 <= 22) {
            if (A07(447, 10, 88).equals(C0664Il.A06)) {
                if (!A07(479, 22, 123).equals(str)) {
                }
                return true;
            }
            String str2 = C0664Il.A06;
            String[] strArr = A02;
            if (strArr[6].charAt(20) != strArr[5].charAt(20)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[1] = "WIAIQszHPLNREe1YP7XBIT7";
            strArr2[4] = "";
            if (A07(439, 8, 8).equals(str2)) {
                if (!A07(479, 22, 123).equals(str) || A07(IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE, 29, 119).equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
