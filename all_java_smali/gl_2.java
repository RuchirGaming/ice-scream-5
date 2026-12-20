package com.yandex.mobile.ads.impl;

import android.webkit.WebView;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gl implements gj {
    private final gn a;
    private final az b;
    private final gp d;
    private ajf f;
    private final ft c = new ft();
    private final abc e = new abc();

    @Override // com.yandex.mobile.ads.impl.gj
    public final void a(WebView webView, Map<String, String> map) {
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void a(u uVar) {
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void b(boolean z) {
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void f() {
    }

    gl(gk gkVar, az azVar) {
        this.a = gkVar;
        this.b = azVar;
        this.d = new gp(gkVar);
    }

    final void b(String str) {
        boolean zA = abc.a(str);
        abf.a();
        abf.a(zA).a(this.a, this, this.c, this.b).a(str);
    }

    final void a(ajf ajfVar) {
        this.f = ajfVar;
    }

    final void a() {
        this.d.a(Collections.emptyMap());
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void a(String str) {
        ajf ajfVar = this.f;
        if (ajfVar != null) {
            ajfVar.a(this.a, str);
        }
    }
}
