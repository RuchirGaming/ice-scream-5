package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Zx {
    public static String a(Context context, String str) throws UnsupportedEncodingException {
        return a(context, str.getBytes(com.google.android.exoplayer2.C.UTF8_NAME));
    }

    public static String b(Context context, String str) throws UnsupportedEncodingException {
        return Base64.encodeToString(b(context, Ia.a(str).getBytes(com.google.android.exoplayer2.C.UTF8_NAME)), 0);
    }

    public static String a(Context context, byte[] bArr) throws UnsupportedEncodingException {
        byte[] bArrB = b(context, Base64.decode(bArr, 0));
        if (bArrB != null) {
            return Ia.c(new String(bArrB, com.google.android.exoplayer2.C.UTF8_NAME));
        }
        return null;
    }

    private static byte[] b(Context context, byte[] bArr) {
        try {
            byte[] bArrA = a(context);
            byte[] bArr2 = new byte[bArr.length];
            for (int i = 0; i < bArr.length; i++) {
                bArr2[i] = (byte) (bArr[i] ^ bArrA[i % bArrA.length]);
            }
            return bArr2;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static byte[] a(Context context) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        return a(context.getPackageName());
    }

    public static byte[] a(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.reset();
        messageDigest.update(str.getBytes(com.google.android.exoplayer2.C.UTF8_NAME));
        return messageDigest.digest();
    }
}
