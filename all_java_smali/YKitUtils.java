package com.yodo1.sdk.kit.other;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.yodo1.sdk.base.android.Yodo1BaseUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class YKitUtils {
    private static YKitUtils a = new YKitUtils();

    private YKitUtils() {
    }

    public static YKitUtils getInstance() {
        return a;
    }

    public static String getKitVersion() {
        return "1.1.2";
    }

    public static Notification getNotification(Context context, Intent intent, PendingIntent pendingIntent, String str) {
        return Yodo1BaseUtils.getNotification(context, intent, pendingIntent, str);
    }

    public static long getUTCTime() {
        return System.currentTimeMillis();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0048 A[Catch: IOException -> 0x0044, TRY_LEAVE, TryCatch #1 {IOException -> 0x0044, blocks: (B:26:0x0040, B:30:0x0048), top: B:38:0x0040 }] */
    public static byte[] gzipCompress(String str) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        if (str == null || str.length() == 0) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2) { // from class: com.yodo1.sdk.kit.other.YKitUtils.1
                };
                try {
                    if (Build.VERSION.SDK_INT >= 19) {
                        gZIPOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
                    }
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
}
