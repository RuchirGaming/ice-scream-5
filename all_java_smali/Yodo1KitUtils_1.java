package com.yodo1.sdk.kit;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.yodo1.sdk.base.android.Yodo1BaseUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class Yodo1KitUtils {
    private static Yodo1KitUtils a = new Yodo1KitUtils();

    private Yodo1KitUtils() {
    }

    public static Yodo1KitUtils getInstance() {
        return a;
    }

    public static Notification getNotification(Context context, Intent intent, PendingIntent pendingIntent, String str) {
        return Yodo1BaseUtils.getNotification(context, intent, pendingIntent, str);
    }
}
