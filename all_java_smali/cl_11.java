package com.yandex.mobile.ads.impl;

import android.util.Base64;
import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cl {
    public static String a(byte[] bArr) {
        try {
            return c(bArr);
        } catch (Exception unused) {
            return new String(bArr);
        }
    }

    public static String a(String str) {
        return b(str.getBytes());
    }

    private static String b(byte[] bArr) {
        try {
            return c(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    private static String c(byte[] bArr) throws UnsupportedEncodingException {
        return new String(Base64.decode(bArr, 0), C.UTF8_NAME);
    }
}
