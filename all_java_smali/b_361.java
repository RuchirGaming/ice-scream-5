package com.bytedance.sdk.openadsdk.multipro.d;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: SPMultiHelperImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class b {
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> a;

    private static SharedPreferences c(Context context, String str) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(a(str), 0);
    }

    private static String a(String str) {
        return TextUtils.isEmpty(str) ? "sphelper_ttopenadsdk" : str;
    }

    private static Object a(String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = a;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(a(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    private static void a(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = a;
        if (softReference == null || softReference.get() == null) {
            a = new SoftReference<>(new ConcurrentHashMap());
        }
        String strA = a(str);
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = a.get();
        if (concurrentHashMap.get(strA) == null) {
            concurrentHashMap.put(strA, new HashMap());
        }
        concurrentHashMap.get(strA).put(str2, obj);
    }

    private static void b(String str) {
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = a;
        if (softReference == null || softReference.get() == null || (map = a.get().get(a(str))) == null) {
            return;
        }
        map.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static synchronized <T> void a(Context context, String str, String str2, T t) {
        SharedPreferences sharedPreferencesC = c(context, str);
        if (sharedPreferencesC == null) {
            return;
        }
        if (t.equals(a(str, str2))) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
        if (t instanceof Boolean) {
            editorEdit.putBoolean(str2, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            editorEdit.putString(str2, (String) t);
        }
        if (t instanceof Integer) {
            editorEdit.putInt(str2, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            editorEdit.putLong(str2, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            editorEdit.putFloat(str2, ((Float) t).floatValue());
        }
        editorEdit.apply();
        a(str, str2, t);
    }

    static String a(Context context, String str, String str2, String str3) {
        Object objA = a(str, str2);
        if (objA != null) {
            return objA + "";
        }
        Object objB = b(context, str, str2, str3);
        a(str, str2, objB);
        return objB + "";
    }

    private static Object b(Context context, String str, String str2, String str3) {
        String strA = a(str);
        if (!a(context, strA, str2)) {
            return null;
        }
        if (str3.equalsIgnoreCase("string")) {
            return c(context, strA, str2, null);
        }
        if (str3.equalsIgnoreCase("boolean")) {
            return Boolean.valueOf(a(context, strA, str2, false));
        }
        if (str3.equalsIgnoreCase("int")) {
            return Integer.valueOf(a(context, strA, str2, 0));
        }
        if (str3.equalsIgnoreCase("long")) {
            return Long.valueOf(a(context, strA, str2, 0L));
        }
        if (str3.equalsIgnoreCase("float")) {
            return Float.valueOf(a(context, strA, str2, 0.0f));
        }
        if (str3.equalsIgnoreCase("string_set")) {
            return c(context, strA, str2, null);
        }
        return null;
    }

    private static String c(Context context, String str, String str2, String str3) {
        SharedPreferences sharedPreferencesC = c(context, str);
        return sharedPreferencesC == null ? str3 : sharedPreferencesC.getString(str2, str3);
    }

    private static int a(Context context, String str, String str2, int i) {
        SharedPreferences sharedPreferencesC = c(context, str);
        return sharedPreferencesC == null ? i : sharedPreferencesC.getInt(str2, i);
    }

    private static float a(Context context, String str, String str2, float f) {
        SharedPreferences sharedPreferencesC = c(context, str);
        return sharedPreferencesC == null ? f : sharedPreferencesC.getFloat(str2, f);
    }

    private static boolean a(Context context, String str, String str2, boolean z) {
        SharedPreferences sharedPreferencesC = c(context, str);
        return sharedPreferencesC == null ? z : sharedPreferencesC.getBoolean(str2, z);
    }

    private static long a(Context context, String str, String str2, long j) {
        SharedPreferences sharedPreferencesC = c(context, str);
        return sharedPreferencesC == null ? j : sharedPreferencesC.getLong(str2, j);
    }

    static boolean a(Context context, String str, String str2) {
        SharedPreferences sharedPreferencesC = c(context, str);
        return sharedPreferencesC != null && sharedPreferencesC.contains(str2);
    }

    static void b(Context context, String str, String str2) {
        try {
            SharedPreferences sharedPreferencesC = c(context, str);
            if (sharedPreferencesC == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
            editorEdit.remove(str2);
            editorEdit.apply();
            if (a == null || a.get() == null) {
                return;
            }
            Map<String, Object> map = a.get().get(a(str));
            if (map != null && map.size() != 0) {
                map.remove(str2);
            }
        } catch (Throwable unused) {
        }
    }

    static void a(Context context, String str) {
        SharedPreferences.Editor editorEdit = c(context, str).edit();
        editorEdit.clear();
        editorEdit.apply();
        b(str);
    }

    static Map<String, ?> b(Context context, String str) {
        return c(context, str).getAll();
    }
}
