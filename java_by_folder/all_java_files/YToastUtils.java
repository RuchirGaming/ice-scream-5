package com.yodo1.sdk.kit.toast;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class YToastUtils {
    private static void a(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
            return;
        }
        try {
            Looper.prepare();
            runnable.run();
            Looper.loop();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showCenterToast(final Context context, final CharSequence charSequence) {
        a(new Runnable() { // from class: com.yodo1.sdk.kit.toast.YToastUtils.2
            @Override // java.lang.Runnable
            public void run() {
                YToastCompat yToastCompatMakeText = YToastCompat.makeText(context, charSequence, 0);
                yToastCompatMakeText.setGravity(17, 0, 0);
                yToastCompatMakeText.show();
            }
        });
    }

    public static void showToast(final Context context, final CharSequence charSequence) {
        a(new Runnable() { // from class: com.yodo1.sdk.kit.toast.YToastUtils.1
            @Override // java.lang.Runnable
            public void run() {
                YToastCompat.makeText(context, charSequence, 0).show();
            }
        });
    }

    public static void showToast(final Context context, final CharSequence charSequence, final int i) {
        a(new Runnable() { // from class: com.yodo1.sdk.kit.toast.YToastUtils.3
            @Override // java.lang.Runnable
            public void run() {
                YToastCompat.makeText(context, charSequence, i).show();
            }
        });
    }
}
