package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;

/* JADX INFO: compiled from: PrefDao.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hd {
    private final gp a;

    public hd(Context context, String str) {
        this.a = gp.a(context, str);
    }

    public final void a(String str, String str2) {
        this.a.a(str, str2);
    }

    public final void b(String str, String str2) {
        this.a.a(str, str2);
        a(System.currentTimeMillis() / 1000);
    }

    public final void a(String str, Set<String> set) {
        SharedPreferences.Editor editorEdit = this.a.a.edit();
        editorEdit.putStringSet(str, set);
        editorEdit.apply();
    }

    public final void a(String str, boolean z) {
        this.a.a(str, z);
    }

    public final Set<String> a(String str) {
        return this.a.a.getStringSet(str, null);
    }

    public final String b(String str) {
        return this.a.b(str);
    }

    public final Boolean c(String str) {
        if (this.a.d(str)) {
            return Boolean.valueOf(this.a.b(str, true));
        }
        return null;
    }

    public final long a() {
        return this.a.b("last_ts", 0L);
    }

    public final void a(long j) {
        this.a.a("last_ts", j);
    }

    public final boolean d(String str) {
        return this.a.d(str);
    }

    public final boolean e(String str) {
        return this.a.e(str);
    }

    public final void b() {
        SharedPreferences.Editor editorEdit = this.a.a.edit();
        editorEdit.clear();
        editorEdit.apply();
    }
}
