package com.yandex.mobile.ads.impl;

import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class xk implements Comparable<xk> {
    public final String a;
    public final long b;
    public final long c;
    public final boolean d;
    public final File e;
    public final long f;

    public xk(String str, long j, long j2, long j3, File file) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = file != null;
        this.e = file;
        this.f = j3;
    }

    public final boolean a() {
        return this.c == -1;
    }

    public final boolean b() {
        return !this.d;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(xk xkVar) {
        if (!this.a.equals(xkVar.a)) {
            return this.a.compareTo(xkVar.a);
        }
        long j = this.b - xkVar.b;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }
}
