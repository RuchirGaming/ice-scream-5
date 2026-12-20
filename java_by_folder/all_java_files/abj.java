package com.yandex.mobile.ads.impl;

import android.webkit.WebView;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class abj implements gj {
    private final gs a;
    private final gj b;

    abj(gs gsVar, gj gjVar) {
        this.a = gsVar;
        this.b = gjVar;
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void f() {
        this.a.a();
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void a(u uVar) {
        this.b.a(uVar);
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void a(WebView webView, Map<String, String> map) {
        this.b.a(webView, map);
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void a(String str) {
        this.a.b(str);
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void b(boolean z) {
        this.a.a(z);
    }
}
