package com.yandex.mobile.ads.impl;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class qe {
    public int a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final int[] j = new int[255];
    private final yk k = new yk(255);

    qe() {
    }

    public final void a() {
        this.a = 0;
        this.b = 0;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }

    public final boolean a(oc ocVar, boolean z) throws InterruptedException, IOException {
        this.k.a();
        a();
        if (!(ocVar.d() == -1 || ocVar.d() - ocVar.b() >= 27) || !ocVar.b(this.k.a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        }
        if (this.k.m() != 1332176723) {
            if (z) {
                return false;
            }
            throw new lk("expected OggS capture pattern at begin of page");
        }
        int iG = this.k.g();
        this.a = iG;
        if (iG != 0) {
            if (z) {
                return false;
            }
            throw new lk("unsupported bit stream revision");
        }
        this.b = this.k.g();
        this.c = this.k.r();
        this.d = this.k.n();
        this.e = this.k.n();
        this.f = this.k.n();
        int iG2 = this.k.g();
        this.g = iG2;
        this.h = iG2 + 27;
        this.k.a();
        ocVar.d(this.k.a, 0, this.g);
        for (int i = 0; i < this.g; i++) {
            this.j[i] = this.k.g();
            this.i += this.j[i];
        }
        return true;
    }
}
