package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aai implements gj {
    private final aa<String> a;
    private final eo b;
    private final eq c;
    private WeakReference<aad> d;
    private aak e;

    @Override // com.yandex.mobile.ads.impl.gj
    public final void a(u uVar) {
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void b(boolean z) {
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void f() {
    }

    public aai(Context context, hg hgVar, aa<String> aaVar, ab abVar) {
        this.a = aaVar;
        boolean zG = hgVar.g();
        this.b = new eo(context, hgVar);
        this.c = new ep(context, zG, abVar);
    }

    public final void a(aad aadVar) {
        this.d = new WeakReference<>(aadVar);
    }

    public final void a(aak aakVar) {
        this.e = aakVar;
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void a(String str) {
        this.b.a(str, this.a, this.c);
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void a(WebView webView, Map<String, String> map) {
        aak aakVar = this.e;
        if (aakVar != null) {
            aakVar.a(map);
        }
        WeakReference<aad> weakReference = this.d;
        aad aadVar = weakReference != null ? weakReference.get() : null;
        if (aadVar != null) {
            aadVar.E();
        }
    }
}
