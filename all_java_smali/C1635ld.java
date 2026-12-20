package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1635ld extends Vc<String> {
    public C1635ld(Context context, String str) {
        super(context, str, "string");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.metrica.impl.ob.Vc
    public String a(int i) {
        return this.a.getString(i);
    }
}
