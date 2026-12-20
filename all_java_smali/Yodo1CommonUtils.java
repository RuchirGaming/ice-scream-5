package com.yodo1.sdk.kit;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class Yodo1CommonUtils {
    public static Long getLongValues(String str) {
        long j = 0L;
        if (TextUtils.isEmpty(str)) {
            return j;
        }
        try {
            return Long.valueOf(str);
        } catch (NumberFormatException unused) {
            YLog.d("数据转换出现异常 NumberFormatException  异常内容： " + str);
            return j;
        }
    }

    public static <T> T getMetedataStr(Context context, String str, T t) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                T t2 = (T) context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(str);
                return t2 == null ? t : t2;
            } catch (Exception e) {
                YLog.d("Get meta-data failed, " + str, e);
            }
        }
        return t;
    }

    public static String getMetedataStr(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(str).toString();
        } catch (Exception e) {
            YLog.d("Get meta-data failed, " + str, e);
            return "";
        }
    }

    public static long getUTCTime() {
        return System.currentTimeMillis();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0042 A[Catch: IOException -> 0x003e, TRY_LEAVE, TryCatch #3 {IOException -> 0x003e, blocks: (B:23:0x003a, B:27:0x0042), top: B:39:0x003a }] */
    public static byte[] gzipCompress(String str) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        if (str == null || str.length() == 0) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2) { // from class: com.yodo1.sdk.kit.Yodo1CommonUtils.1
                };
                try {
                    gZIPOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
                    gZIPOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    try {
                        byteArrayOutputStream2.close();
                        gZIPOutputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                            if (gZIPOutputStream != null) {
                                gZIPOutputStream.close();
                            }
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            throw th;
                        }
                    } else if (gZIPOutputStream != null) {
                        gZIPOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            gZIPOutputStream = null;
        }
    }

    public static String hmacWithKey(String str, byte[] bArr) {
        String strEncodeToString = "";
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(str.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            strEncodeToString = Base64.encodeToString(mac.doFinal(bArr), 0);
            YLog.d("hmacWithKey result==" + strEncodeToString);
            return strEncodeToString;
        } catch (InvalidKeyException e) {
            e.printStackTrace();
            return strEncodeToString;
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return strEncodeToString;
        }
    }

    public static boolean isMobile(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("^[1,9][2,3,4,5,6,7,8,9][0-9]{9}$").matcher(str).matches();
    }
}
