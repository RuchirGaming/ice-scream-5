package com.tapjoy.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fx {
    public fr a;
    public volatile gh.a b;
    public int c;
    public volatile gh.a d;
    public volatile gh.a e;

    public final void a() {
        fr frVar = this.a;
        if (frVar != null) {
            frVar.c();
        }
    }

    public final void b() {
        a(16);
        gh.a aVar = this.d;
        if (aVar != null) {
            this.d = null;
            aVar.b().c();
        }
    }

    public final synchronized void a(int i) {
        gh.a aVar = this.b;
        if (aVar != null && this.c < i) {
            int i2 = i | this.c;
            this.c = i2;
            aVar.a("state", Integer.valueOf(i2)).b().c();
        }
    }
}
