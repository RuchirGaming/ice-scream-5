package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Jo {
    public static SharedPreferences a(Context context, String str) {
        return context.getSharedPreferences(context.getPackageName() + str, 0);
    }

    public static void a(SharedPreferences sharedPreferences, String str, int i) {
        if (sharedPreferences == null || !sharedPreferences.contains(str)) {
            return;
        }
        try {
            sharedPreferences.edit().remove(str).putLong(str, sharedPreferences.getInt(str, i)).apply();
        } catch (ClassCastException unused) {
        }
    }
}
