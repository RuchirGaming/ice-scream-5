package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.yandex.mobile.ads.AdRequest;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hg {
    private ar a;
    private final com.yandex.mobile.ads.b b;
    private AdRequest e;
    private al f;
    private ak g;
    private String h;
    private String[] i;
    private int j;
    private String[] k;
    private String l;
    private String m;
    private boolean n;
    private boolean o;
    private int p = jy.b;
    private hq c = new hq();
    private hr d = new hr();

    public hg(com.yandex.mobile.ads.b bVar) {
        this.b = bVar;
    }

    public final com.yandex.mobile.ads.b a() {
        return this.b;
    }

    public final ar b() {
        return this.a;
    }

    public final void a(ar arVar) {
        if (arVar != null) {
            if (this.a == null) {
                this.a = arVar;
                return;
            }
            throw new IllegalArgumentException("Ad size can't be set twice.");
        }
        throw new IllegalArgumentException("Ad size can't be null or empty.");
    }

    public final AdRequest c() {
        return this.e;
    }

    public final void a(AdRequest adRequest) {
        this.e = adRequest;
    }

    public final String d() {
        return this.h;
    }

    public final hq e() {
        return this.c;
    }

    public final void a(hq hqVar) {
        this.c = hqVar;
    }

    public final hr f() {
        return this.d;
    }

    public final void a(hr hrVar) {
        this.d = hrVar;
    }

    public final boolean g() {
        return this.n;
    }

    public final void a(boolean z) {
        this.n = z;
    }

    public final int h() {
        return this.p;
    }

    public final boolean i() {
        return !TextUtils.isEmpty(this.h);
    }

    public final void a(String[] strArr) {
        this.i = strArr;
    }

    public final String[] j() {
        return this.i;
    }

    public final void a(ak akVar) {
        this.g = akVar;
    }

    public final ak k() {
        return this.g;
    }

    public final void a(al alVar) {
        this.f = alVar;
    }

    public final al l() {
        return this.f;
    }

    public final void a(int i) {
        this.j = i;
    }

    public final int m() {
        return this.j;
    }

    public final void b(String[] strArr) {
        this.k = strArr;
    }

    public final String[] n() {
        return this.k;
    }

    public final String o() {
        return this.l;
    }

    public final void b(String str) {
        this.l = str;
    }

    public final void b(boolean z) {
        this.o = z;
    }

    public final boolean p() {
        return this.o;
    }

    public final String q() {
        return this.m;
    }

    public final void c(String str) {
        this.m = str;
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Block ID can't be null or empty.");
        }
        if (TextUtils.isEmpty(this.h)) {
            this.h = str;
            return;
        }
        throw new IllegalArgumentException("Block ID can't be set twice.");
    }
}
