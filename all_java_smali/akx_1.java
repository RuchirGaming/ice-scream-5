package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class akx<T> {
    private final T a;
    private final String b;
    private final String c;
    private final alb d;
    private final boolean e;
    private final boolean f;

    public akx(String str, String str2, T t, alb albVar, boolean z, boolean z2) {
        this.b = str;
        this.c = str2;
        this.a = t;
        this.d = albVar;
        this.f = z;
        this.e = z2;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final T c() {
        return this.a;
    }

    public final alb d() {
        return this.d;
    }

    public final boolean e() {
        return this.f;
    }

    public final boolean f() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            akx akxVar = (akx) obj;
            if (this.e != akxVar.e || this.f != akxVar.f || !this.a.equals(akxVar.a) || !this.b.equals(akxVar.b) || !this.c.equals(akxVar.c)) {
                return false;
            }
            alb albVar = this.d;
            alb albVar2 = akxVar.d;
            if (albVar != null) {
                return albVar.equals(albVar2);
            }
            if (albVar2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        alb albVar = this.d;
        return ((((iHashCode + (albVar != null ? albVar.hashCode() : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0);
    }
}
