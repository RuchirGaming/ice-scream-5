package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.95, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AnonymousClass95 {
    public static byte[] A0G;
    public static final AdPlacementType A0H;
    public static final String A0I;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public AdPlacementType A0B;
    public List<AnonymousClass93> A0C;
    public boolean A0D;
    public boolean A0E;
    public final long A0F = System.currentTimeMillis();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0058  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public AnonymousClass95(Map<String, String> map) {
        byte b;
        this.A01 = -1;
        this.A00 = -1;
        this.A0B = A0H;
        this.A03 = 1;
        this.A0A = 0;
        this.A04 = 0;
        this.A05 = 20;
        this.A08 = 0;
        this.A09 = 1000;
        this.A06 = 10000;
        this.A07 = 200;
        this.A02 = 3600;
        this.A0D = false;
        this.A0E = false;
        this.A0C = null;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            switch (key.hashCode()) {
                case -1899431321:
                    if (key.equals(A01(55, 18, 70))) {
                        b = Ascii.CR;
                    } else {
                        b = -1;
                    }
                    break;
                case -1561601017:
                    if (key.equals(A01(PsExtractor.PRIVATE_STREAM_1, 17, 75))) {
                        b = 4;
                    } else {
                        b = -1;
                    }
                    break;
                case -856794442:
                    if (key.equals(A01(283, 26, 70))) {
                        b = Ascii.VT;
                    } else {
                        b = -1;
                    }
                    break;
                case -726276175:
                    if (key.equals(A01(206, 15, 104))) {
                        b = Ascii.FF;
                    } else {
                        b = -1;
                    }
                    break;
                case -634541425:
                    if (key.equals(A01(73, 32, 35))) {
                        b = 5;
                    } else {
                        b = -1;
                    }
                    break;
                case -553208868:
                    if (key.equals(A01(46, 9, 62))) {
                        b = 6;
                    } else {
                        b = -1;
                    }
                    break;
                case 3575610:
                    if (key.equals(A01(221, 4, 35))) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    break;
                case 700812481:
                    if (key.equals(A01(105, 26, 17))) {
                        b = 1;
                    } else {
                        b = -1;
                    }
                    break;
                case 858630459:
                    if (key.equals(A01(309, 24, 113))) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    break;
                case 986744879:
                    if (key.equals(A01(225, 27, 93))) {
                        b = Ascii.SO;
                    } else {
                        b = -1;
                    }
                    break;
                case 1085444827:
                    if (key.equals(A01(182, 7, 94))) {
                        b = 3;
                    } else {
                        b = -1;
                    }
                    break;
                case 1183549815:
                    if (key.equals(A01(252, 31, 68))) {
                        b = 10;
                    } else {
                        b = -1;
                    }
                    break;
                case 1230806061:
                    if (key.equals(A01(131, 20, 73))) {
                        b = 7;
                    } else {
                        b = -1;
                    }
                    break;
                case 1503616961:
                    if (key.equals(A01(151, 16, 73))) {
                        b = 9;
                    } else {
                        b = -1;
                    }
                    break;
                case 2002133996:
                    if (key.equals(A01(167, 15, 64))) {
                        b = 8;
                    } else {
                        b = -1;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    this.A0B = AdPlacementType.fromString(entry.getValue());
                    break;
                case 1:
                    this.A03 = Integer.parseInt(entry.getValue());
                    break;
                case 2:
                    this.A0A = Integer.parseInt(entry.getValue());
                    break;
                case 3:
                    this.A04 = Integer.parseInt(entry.getValue());
                    break;
                case 4:
                    this.A05 = Integer.parseInt(entry.getValue());
                    break;
                case 5:
                    this.A02 = Integer.parseInt(entry.getValue());
                    break;
                case 6:
                    this.A0D = Boolean.valueOf(entry.getValue()).booleanValue();
                    break;
                case 7:
                    this.A0E = Boolean.valueOf(entry.getValue()).booleanValue();
                    break;
                case 8:
                    this.A01 = Integer.parseInt(entry.getValue());
                    break;
                case 9:
                    this.A00 = Integer.parseInt(entry.getValue());
                    break;
                case 10:
                    this.A08 = Integer.parseInt(entry.getValue());
                    break;
                case 11:
                    this.A09 = Integer.parseInt(entry.getValue());
                    break;
                case 12:
                    this.A06 = Integer.parseInt(entry.getValue());
                    break;
                case 13:
                    this.A0C = AnonymousClass93.A01(entry.getValue());
                    try {
                        CookieManager cookieManager = CookieManager.getInstance();
                        boolean zAcceptCookie = cookieManager.acceptCookie();
                        cookieManager.setAcceptCookie(true);
                        for (AnonymousClass93 anonymousClass93 : this.A0C) {
                            if (anonymousClass93.A04()) {
                                cookieManager.setCookie(anonymousClass93.A01, anonymousClass93.A00 + A01(24, 1, 3) + anonymousClass93.A02 + A01(0, 8, 102) + anonymousClass93.A01 + A01(8, 9, 87) + anonymousClass93.A03() + A01(17, 7, 72));
                            }
                        }
                        if (Build.VERSION.SDK_INT < 21) {
                            CookieSyncManager.getInstance().startSync();
                        }
                        cookieManager.setAcceptCookie(zAcceptCookie);
                    } catch (Exception e) {
                        Log.w(A0I, A01(25, 21, 59), e);
                    }
                    break;
                case 14:
                    try {
                        this.A07 = Integer.parseInt(entry.getValue());
                    } catch (NumberFormatException unused) {
                        this.A07 = 200;
                    }
                    break;
            }
        }
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0G = new byte[]{47, 80, 123, 121, 117, 125, 122, 41, Ascii.RS, 96, 93, 85, 76, 87, SignedBytes.MAX_POWER_OF_TWO, 86, Ascii.CAN, 1, 74, 91, 78, 82, 7, Ascii.NAK, 76, Ascii.SI, 40, 32, 37, 44, 45, 105, 61, 38, 105, 58, 44, 61, 105, 42, 38, 38, 34, 32, 44, 103, 47, 45, 47, 36, 41, 45, 46, 32, 41, 87, 91, 90, 66, 107, SignedBytes.MAX_POWER_OF_TWO, 70, 85, 87, 95, 93, 90, 83, 107, 80, 85, SignedBytes.MAX_POWER_OF_TWO, 85, 56, 63, 39, 48, 61, 56, 53, 48, 37, 56, 62, 63, Ascii.SO, 53, 36, 35, 48, 37, 56, 62, 63, Ascii.SO, 56, 63, Ascii.SO, 34, 52, 50, 62, 63, 53, 34, Ascii.SO, 10, Ascii.CR, 60, Ascii.NAK, 10, 6, Ascii.DC4, 2, 1, 10, Ascii.SI, 10, Ascii.ETB, Ascii.SUB, 60, 19, 6, 17, 0, 6, Ascii.CR, Ascii.ETB, 2, 4, 6, 84, 85, 72, 82, 79, 94, 100, 90, 95, 100, 94, 67, 75, 94, 73, 82, 94, 85, 88, 94, 75, 87, 90, 88, 94, 86, 94, 85, 79, 100, 83, 94, 82, 92, 83, 79, 66, 94, 83, 81, 87, 95, 87, 92, 70, 109, 69, 91, 86, 70, 90, 94, 73, 74, 94, 73, 95, 68, 75, 92, 95, 75, 92, 74, 81, 102, 77, 81, 75, 92, 74, 81, 86, 85, 93, 104, 127, 107, 111, 127, 105, 110, 69, 110, 115, 119, 127, 117, 111, 110, 37, 40, 33, 52, 89, 70, 75, 74, SignedBytes.MAX_POWER_OF_TWO, 112, 91, 70, 66, 74, 112, 95, SignedBytes.MAX_POWER_OF_TWO, 67, 67, 70, 65, 72, 112, 70, 65, 91, 74, 93, 89, 78, 67, SignedBytes.MAX_POWER_OF_TWO, 95, 83, 65, 87, 84, 95, 90, 95, 66, 79, 105, 85, 94, 83, 85, 93, 105, 95, 88, 95, 66, 95, 87, 90, 105, 82, 83, 90, 87, 79, 66, 93, 81, 67, 85, 86, 93, 88, 93, SignedBytes.MAX_POWER_OF_TWO, 77, 107, 87, 92, 81, 87, 95, 107, 93, 90, SignedBytes.MAX_POWER_OF_TWO, 81, 70, 66, 85, 88, 117, 106, 102, 116, 98, 97, 106, 111, 106, 119, 122, 92, 96, 107, 102, 96, 104, 92, 119, 106, 96, 104, 102, 113};
    }

    static {
        A02();
        A0I = AnonymousClass95.class.getSimpleName();
        A0H = AdPlacementType.UNKNOWN;
    }

    public static AnonymousClass95 A00(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, String.valueOf(jSONObject.opt(next)));
        }
        return new AnonymousClass95(map);
    }

    public final int A03() {
        return this.A02 * 1000;
    }

    public final int A04() {
        return this.A03;
    }

    public final int A05() {
        return this.A06;
    }

    public final int A06() {
        return this.A07;
    }

    public final int A07() {
        return this.A08;
    }

    public final int A08() {
        return this.A09;
    }

    public final int A09() {
        return this.A0A;
    }

    public final long A0A() {
        return this.A04 * 1000;
    }

    public final long A0B() {
        return this.A05 * 1000;
    }

    public final long A0C() {
        return this.A0F;
    }

    public final AdPlacementType A0D() {
        return this.A0B;
    }

    public final boolean A0E() {
        return this.A0D;
    }

    public final boolean A0F() {
        return this.A0E;
    }
}
