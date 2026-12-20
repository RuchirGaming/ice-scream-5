package com.yodo1.sdk.kit;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.util.Log;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class Yodo1SharedPreferences {
    private static SharedPreferences.Editor a;
    private static SharedPreferences b;
    private static ExecutorService c = Executors.newCachedThreadPool();

    public interface Yodo1SharedPreferencesCallback {
        void ready();
    }

    public static boolean getBoolean(Context context, String str) {
        init(context);
        return b.getBoolean(str, false);
    }

    public static float getFloat(Context context, String str) {
        init(context);
        return b.getFloat(str, 0.0f);
    }

    public static int getInt(Context context, String str) {
        init(context);
        return b.getInt(str, 0);
    }

    public static long getLong(Context context, String str) {
        init(context);
        return b.getLong(str, 0L);
    }

    public static String getString(Context context, String str) {
        init(context);
        return b.getString(str, null);
    }

    public static void init(Context context) {
        if (b == null || a == null) {
            Log.i("Yodo1SharedPreferences", "初始化 " + System.currentTimeMillis());
            SharedPreferences sharedPreferences = context.getSharedPreferences("sp_yodo1games", 0);
            b = sharedPreferences;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            a = editorEdit;
            editorEdit.apply();
        }
    }

    public static void put(Context context, final String str, final float f) {
        init(context);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.Yodo1SharedPreferences.7
                @Override // java.lang.Runnable
                public void run() {
                    Yodo1SharedPreferences.a.putFloat(str, f);
                    Yodo1SharedPreferences.a.apply();
                }
            });
        } else {
            a.putFloat(str, f);
            a.apply();
        }
    }

    public static void put(Context context, final String str, final int i) {
        init(context);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.Yodo1SharedPreferences.6
                @Override // java.lang.Runnable
                public void run() {
                    Yodo1SharedPreferences.a.putInt(str, i);
                    Yodo1SharedPreferences.a.apply();
                }
            });
        } else {
            a.putInt(str, i);
            a.apply();
        }
    }

    public static void put(Context context, final String str, final long j) {
        init(context);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.Yodo1SharedPreferences.8
                @Override // java.lang.Runnable
                public void run() {
                    Yodo1SharedPreferences.a.putLong(str, j);
                    Yodo1SharedPreferences.a.apply();
                }
            });
        } else {
            a.putLong(str, j);
            a.apply();
        }
    }

    public static void put(Context context, final String str, final String str2) {
        init(context);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.Yodo1SharedPreferences.3
                @Override // java.lang.Runnable
                public void run() {
                    Yodo1SharedPreferences.a.putString(str, str2);
                    Yodo1SharedPreferences.a.apply();
                }
            });
        } else {
            a.putString(str, str2);
            a.apply();
        }
    }

    public static void put(Context context, final String str, final String str2, final Yodo1SharedPreferencesCallback yodo1SharedPreferencesCallback) {
        init(context);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.Yodo1SharedPreferences.4
                @Override // java.lang.Runnable
                public void run() {
                    Yodo1SharedPreferences.a.putString(str, str2);
                    Yodo1SharedPreferences.a.apply();
                    Yodo1SharedPreferencesCallback yodo1SharedPreferencesCallback2 = yodo1SharedPreferencesCallback;
                    if (yodo1SharedPreferencesCallback2 != null) {
                        yodo1SharedPreferencesCallback2.ready();
                    }
                }
            });
        } else {
            a.putString(str, str2);
            a.apply();
        }
    }

    public static void put(Context context, final String str, final boolean z) {
        init(context);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.Yodo1SharedPreferences.5
                @Override // java.lang.Runnable
                public void run() {
                    Yodo1SharedPreferences.a.putBoolean(str, z);
                    Yodo1SharedPreferences.a.apply();
                }
            });
        } else {
            a.putBoolean(str, z);
            a.apply();
        }
    }

    public static void put(Context context, final HashMap<String, String> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        init(context);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.Yodo1SharedPreferences.1
                @Override // java.lang.Runnable
                public void run() {
                    for (String str : map.keySet()) {
                        Yodo1SharedPreferences.a.putString(str, (String) map.get(str));
                    }
                    Yodo1SharedPreferences.a.apply();
                }
            });
            return;
        }
        for (String str : map.keySet()) {
            a.putString(str, map.get(str));
        }
        a.apply();
    }

    public static void put(Context context, final HashMap<String, String> map, final Yodo1SharedPreferencesCallback yodo1SharedPreferencesCallback) {
        if (map == null || map.size() == 0) {
            return;
        }
        init(context);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.Yodo1SharedPreferences.2
                @Override // java.lang.Runnable
                public void run() {
                    for (String str : map.keySet()) {
                        Yodo1SharedPreferences.a.putString(str, (String) map.get(str));
                    }
                    Yodo1SharedPreferences.a.apply();
                    Yodo1SharedPreferencesCallback yodo1SharedPreferencesCallback2 = yodo1SharedPreferencesCallback;
                    if (yodo1SharedPreferencesCallback2 != null) {
                        yodo1SharedPreferencesCallback2.ready();
                    }
                }
            });
            return;
        }
        for (String str : map.keySet()) {
            a.putString(str, map.get(str));
        }
        a.apply();
    }
}
