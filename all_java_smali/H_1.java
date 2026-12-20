package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class H {
    private final C1437du a;
    private final C1698nm b;
    private final Context c;

    public H(C1437du c1437du, C1698nm c1698nm, Context context) {
        this.a = c1437du;
        this.b = c1698nm;
        this.c = context;
    }

    public G a(Map<String, String> map) {
        return new G(this.a.d(), this.b.b(this.c), map);
    }
}
