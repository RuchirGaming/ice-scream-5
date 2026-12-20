package com.yodo1.sdk.kit.store;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.util.Log;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class YSharedPreferences {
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
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.store.YSharedPreferences.7
                @Override // java.lang.Runnable
                public void run() {
                    YSharedPreferences.a.putFloat(str, f);
                    YSharedPreferences.a.apply();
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
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.store.YSharedPreferences.6
                @Override // java.lang.Runnable
                public void run() {
                    YSharedPreferences.a.putInt(str, i);
                    YSharedPreferences.a.apply();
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
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.store.YSharedPreferences.8
                @Override // java.lang.Runnable
                public void run() {
                    YSharedPreferences.a.putLong(str, j);
                    YSharedPreferences.a.apply();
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
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.store.YSharedPreferences.3
                @Override // java.lang.Runnable
                public void run() {
                    YSharedPreferences.a.putString(str, str2);
                    YSharedPreferences.a.apply();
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
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.store.YSharedPreferences.4
                @Override // java.lang.Runnable
                public void run() {
                    YSharedPreferences.a.putString(str, str2);
                    YSharedPreferences.a.apply();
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
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.store.YSharedPreferences.5
                @Override // java.lang.Runnable
                public void run() {
                    YSharedPreferences.a.putBoolean(str, z);
                    YSharedPreferences.a.apply();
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
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.store.YSharedPreferences.1
                @Override // java.lang.Runnable
                public void run() {
                    for (String str : map.keySet()) {
                        YSharedPreferences.a.putString(str, (String) map.get(str));
                    }
                    YSharedPreferences.a.apply();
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
            c.execute(new Runnable() { // from class: com.yodo1.sdk.kit.store.YSharedPreferences.2
                @Override // java.lang.Runnable
                public void run() {
                    for (String str : map.keySet()) {
                        YSharedPreferences.a.putString(str, (String) map.get(str));
                    }
                    YSharedPreferences.a.apply();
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
