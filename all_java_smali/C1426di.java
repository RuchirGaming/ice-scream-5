package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.di, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1426di {
    private final C1841ta a;
    private final C1399ci b;
    private final Context c;

    public C1426di(Context context) {
        this(context, new C1841ta(), new C1399ci());
    }

    public void a(Uc.d dVar) {
        File fileA = this.a.a(this.c);
        if (!this.b.b(fileA)) {
            return;
        }
        Ee eeA = dVar.a().a();
        String str = eeA.g() + "-" + eeA.h();
        Xi xi = new Xi(this.c, str);
        PrintWriter printWriter = null;
        try {
            xi.a();
            PrintWriter printWriter2 = new PrintWriter(new BufferedOutputStream(new FileOutputStream(this.a.a(fileA, str))));
            try {
                printWriter2.write(new Ei(dVar.b(), dVar.a(), dVar.c()).k());
                C1818sd.a((Closeable) printWriter2);
                xi.c();
            } catch (Throwable unused) {
                printWriter = printWriter2;
                C1818sd.a((Closeable) printWriter);
                xi.c();
            }
        } catch (Throwable unused2) {
        }
    }

    C1426di(Context context, C1841ta c1841ta, C1399ci c1399ci) {
        this.c = context;
        this.a = c1841ta;
        this.b = c1399ci;
    }
}
