package com.yandex.metrica.logger;

import android.util.Log;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class a {
    private volatile boolean a;

    public a(boolean z) {
        this.a = false;
        this.a = z;
    }

    private String d(String str) {
        return a() + e(str);
    }

    private static String e(String str) {
        return str == null ? "" : str;
    }

    protected abstract String a();

    public void a(String str) {
        a(6, str);
    }

    protected abstract String b();

    public void b(String str) {
        a(4, str);
    }

    public boolean c() {
        return this.a;
    }

    protected abstract String d(String str, Object[] objArr);

    public void e() {
        this.a = false;
    }

    public void f() {
        this.a = true;
    }

    protected boolean g() {
        return this.a;
    }

    private String f(String str, Object[] objArr) {
        try {
            return a() + d(e(str), objArr);
        } catch (Throwable unused) {
            return d();
        }
    }

    public void a(String str, Object... objArr) {
        a(4, str, objArr);
    }

    public void b(String str, Object... objArr) {
        Log.println(4, b(), f(str, objArr));
    }

    public void c(String str) {
        a(5, str);
    }

    String d() {
        return a();
    }

    public void e(String str, Object... objArr) {
        a(5, str, objArr);
    }

    public void a(Throwable th, String str, Object... objArr) {
        Log.println(6, b(), f(str, objArr) + "\n" + Log.getStackTraceString(th));
    }

    public void c(String str, Object... objArr) {
        Log.println(5, b(), f(str, objArr));
    }

    void a(int i, String str) {
        if (g()) {
            Log.println(i, b(), d(str));
        }
    }

    void a(int i, String str, Object... objArr) {
        if (g()) {
            Log.println(i, b(), f(str, objArr));
        }
    }
}
