package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class wq extends wt.a {
    private final String a;
    private final wz b;
    private final int c;
    private final int d;
    private final boolean e;

    public wq(String str) {
        this(str, (byte) 0);
    }

    private wq(String str, byte b) {
        this.a = xu.a(str);
        this.b = null;
        this.c = 8000;
        this.d = 8000;
        this.e = false;
    }

    @Override // com.yandex.mobile.ads.impl.wt.a
    protected final /* synthetic */ wt a(wt.f fVar) {
        wp wpVar = new wp(this.a, this.c, this.d, this.e, fVar);
        wz wzVar = this.b;
        if (wzVar != null) {
            wpVar.a(wzVar);
        }
        return wpVar;
    }
}
