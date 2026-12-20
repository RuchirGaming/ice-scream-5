package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class A extends Vc<Boolean> {
    public A(Context context, String str) {
        super(context, str, "bool");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.yandex.metrica.impl.ob.Vc
    public Boolean a(int i) {
        return Boolean.valueOf(this.a.getResources().getBoolean(i));
    }
}
