package com.yandex.mobile.ads.impl;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ask extends arm<String> {
    private final aro.b<String> a;

    @Override // com.yandex.mobile.ads.impl.arm
    protected final /* synthetic */ void b(String str) {
        this.a.a(str);
    }

    public ask(String str, aro.b<String> bVar, aro.a aVar) {
        super(0, str, aVar);
        this.a = bVar;
    }

    @Override // com.yandex.mobile.ads.impl.arm
    protected final aro<String> a_(arl arlVar) {
        String str;
        try {
            str = new String(arlVar.b, asd.a(arlVar.c));
        } catch (UnsupportedEncodingException unused) {
            str = new String(arlVar.b);
        }
        return aro.a(str, asd.a(arlVar));
    }
}
