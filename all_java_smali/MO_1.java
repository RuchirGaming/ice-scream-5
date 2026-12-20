package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class MO {
    public static byte[] A01;
    public final Context A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 90);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-2, Ascii.FS, Ascii.RS, Ascii.DLE, 41, Ascii.VT, Ascii.SYN, 33, Ascii.VT, 35, Ascii.GS, 41, Ascii.GS, Ascii.DC2, Ascii.EM, 33, 39, 41, Ascii.ESC, 52, 33, Ascii.SYN, 40, 41, 52, Ascii.SYN, 41, 41, Ascii.SUB, 34, 37, 41, 40, 34, 36, Ascii.SYN, 47, Ascii.FS, 17, 35, 36, 47, 17, 36, 36, Ascii.NAK, Ascii.GS, 32, 36, 47, 36, Ascii.EM, Ascii.GS, Ascii.NAK, Ascii.SUB, Ascii.FS, Ascii.SO, 39, Ascii.DC4, 9, Ascii.ESC, Ascii.FS, 39, Ascii.SUB, Ascii.CR, Ascii.ESC, Ascii.GS, Ascii.DC4, Ascii.FS, 39, Ascii.VT, Ascii.ETB, Ascii.FF, Ascii.CR, -38, -27, -16, -38, -14, -20};
    }

    public MO(Context context) {
        this.A00 = context;
    }

    private void A02(StringBuilder sb) {
        int i = 0;
        int lastIndex = 0;
        while (true) {
            int iIndexOf = sb.indexOf(A00(0, 1, 120), i);
            if (iIndexOf != -1) {
                lastIndex++;
                if (lastIndex == 5) {
                    sb.delete(iIndexOf, sb.length());
                    return;
                }
                i = iIndexOf + 1;
            } else {
                return;
            }
        }
    }

    public final void A03(String str) {
        SharedPreferences sharedPreferencesA00 = C0708Kg.A00(this.A00);
        String strA00 = A00(16, 17, 123);
        String string = sharedPreferencesA00.getString(strA00, null);
        StringBuilder sb = new StringBuilder(str);
        if (string != null) {
            sb.append(',');
            sb.append(string);
        }
        A02(sb);
        SharedPreferences.Editor editorEdit = sharedPreferencesA00.edit();
        String previous = sb.toString();
        editorEdit.putString(strA00, previous);
        String previous2 = A00(74, 6, 31);
        if (previous2.equals(str)) {
            String previous3 = A00(1, 15, 112);
            editorEdit.putBoolean(previous3, true);
        }
        editorEdit.apply();
    }

    public final void A04(String str) {
        C0708Kg.A00(this.A00).edit().putString(A00(54, 20, 110), str).apply();
    }

    public final void A05(Map<String, String> map) {
        SharedPreferences sharedPreferencesA00 = C0708Kg.A00(this.A00);
        String strA00 = A00(33, 21, 118);
        String strA01 = A00(0, 0, 10);
        map.put(strA00, sharedPreferencesA00.getString(strA00, strA01));
        String strA02 = A00(54, 20, 110);
        map.put(strA02, sharedPreferencesA00.getString(strA02, strA01));
        String strA03 = A00(16, 17, 123);
        map.put(strA03, sharedPreferencesA00.getString(strA03, strA01));
    }

    public final boolean A06() {
        return C0708Kg.A00(this.A00).getBoolean(A00(1, 15, 112), false);
    }
}
