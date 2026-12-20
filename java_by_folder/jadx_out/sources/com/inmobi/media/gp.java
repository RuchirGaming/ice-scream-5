package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;

/* JADX INFO: compiled from: KeyValueStore.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gp {
    private static HashMap<String, gp> b = new HashMap<>();
    private static final Object c = new Object();
    public SharedPreferences a;

    private gp(Context context, String str) {
        this.a = context.getSharedPreferences(str, 0);
    }

    public static String a(String str) {
        return "com.im.keyValueStore.".concat(String.valueOf(str));
    }

    public static gp a(Context context, String str) {
        String strA = a(str);
        gp gpVar = b.get(strA);
        if (gpVar != null) {
            return gpVar;
        }
        synchronized (c) {
            gp gpVar2 = b.get(strA);
            if (gpVar2 != null) {
                return gpVar2;
            }
            gp gpVar3 = new gp(context, strA);
            b.put(strA, gpVar3);
            return gpVar3;
        }
    }

    public final void a(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public final String b(String str) {
        return this.a.getString(str, null);
    }

    public final void a(String str, int i) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    public final int c(String str) {
        return this.a.getInt(str, Integer.MIN_VALUE);
    }

    public final void a(String str, long j) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }

    public final long b(String str, long j) {
        return this.a.getLong(str, j);
    }

    public final void a(String str, boolean z) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public final boolean b(String str, boolean z) {
        return this.a.getBoolean(str, z);
    }

    public final boolean d(String str) {
        return this.a.contains(str);
    }

    public final boolean e(String str) {
        if (!d(str)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.remove(str);
        editorEdit.apply();
        return true;
    }
}
