package com.ironsource.sdk.service;

import android.util.Base64;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Gibberish {
    static String encode(String str) {
        return Base64.encodeToString(str.getBytes(), 10);
    }

    public static String decode(String str) {
        try {
            return new String(Base64.decode(str, 0), C.UTF8_NAME);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
