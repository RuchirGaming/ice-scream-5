package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1284cy implements InterfaceC02210i, InterfaceC02250n {
    public static byte[] A0e;
    public static String[] A0f = {"OTBhn", "woE0GsYsDC", "jJJsRhZ6eh", "RbmDZKGZyk", "MbYnCV2deeCvNEpfUSPgn7RvJuamywdV", "va4Mi1JJiq4w08mNkhVxy34L1bzftr4W", "QQZqW8pW387BdDH3gcXSwYVoWAeaIxNz", "E72k8"};
    public static final String A0g;
    public int A00;
    public int A01;
    public int A03;
    public int A04;
    public int A05;
    public int A07;
    public int A08;
    public long A09;
    public Uri A0A;
    public EnumC02200h A0B;
    public AnonymousClass11 A0C;
    public AnonymousClass16 A0D;
    public XT A0E;

    @Nullable
    public JT A0F;
    public InterfaceC0693Jq A0G;
    public C0694Jr A0H;
    public C0694Jr A0I;
    public C0694Jr A0J;
    public C0695Js A0K;
    public EnumC0699Jw A0L;
    public String A0M;
    public String A0N;

    @Nullable
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public Collection<String> A0T;
    public List<C0939Tj> A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public HashMap<String, String> A0U = new HashMap<>();
    public int A06 = 200;
    public int A02 = -1;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0e, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A0e = new byte[]{124, 89, 126, 85, 82, 84, 94, 88, 78, 95, 122, 127, 110, 106, 123, 108, 62, 127, 114, 108, 123, 127, 122, 103, 62, 114, 113, 127, 122, 123, 122, 62, 122, 127, 106, 127, 106, 94, 79, 66, 78, 69, 72, 78, Ascii.VT, 101, 78, 95, 92, 68, 89, SignedBytes.MAX_POWER_OF_TWO, Ascii.VT, 103, 68, 74, 79, 78, 79, 43, 4, 1, Ascii.VT, 3, 72, 0, 9, Ascii.CAN, Ascii.CAN, Ascii.CR, 6, Ascii.CR, Ascii.FF, 72, 7, 6, 72, 4, 7, Ascii.VT, 3, Ascii.ESC, Ascii.VT, Ascii.SUB, Ascii.CR, Ascii.CR, 6, 72, 9, Ascii.FF, 96, 79, 74, SignedBytes.MAX_POWER_OF_TWO, 72, 3, 79, 76, 68, 68, 70, 71, Ascii.DLE, 39, 39, 58, 39, 117, 48, 45, 48, 54, 32, 33, 60, 59, 50, 117, 52, 54, 33, 60, 58, 59, 106, 81, 94, 93, 83, 90, Ascii.US, 75, 80, Ascii.US, 79, 94, 77, 76, 90, Ascii.US, 92, 94, 77, 80, 74, 76, 90, 83, Ascii.US, 91, 94, 75, 94, 17, 34, 39, Ascii.FS, 32, 43, 44, 42, 32, 38, 48, Ascii.FS, 42, 32, 44, 45, 85, 80, 107, 87, 92, 91, 93, 87, 81, 71, 107, 88, 93, 90, 95, 107, 65, 70, 88, 93, 88, 99, 72, 78, 93, 82, 79, 80, 93, 72, 85, 83, 82, 3, 6, Ascii.DC4, 7, Ascii.DLE, Ascii.SYN, Ascii.VT, 17, 7, Ascii.DLE, 61, Ascii.FF, 3, Ascii.SI, 7, 73, 70, 119, 68, 71, 79, 71, 119, 92, 81, 88, 77, 0, Ascii.CR, 6, Ascii.ESC, Ascii.GS, Ascii.US, Ascii.DC2, Ascii.DC2, 33, 10, 17, 33, Ascii.US, Ascii.GS, 10, Ascii.ETB, 17, Ascii.DLE, 50, 48, 35, 53, 50, 63, 37, 79, 77, 94, 72, 69, 66, 72, 62, 60, 47, 50, 40, 46, 56, 49, Ascii.DC2, Ascii.RS, Ascii.US, 5, Ascii.DLE, Ascii.CAN, Ascii.US, Ascii.DC4, 3, 46, 7, Ascii.CAN, Ascii.DC4, 6, Ascii.DLE, 19, Ascii.CAN, Ascii.GS, Ascii.CAN, 5, 8, 46, Ascii.DC2, Ascii.EM, Ascii.DC4, Ascii.DC2, Ascii.SUB, 46, Ascii.CAN, Ascii.US, 5, Ascii.DC4, 3, 7, Ascii.DLE, Ascii.GS, 6, 10, Ascii.VT, 17, 4, Ascii.FF, Ascii.VT, 0, Ascii.ETB, 58, 19, Ascii.FF, 0, Ascii.DC2, 4, 7, Ascii.FF, 9, Ascii.FF, 17, Ascii.FS, 58, 0, Ascii.VT, 4, 7, 9, 0, 1, 7, Ascii.DLE, 36, 37, 52, 37, 35, 52, 41, 47, 46, Ascii.US, 51, 52, 50, 41, 46, 39, 51, 123, 112, 127, 124, 114, 123, 65, 109, 112, 127, 110, 109, 118, 113, 106, 65, 114, 113, 121, Ascii.DC2, Ascii.EM, Ascii.SYN, Ascii.NAK, Ascii.ESC, Ascii.DC2, 40, 1, Ascii.RS, Ascii.DC2, 0, 40, Ascii.ESC, Ascii.CAN, Ascii.DLE, 39, 44, 33, 48, 59, 50, 54, 39, 38, Ascii.GS, 33, 50, 47, 33, 37, 38, 35, Ascii.CAN, 36, 40, 42, 42, 38, 41, 35, 79, 66, 70, 67, 75, 78, 73, 66, 69, 79, 67, 66, 102, 98, 110, 104, 106, Ascii.EM, Ascii.RS, 6, 17, Ascii.FS, Ascii.EM, Ascii.DC4, 17, 4, Ascii.EM, Ascii.US, Ascii.RS, 47, Ascii.DC2, Ascii.NAK, Ascii.CAN, 17, 6, Ascii.EM, Ascii.US, 2, 71, 66, 69, SignedBytes.MAX_POWER_OF_TWO, 116, 79, 78, 88, 72, 89, 66, 91, 95, 66, 68, 69, Ascii.US, Ascii.SO, Ascii.GS, Ascii.FS, 6, 1, 8, 75, 90, 78, 72, 94, 100, 79, 73, 90, 85, 72, 87, 90, 79, 82, 84, 85, 73, 85, 88, SignedBytes.MAX_POWER_OF_TWO, 102, 77, 75, 88, 87, 74, 85, 88, 77, 80, 86, 87, 73, 75, 86, 84, 86, 77, 92, 93, 102, 77, 75, 88, 87, 74, 85, 88, 77, 80, 86, 87, 0, Ascii.ETB, 3, 7, Ascii.ETB, 1, 6, 45, Ascii.ESC, Ascii.SYN, 110, 115, 124, 109, 110, 117, 114, 105, 54, 43, 36, 53, 54, 45, 42, 49, Ascii.SUB, 38, 42, 40, 53, 55, 32, 54, 54, Ascii.SUB, 52, 48, 36, 41, 44, 49, 60, 4, Ascii.EM, Ascii.SYN, 7, 4, Ascii.US, Ascii.CAN, 3, 40, Ascii.ESC, Ascii.CAN, Ascii.DLE, 40, 19, Ascii.DC2, Ascii.ESC, Ascii.SYN, Ascii.SO, 40, 4, Ascii.DC2, Ascii.DC4, Ascii.CAN, Ascii.EM, 19, 112, 108, 96, 106, 98, 111, 92, 96, 108, 109, 119, 102, 123, 119, 5, 6, Ascii.EM, Ascii.CAN, 5, Ascii.EM, 4, 19, Ascii.DC2, 41, 2, 4, Ascii.ETB, Ascii.CAN, 5, Ascii.SUB, Ascii.ETB, 2, Ascii.US, Ascii.EM, Ascii.CAN, 39, 32, 53, 38, Ascii.VT, 38, 53, 32, 61, 58, 51, 34, 36, 51, 37, 56, 37, 61, 52, 42, 55, 42, 50, 59, 72, 78, 88, 89, 98, 79, 88, 77, 82, 79, 73, 98, 72, 79, 81, 121, 102, 107, 106, 96, 80, 110, 122, 123, 96, 127, 99, 110, 118, 80, 106, 97, 110, 109, 99, 106, 107, Ascii.FF, 19, Ascii.RS, Ascii.US, Ascii.NAK, 37, Ascii.ETB, 10, Ascii.RS, 36, 59, 54, 55, 61, Ascii.CR, 34, 32, 55, 62, 61, 51, 54, Ascii.CR, 33, 59, 40, 55, Ascii.CR, 48, 43, 38, 55, 33, 107, 116, 121, 120, 114, 66, 104, 111, 113, 59, 36, 40, 58, 105, 118, 122, 104, 126, 125, 118, 115, 118, 107, 102, SignedBytes.MAX_POWER_OF_TWO, 124, 119, 122, 124, 116, SignedBytes.MAX_POWER_OF_TWO, 118, 113, 118, 107, 118, 126, 115, SignedBytes.MAX_POWER_OF_TWO, 123, 122, 115, 126, 102, 87, 72, 68, 86, SignedBytes.MAX_POWER_OF_TWO, 67, 72, 77, 72, 85, 88, 126, 66, 73, 68, 66, 74, 126, 72, 79, 85, 68, 83, 87, SignedBytes.MAX_POWER_OF_TWO, 77};
    }

    static {
        A05();
        A0g = C1284cy.class.getSimpleName();
    }

    private Map<String, String> A03(Map<String, String> map) {
        HashMap map2 = new HashMap();
        String strA01 = A01(732, 4, 39);
        if (map.containsKey(strA01)) {
            map2.put(strA01, map.get(strA01));
        }
        String strA02 = A01(536, 8, 119);
        if (map.containsKey(strA02)) {
            map2.put(strA02, map.get(strA02));
        }
        return map2;
    }

    private void A04() {
        if (!this.A0a) {
            JT jt = this.A0F;
            if (A0f[2].length() != 10) {
                throw new RuntimeException();
            }
            A0f[5] = "8ArINtb0xmmgo9NmELWQk3NiIhKYvaDc";
            if (jt != null) {
                jt.ACv(this.A0Q);
            }
            this.A0a = true;
        }
    }

    private void A06(XT xt, JSONObject jSONObject, JT jt, String str, int i, int i2) {
        this.A0d = true;
        this.A0E = xt;
        this.A0F = jt;
        this.A02 = i;
        this.A01 = i2;
        A08(jSONObject, str);
    }

    private void A07(Map<String, String> map, Map<String, String> map2) {
        try {
            Map<String, String> urlParams = A03(map);
            new Handler().postDelayed(new C1285cz(this, map2, urlParams), this.A05 * 1000);
        } catch (Exception unused) {
        }
    }

    private void A08(JSONObject jSONObject, String str) {
        if (!this.A0X) {
            if (jSONObject == null) {
                return;
            }
            LN.A02(this.A0E, A01(36, 23, 65));
            this.A0N = str;
            this.A0P = jSONObject.optString(A01(IronSourceError.ERROR_CAPPED_PER_SESSION, 10, 24));
            this.A00 = jSONObject.optInt(A01(217, 12, 66), 0);
            this.A0O = jSONObject.optString(A01(387, 13, 40));
            String strA02 = C0729Le.A02(jSONObject, A01(400, 12, 45));
            this.A0A = TextUtils.isEmpty(strA02) ? null : Uri.parse(strA02);
            String[] strArr = new String[12];
            strArr[0] = A01(202, 15, 8);
            strArr[1] = A01(648, 5, 52);
            strArr[2] = A01(640, 8, 59);
            strArr[3] = A01(412, 8, 77);
            strArr[4] = A01(229, 4, 8);
            strArr[5] = A01(594, 14, 105);
            String[] strArr2 = A0f;
            if (strArr2[1].length() == strArr2[3].length()) {
                String[] strArr3 = A0f;
                strArr3[0] = "EgjH3";
                strArr3[7] = "aXmwT";
                strArr[6] = A01(450, 16, 65);
                strArr[7] = A01(608, 21, 28);
                strArr[8] = A01(TsExtractor.TS_PACKET_SIZE, 14, 86);
                strArr[9] = A01(IronSourceError.ERROR_CODE_INVALID_KEY_VALUE, 20, 83);
                strArr[10] = A01(490, 16, 83);
                strArr[11] = A01(473, 17, 81);
                for (String str2 : strArr) {
                    HashMap<String, String> map = this.A0U;
                    String key = C0729Le.A02(jSONObject, str2);
                    map.put(str2, key);
                    if (A0f[4].charAt(15) == 'f') {
                        A0f[5] = "eWhcqXkmKwACVp6tQL5WW3qntxITuvc7";
                    }
                }
                String strA01 = A01(233, 14, 20);
                String strA03 = C0729Le.A02(jSONObject, strA01);
                if (!TextUtils.isEmpty(strA03)) {
                    HashMap<String, String> map2 = this.A0U;
                    if (A0f[6].charAt(13) != 'D') {
                        A0f[6] = "fJLCRXTMzJxf7DhTFL7Dp6MTDwlQmm1t";
                        map2.put(strA01, strA03);
                    } else {
                        A0f[2] = "EZfL37EHMq";
                        map2.put(strA01, strA03);
                    }
                }
                this.A0D = C1267ch.A02(jSONObject, this.A0E);
                String callToAction = A01(420, 4, 70);
                this.A0I = C0694Jr.A00(jSONObject.optJSONObject(callToAction));
                String callToAction2 = A01(424, 5, 101);
                this.A0J = C0694Jr.A00(jSONObject.optJSONObject(callToAction2));
                String callToAction3 = A01(629, 11, 62);
                this.A0K = C0695Js.A00(jSONObject.optJSONObject(callToAction3));
                String callToAction4 = A01(653, 15, 87);
                this.A0Q = C0729Le.A02(jSONObject, callToAction4);
                String callToAction5 = A01(372, 15, 29);
                this.A0b = jSONObject.optBoolean(callToAction5);
                String callToAction6 = A01(353, 19, 116);
                this.A0c = jSONObject.optBoolean(callToAction6);
                String callToAction7 = A01(569, 25, 29);
                this.A05 = jSONObject.optInt(callToAction7, 4);
                String callToAction8 = A01(544, 25, 47);
                this.A04 = jSONObject.optInt(callToAction8, 0);
                String callToAction9 = A01(736, 31, 117);
                this.A07 = jSONObject.optInt(callToAction9, 0);
                String callToAction10 = A01(767, 26, 75);
                this.A08 = jSONObject.optInt(callToAction10, 1000);
                String callToAction11 = A01(154, 15, 41);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(callToAction11);
                if (jSONObjectOptJSONObject != null) {
                    this.A0H = C0694Jr.A00(jSONObjectOptJSONObject);
                }
                String callToAction12 = A01(169, 19, 94);
                this.A0M = C0729Le.A02(jSONObject, callToAction12);
                String callToAction13 = A01(429, 21, 26);
                this.A0B = EnumC02200h.A00(jSONObject.optString(callToAction13));
                JSONArray jSONArray = null;
                try {
                    String callToAction14 = A01(336, 17, 42);
                    jSONArray = new JSONArray(jSONObject.optString(callToAction14));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                this.A0T = C02220j.A01(jSONArray);
                String callToAction15 = A01(723, 9, 119);
                this.A0S = C0729Le.A02(jSONObject, callToAction15);
                String callToAction16 = A01(699, 24, 56);
                this.A09 = jSONObject.optLong(callToAction16, -1L);
                String callToAction17 = A01(690, 9, 16);
                this.A0R = C0729Le.A02(jSONObject, callToAction17);
                String strA04 = A01(668, 22, 101);
                if (!jSONObject.has(strA04)) {
                    this.A0L = EnumC0699Jw.A03;
                } else {
                    this.A0L = jSONObject.optBoolean(strA04) ? EnumC0699Jw.A05 : EnumC0699Jw.A04;
                }
                String callToAction18 = A01(IronSourceConstants.OFFERWALL_OPENED, 29, 15);
                this.A0W = jSONObject.optBoolean(callToAction18);
                String callToAction19 = A01(269, 36, 27);
                this.A03 = jSONObject.optInt(callToAction19, 100);
                try {
                    String callToAction20 = A01(261, 8, 55);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(callToAction20);
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        int length = jSONArrayOptJSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i = 0; i < length; i++) {
                            C1284cy c1284cy = new C1284cy();
                            c1284cy.A06(this.A0E, jSONArrayOptJSONArray.getJSONObject(i), this.A0F, this.A0N, i, length);
                            arrayList.add(new C0939Tj(this.A0E, c1284cy, (AnonymousClass95) null, this.A0G));
                        }
                        this.A0V = arrayList;
                    }
                } catch (JSONException e2) {
                    this.A0E.A06().A8q(A01(466, 7, 5), C04218m.A1y, new C04228n(e2));
                    Log.e(A0g, A01(124, 30, 85), e2);
                }
                this.A0X = true;
                this.A0Y = A09();
                return;
            }
            throw new RuntimeException();
        }
        throw new IllegalStateException(A01(9, 27, 116));
    }

    private boolean A09() {
        if (((!this.A0d && !TextUtils.isEmpty(this.A0U.get(A01(202, 15, 8)))) || (!TextUtils.isEmpty(this.A0U.get(A01(648, 5, 52))) && this.A0d)) && (this.A0I != null || this.A0d)) {
            C0694Jr c0694Jr = this.A0J;
            if (A0f[2].length() != 10) {
                throw new RuntimeException();
            }
            A0f[6] = "coz4LHwVNN2LSDndRSBnj9WvwXuRM5HO";
            if (c0694Jr != null || A75() == AdPlacementType.NATIVE_BANNER) {
                return true;
            }
        }
        return false;
    }

    public final int A0A() {
        return this.A00;
    }

    public final int A0B() {
        return this.A01;
    }

    public final int A0C() {
        return this.A02;
    }

    public final int A0D() {
        return this.A03;
    }

    public final int A0E() {
        int i = this.A04;
        if (i < 0 || i > 100) {
            return 0;
        }
        return i;
    }

    public final int A0F() {
        return this.A06;
    }

    public final int A0G() {
        return this.A07;
    }

    public final int A0H() {
        return this.A08;
    }

    public final AnonymousClass16 A0I() {
        return this.A0D;
    }

    public final C0694Jr A0J() {
        if (!A0h()) {
            return null;
        }
        return this.A0H;
    }

    public final C0694Jr A0K() {
        if (!A0h()) {
            return null;
        }
        return this.A0J;
    }

    public final C0694Jr A0L() {
        if (!A0h()) {
            return null;
        }
        return this.A0I;
    }

    public final C0695Js A0M() {
        if (!A0h()) {
            return null;
        }
        A04();
        return this.A0K;
    }

    public final EnumC0699Jw A0N() {
        if (!A0h()) {
            return EnumC0699Jw.A03;
        }
        return this.A0L;
    }

    public final Long A0O() {
        if (!A0h()) {
            return -1L;
        }
        return Long.valueOf(this.A09);
    }

    public final String A0P() {
        if (!A0h()) {
            return null;
        }
        A04();
        return C0742Lr.A01(this.A0U.get(A01(229, 4, 8)));
    }

    public final String A0Q() {
        if (!A0h()) {
            return null;
        }
        return this.A0M;
    }

    public final String A0R() {
        if (A0h()) {
            return A01(0, 9, 87);
        }
        if (A0f[6].charAt(13) != 'D') {
            throw new RuntimeException();
        }
        A0f[4] = "6LnlrboEXfVkWbJfSSNj7sObvXF9GrkL";
        return null;
    }

    public final String A0S() {
        return this.A0P;
    }

    public final String A0T() {
        if (!A0h()) {
            return null;
        }
        return this.A0R;
    }

    public final String A0U() {
        if (!A0h()) {
            return null;
        }
        return this.A0S;
    }

    @Nullable
    public final String A0V(String str) {
        if (!A0h()) {
            return null;
        }
        A04();
        return this.A0U.get(str);
    }

    public final List<C0939Tj> A0W() {
        if (!A0h()) {
            return null;
        }
        return this.A0V;
    }

    public final void A0X() {
        Iterator<C0939Tj> it;
        List<C0939Tj> list = this.A0V;
        if (list == null) {
            return;
        }
        boolean zIsEmpty = list.isEmpty();
        if (A0f[6].charAt(13) != 'D') {
            throw new RuntimeException();
        }
        A0f[6] = "kj4WnsmCok25qDrlf1kxSYggARLvW33C";
        if (!zIsEmpty) {
            List<C0939Tj> list2 = this.A0V;
            if (A0f[2].length() != 10) {
                it = list2.iterator();
            } else {
                A0f[2] = "wGXHpE1nya";
                it = list2.iterator();
            }
            while (true) {
                boolean zHasNext = it.hasNext();
                if (A0f[2].length() != 10) {
                    A0f[6] = "0lb5BUzW8n1EJDWyWAqaA7d0lZJNpkzV";
                    if (!zHasNext) {
                        return;
                    }
                } else {
                    A0f[5] = "QJQdkpg5cmGOeaue26HVF3aLtsB2qwfM";
                    if (!zHasNext) {
                        return;
                    }
                }
                C0939Tj internalNativeAd = it.next();
                internalNativeAd.unregisterView();
            }
        }
    }

    public final void A0Y(AnonymousClass11 anonymousClass11) {
        this.A0C = anonymousClass11;
    }

    public final void A0Z(XT xt, AnonymousClass11 anonymousClass11, JT jt, C02531p c02531p, InterfaceC0693Jq interfaceC0693Jq) {
        int iA06;
        this.A0E = xt;
        this.A0C = anonymousClass11;
        this.A0F = jt;
        this.A0G = interfaceC0693Jq;
        JSONObject jSONObjectA03 = c02531p.A03();
        AnonymousClass95 anonymousClass95A01 = c02531p.A01();
        if (anonymousClass95A01 != null) {
            iA06 = anonymousClass95A01.A06();
        } else {
            iA06 = 200;
        }
        this.A06 = iA06;
        A08(jSONObjectA03, C0729Le.A02(jSONObjectA03, A01(334, 2, 14)));
        if (C02220j.A03(xt, this, jt)) {
            xt.A0D().A3z();
            anonymousClass11.ABP(this, K3.A00(AdErrorType.NO_FILL));
        } else if (anonymousClass11 != null) {
            anonymousClass11.ABM(this);
        }
    }

    public final void A0a(Map<String, String> urlParams) {
        if (!A0h()) {
            return;
        }
        if (JD.A1I(this.A0E) && M6.A03(urlParams)) {
            String str = A0g;
            if (A0f[4].charAt(15) != 'f') {
                throw new RuntimeException();
            }
            A0f[6] = "D3JUlaax70Z19DqZX7Vx94n8SobUQcIP";
            Log.e(str, A01(59, 31, 2));
            return;
        }
        HashMap map = new HashMap();
        if (urlParams != null) {
            map.putAll(urlParams);
        }
        LN.A02(this.A0E, A01(90, 12, 73));
        AnonymousClass11 anonymousClass11 = this.A0C;
        if (anonymousClass11 != null) {
            anonymousClass11.ABL(this);
        }
        if (this.A0d) {
            map.put(A01(254, 7, 70), String.valueOf(this.A02));
            map.put(A01(247, 7, 59), String.valueOf(this.A01));
        }
        AbstractC02180f adAction = C02190g.A00(this.A0E, this.A0F, this.A0N, this.A0A, map);
        if (adAction != null) {
            try {
                adAction.A0B();
            } catch (Exception e) {
                Log.e(A0g, A01(102, 22, 63), e);
            }
        }
    }

    public final void A0b(Map<String, String> map) {
        JT jt = this.A0F;
        if (jt != null) {
            jt.A8m(this.A0N, map);
        }
    }

    public final void A0c(Map<String, String> map) {
        if (A0h() && !this.A0Z) {
            AnonymousClass11 anonymousClass11 = this.A0C;
            if (anonymousClass11 != null) {
                anonymousClass11.ABN(this);
            }
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            if (this.A0d) {
                map2.put(A01(254, 7, 70), String.valueOf(this.A02));
                map2.put(A01(247, 7, 59), String.valueOf(this.A01));
            }
            if (!TextUtils.isEmpty(A61()) && this.A0F != null) {
                if (!this.A0d) {
                    this.A0E.A0D().A2Y();
                    AnonymousClass26.A00(this.A0O);
                }
                this.A0F.A8v(A61(), map2);
            }
            if (A0k() || A0l()) {
                A07(map, map2);
            }
            this.A0Z = true;
        }
    }

    public final void A0d(Map<String, String> map) {
        JT jt = this.A0F;
        if (jt != null) {
            jt.A9D(this.A0N, map);
        }
    }

    public final void A0e(Map<String, String> map) {
        JT jt = this.A0F;
        if (jt != null) {
            jt.A9E(this.A0N, map);
        }
    }

    public final boolean A0f() {
        return true;
    }

    public final boolean A0g() {
        return A0h() && this.A0A != null;
    }

    public final boolean A0h() {
        return this.A0X && this.A0Y;
    }

    public final boolean A0i() {
        return this.A0W;
    }

    public final boolean A0j() {
        return this.A0d;
    }

    public final boolean A0k() {
        if (JD.A0x(this.A0E) && A0h()) {
            boolean z = this.A0b;
            if (A0f[4].charAt(15) != 'f') {
                throw new RuntimeException();
            }
            A0f[6] = "hsrOxssvGH6abDOIeI9T6FJFSNjQSl4a";
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final boolean A0l() {
        if (JD.A0x(this.A0E) && A0h()) {
            boolean z = this.A0c;
            String[] strArr = A0f;
            if (strArr[0].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A0f[2] = "qputmJyOXU";
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02210i
    public final String A61() {
        return this.A0N;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02210i
    public final Collection<String> A6K() {
        return this.A0T;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02210i
    public final EnumC02200h A6l() {
        return this.A0B;
    }

    public AdPlacementType A75() {
        return AdPlacementType.NATIVE;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02250n
    public final void onDestroy() {
    }
}
