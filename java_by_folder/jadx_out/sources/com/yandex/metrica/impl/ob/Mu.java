package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Mu {
    private final Context a;
    private final C1841ta b;
    private final Ix c;

    public Mu(Context context) {
        this(context, new C1841ta(), new Ix());
    }

    public String a() {
        try {
            String strA = this.c.a();
            Ia.a(strA, "uuid.dat", new FileOutputStream(this.b.c(this.a, "uuid.dat")));
            return strA;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String b() {
        File fileC = this.b.c(this.a, "uuid.dat");
        if (fileC.exists()) {
            return Ia.a(this.a, fileC);
        }
        return null;
    }

    Mu(Context context, C1841ta c1841ta, Ix ix) {
        this.a = context;
        this.b = c1841ta;
        this.c = ix;
    }
}
