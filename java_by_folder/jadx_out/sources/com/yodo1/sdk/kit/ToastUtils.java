package com.yodo1.sdk.kit;

import android.content.Context;
import android.os.Looper;
import com.yodo1.sdk.kit.toast.ToastCompat;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class ToastUtils {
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
        a(new Runnable() { // from class: com.yodo1.sdk.kit.ToastUtils.2
            @Override // java.lang.Runnable
            public void run() {
                ToastCompat toastCompatMakeText = ToastCompat.makeText(context, charSequence, 0);
                toastCompatMakeText.setGravity(17, 0, 0);
                toastCompatMakeText.show();
            }
        });
    }

    public static void showToast(final Context context, final CharSequence charSequence) {
        a(new Runnable() { // from class: com.yodo1.sdk.kit.ToastUtils.1
            @Override // java.lang.Runnable
            public void run() {
                ToastCompat.makeText(context, charSequence, 0).show();
            }
        });
    }

    public static void showToast(final Context context, final CharSequence charSequence, final int i) {
        a(new Runnable() { // from class: com.yodo1.sdk.kit.ToastUtils.3
            @Override // java.lang.Runnable
            public void run() {
                ToastCompat.makeText(context, charSequence, i).show();
            }
        });
    }
}
