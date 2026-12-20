package com.iab.omid.library.adcolony.d;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class c {
    public static void a(String str) {
        if (!com.iab.omid.library.adcolony.a.a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    public static void a(String str, Exception exc) {
        if ((!com.iab.omid.library.adcolony.a.a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
