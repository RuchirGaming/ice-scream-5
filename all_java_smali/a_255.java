package com.applovin.impl.sdk.e;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class a implements Runnable {
    private final String a;
    protected final com.applovin.impl.sdk.k b;
    private final com.applovin.impl.sdk.r c;
    private final Context d;
    private final boolean e;

    public a(String str, com.applovin.impl.sdk.k kVar) {
        this(str, kVar, false);
    }

    public a(String str, com.applovin.impl.sdk.k kVar, boolean z) {
        this.a = str;
        this.b = kVar;
        this.c = kVar.z();
        this.d = kVar.J();
        this.e = z;
    }

    protected void a(String str) {
        this.c.b(this.a, str);
    }

    protected void a(String str, Throwable th) {
        this.c.b(this.a, str, th);
    }

    protected void b(String str) {
        this.c.c(this.a, str);
    }

    protected void c(String str) {
        this.c.d(this.a, str);
    }

    protected com.applovin.impl.sdk.k d() {
        return this.b;
    }

    protected void d(String str) {
        this.c.e(this.a, str);
    }

    public String e() {
        return this.a;
    }

    protected Context f() {
        return this.d;
    }

    public boolean g() {
        return this.e;
    }
}
