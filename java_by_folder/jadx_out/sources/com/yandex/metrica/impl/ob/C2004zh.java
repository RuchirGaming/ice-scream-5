package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C2004zh {
    private final He a;
    private String b;
    private Mj c;
    private C1978yh d;

    public C2004zh(Context context) {
        this(context.getPackageName(), Ba.g().r(), new C1978yh());
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        this.d.a(bundle, this.b, this.c.g());
        return bundle;
    }

    C2004zh(String str, Mj mj, C1978yh c1978yh) {
        this.b = str;
        this.c = mj;
        this.d = c1978yh;
        this.a = new He(str);
    }
}
