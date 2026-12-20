package com.yodo1.sdk.base.android;

import android.app.Activity;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.tapjoy.TapjoyConstants;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class Yodo1BaseUtils {
    private static Yodo1BaseUtils a = new Yodo1BaseUtils();

    private Yodo1BaseUtils() {
    }

    public static boolean checkSelfPermission(Context context, String str) {
        return ActivityCompat.checkSelfPermission(context, str) == 0;
    }

    @Deprecated
    public static String getIMEI(Context context) {
        String string = "";
        try {
            if (checkSelfPermission(context, "android.permission.READ_PHONE_STATE")) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (Build.VERSION.SDK_INT > 28) {
                    string = Settings.System.getString(context.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
                } else if (telephonyManager != null) {
                    String deviceId = telephonyManager.getDeviceId();
                    try {
                        if (!TextUtils.isEmpty(deviceId) && !"0".equals(deviceId) && !"000000000000000".equals(deviceId)) {
                            string = deviceId;
                        }
                    } catch (Exception unused) {
                    }
                }
            } else {
                Log.e("Yodo1BaseUtils", "Android Support ：没READ_PHONE_STATE权限,无法读取IMEI");
            }
        } catch (Exception unused2) {
        }
        return string;
    }

    public static Yodo1BaseUtils getInstance() {
        return a;
    }

    public static Notification getNotification(Context context, Intent intent, PendingIntent pendingIntent, String str) {
        NotificationCompat.Builder builder = Build.VERSION.SDK_INT >= 26 ? new NotificationCompat.Builder(context, str) : new NotificationCompat.Builder(context);
        builder.setSmallIcon(intent.getIntExtra("smallicon", 0));
        builder.setContentTitle(intent.getStringExtra("title"));
        builder.setContentText(intent.getStringExtra(NotificationCompat.CATEGORY_MESSAGE));
        builder.setTicker(intent.getStringExtra("title"));
        builder.setAutoCancel(true);
        builder.setContentIntent(pendingIntent);
        builder.setDefaults(1);
        builder.setWhen(System.currentTimeMillis());
        builder.setNumber(1);
        builder.setLargeIcon(BitmapFactory.decodeResource(context.getResources(), intent.getIntExtra(InMobiNetworkValues.ICON, 0)));
        return builder.build();
    }

    public static String getSupportAndroidXVersion() {
        return "1.0.1";
    }

    public static Uri getUriForFile(Context context, String str, File file) {
        return FileProvider.getUriForFile(context, str, file);
    }

    public static void requestPermission(Activity activity, String[] strArr, int i) {
        ActivityCompat.requestPermissions(activity, strArr, i);
    }

    public static boolean shouldShowRequestPermissionRationale(Activity activity, String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale(activity, str);
    }
}
