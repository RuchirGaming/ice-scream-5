package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class we implements wi {
    private final boolean a;
    private final ArrayList<wz> b = new ArrayList<>(1);
    private int c;
    private wk d;

    @Override // com.yandex.mobile.ads.impl.wi
    public /* synthetic */ Map<String, List<String>> b() {
        return Collections.emptyMap();
    }

    protected we(boolean z) {
        this.a = z;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final void a(wz wzVar) {
        if (this.b.contains(wzVar)) {
            return;
        }
        this.b.add(wzVar);
        this.c++;
    }

    protected final void d() {
        for (int i = 0; i < this.c; i++) {
            this.b.get(i);
        }
    }

    protected final void b(wk wkVar) {
        this.d = wkVar;
        for (int i = 0; i < this.c; i++) {
            this.b.get(i).a(this.a);
        }
    }

    protected final void a(int i) {
        yw.a(this.d);
        for (int i2 = 0; i2 < this.c; i2++) {
            this.b.get(i2).a(this.a, i);
        }
    }

    protected final void e() {
        yw.a(this.d);
        for (int i = 0; i < this.c; i++) {
            this.b.get(i).b(this.a);
        }
        this.d = null;
    }
}
