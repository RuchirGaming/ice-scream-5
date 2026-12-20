package com.yandex.metrica.impl.ob;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yv implements Ax {
    private final Pattern a;

    Yv(Pattern pattern) {
        this.a = pattern;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1994yx
    public boolean a(String str) {
        return !this.a.matcher(str).matches();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1994yx
    public C1628kx.c a() {
        return C1628kx.c.REGEXP_NOT_MATCHED;
    }
}
