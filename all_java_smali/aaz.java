package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class aaz implements abb {
    private final gn a;

    public aaz(gn gnVar) {
        this.a = gnVar;
        gnVar.setId(2);
    }

    @Override // com.yandex.mobile.ads.impl.abb
    public void a(String str) {
        this.a.b(str);
    }

    @Override // com.yandex.mobile.ads.impl.abb
    public void a(gj gjVar) {
        this.a.setHtmlWebViewListener(gjVar);
    }

    @Override // com.yandex.mobile.ads.impl.abb
    public void b() {
        this.a.g();
    }
}
