package com.my.target;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hw {
    public static String a(String[] strArr) {
        return strArr == null ? "" : TextUtils.join(",", strArr);
    }

    public static boolean a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static int[] b(int... iArr) {
        Arrays.sort(iArr);
        return iArr;
    }

    public static String f(List<String> list) {
        return TextUtils.join(",", list);
    }
}
