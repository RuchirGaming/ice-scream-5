package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Nu implements Ku {
    private final Context a;
    private final C1841ta b;

    public Nu(Context context) {
        this(context, new C1841ta());
    }

    private boolean b() {
        boolean zExists = C1818sd.a(21) ? this.b.b(this.a, "metrica_data.db").exists() : false;
        if (zExists) {
            return zExists;
        }
        File fileA = this.b.a(this.a, "metrica_data.db");
        return fileA != null && fileA.exists();
    }

    @Override // com.yandex.metrica.impl.ob.Ku
    public boolean a() {
        return !b();
    }

    Nu(Context context, C1841ta c1841ta) {
        this.a = context;
        this.b = c1841ta;
    }
}
