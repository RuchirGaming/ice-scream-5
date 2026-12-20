package com.fyber.inneractive.sdk.player.c.b;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class a {
    public int a;

    public void a() {
        this.a = 0;
    }

    public final boolean b() {
        return a(Integer.MIN_VALUE);
    }

    public final boolean c() {
        return a(4);
    }

    public final boolean d() {
        return a(1);
    }

    protected final boolean a(int i) {
        return (this.a & i) == i;
    }
}
