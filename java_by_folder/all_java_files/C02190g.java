package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C02190g {
    public static byte[] A00;
    public static final String A01;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{111, 84, 91, 88, 86, 95, Ascii.SUB, 78, 85, Ascii.SUB, 74, 91, 72, 73, 95, Ascii.SUB, 80, 73, 85, 84, Ascii.SUB, 94, 91, 78, 91, Ascii.SUB, 83, 84, Ascii.SUB, 123, 94, 123, 89, 78, 83, 85, 84, 124, 91, 89, 78, 85, 72, 67, Ascii.DC4, 19, Ascii.SYN, 3, Ascii.SYN, 82, 77, 88, 83, 98, 81, 84, 83, 86, 94, 79, 92, 93, 71, SignedBytes.MAX_POWER_OF_TWO, 73, 98, 115, 97, 97, 102, 122, 96, 125, 103, 117, 122, Ascii.CAN, Ascii.US, 4, Ascii.EM, Ascii.SO, 34, 61, 48, 49, 59, Ascii.VT, 33, 38, 56};
    }

    static {
        A03();
        A01 = C02190g.class.getSimpleName();
    }

    @Nullable
    public static AbstractC02180f A00(XT xt, JT jt, String str, Uri uri, Map<String, String> extraData) {
        return A01(xt, jt, str, uri, extraData, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0093  */
    /* JADX WARN: Code duplicated, block: B:22:0x0098  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    @Nullable
    public static AbstractC02180f A01(XT xt, JT jt, String str, Uri uri, Map<String, String> map, boolean z, boolean z2) {
        C02240m c02240mA00;
        byte b;
        int iHashCode;
        if (uri == null || uri.getAuthority() == null) {
            return null;
        }
        String action = uri.getAuthority();
        String queryParameter = uri.getQueryParameter(A02(81, 9, 117));
        String dataJson = A02(45, 4, 86);
        if (!TextUtils.isEmpty(uri.getQueryParameter(dataJson))) {
            try {
                JSONObject jSONObject = new JSONObject(uri.getQueryParameter(dataJson));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String dataJson2 = itKeys.next();
                    try {
                        map.put(dataJson2, jSONObject.getString(dataJson2));
                    } catch (JSONException e) {
                        e = e;
                        xt.A06().A8q(A02(58, 7, 15), C04218m.A1r, new C04228n(e));
                        Log.w(A01, A02(0, 45, 27), e);
                        c02240mA00 = C02240m.A00(jt, ActivityUtils.A00());
                        b = -1;
                        iHashCode = action.hashCode();
                        if (iHashCode != -1458789996) {
                            if (iHashCode != 109770977) {
                                if (iHashCode == 1546100943) {
                                    b = 1;
                                }
                            } else if (action.equals(A02(76, 5, 74))) {
                                b = 0;
                            }
                        } else if (action.equals(A02(65, 11, 51))) {
                            b = 2;
                        }
                        if (b != 0) {
                            if (queryParameter != null) {
                                return null;
                            }
                            return new C0579Fc(xt, jt, str, uri, map, c02240mA00, z);
                        }
                        if (b != 1) {
                            if (b != 2) {
                                return new C1293d7(xt, jt, str, uri);
                            }
                            return new C1294d8(xt, jt, str, uri, map);
                        }
                        if (z2) {
                            return new FV(xt, jt, str, uri, map);
                        }
                        return new FK(xt, jt, str, uri, map, c02240mA00, z);
                    }
                }
            } catch (JSONException e2) {
                e = e2;
            }
        }
        c02240mA00 = C02240m.A00(jt, ActivityUtils.A00());
        b = -1;
        iHashCode = action.hashCode();
        if (iHashCode != -1458789996) {
            if (iHashCode != 109770977) {
                if (iHashCode == 1546100943 && action.equals(A02(49, 9, 28))) {
                    b = 1;
                }
            } else if (action.equals(A02(76, 5, 74))) {
                b = 0;
            }
        } else if (action.equals(A02(65, 11, 51))) {
            b = 2;
        }
        if (b != 0) {
            if (queryParameter != null) {
                return null;
            }
            return new C0579Fc(xt, jt, str, uri, map, c02240mA00, z);
        }
        if (b != 1) {
            if (b != 2) {
                return new C1293d7(xt, jt, str, uri);
            }
            return new C1294d8(xt, jt, str, uri, map);
        }
        if (z2) {
            return new FV(xt, jt, str, uri, map);
        }
        return new FK(xt, jt, str, uri, map, c02240mA00, z);
    }

    public static boolean A04(String str) {
        return A02(76, 5, 74).equalsIgnoreCase(str) || A02(49, 9, 28).equalsIgnoreCase(str);
    }
}
