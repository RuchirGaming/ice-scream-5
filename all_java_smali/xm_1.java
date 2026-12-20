package com.yandex.mobile.ads.impl;

import java.io.File;
import java.util.TreeSet;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class xm {
    public final int a;
    public final String b;
    private final TreeSet<xt> c;
    private xq d;
    private boolean e;

    public xm(int i, String str) {
        this(i, str, xq.a);
    }

    public xm(int i, String str, xq xqVar) {
        this.a = i;
        this.b = str;
        this.d = xqVar;
        this.c = new TreeSet<>();
    }

    public final xq a() {
        return this.d;
    }

    public final boolean a(xp xpVar) {
        xq xqVar = this.d;
        xq xqVarA = xqVar.a(xpVar);
        this.d = xqVarA;
        return !xqVarA.equals(xqVar);
    }

    public final boolean b() {
        return this.e;
    }

    public final void a(boolean z) {
        this.e = z;
    }

    public final void a(xt xtVar) {
        this.c.add(xtVar);
    }

    public final TreeSet<xt> c() {
        return this.c;
    }

    public final xt a(long j) {
        xt xtVarA = xt.a(this.b, j);
        xt xtVarFloor = this.c.floor(xtVarA);
        if (xtVarFloor != null && xtVarFloor.b + xtVarFloor.c > j) {
            return xtVarFloor;
        }
        xt xtVarCeiling = this.c.ceiling(xtVarA);
        if (xtVarCeiling == null) {
            return xt.b(this.b, j);
        }
        return xt.a(this.b, j, xtVarCeiling.b - j);
    }

    public final xt a(xt xtVar, long j, boolean z) {
        xu.b(this.c.remove(xtVar));
        File file = xtVar.e;
        if (z) {
            File fileA = xt.a(file.getParentFile(), this.a, xtVar.b, j);
            if (file.renameTo(fileA)) {
                file = fileA;
            } else {
                ye.c("CachedContent", "Failed to rename " + file + " to " + fileA);
            }
        }
        xt xtVarA = xtVar.a(file, j);
        this.c.add(xtVarA);
        return xtVarA;
    }

    public final boolean d() {
        return this.c.isEmpty();
    }

    public final boolean a(xk xkVar) {
        if (!this.c.remove(xkVar)) {
            return false;
        }
        xkVar.e.delete();
        return true;
    }

    public final int hashCode() {
        return (((this.a * 31) + this.b.hashCode()) * 31) + this.d.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            xm xmVar = (xm) obj;
            if (this.a == xmVar.a && this.b.equals(xmVar.b) && this.c.equals(xmVar.c) && this.d.equals(xmVar.d)) {
                return true;
            }
        }
        return false;
    }
}
