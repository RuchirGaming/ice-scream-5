package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1478fh {
    private final C1425dh a;
    private final C1451eh b;
    private final Mi c;
    private final String d;

    public C1478fh(Context context, Le le) {
        this(new C1451eh(), new C1425dh(), C1616kl.a(context).a(le), "event_hashes");
    }

    public C1398ch a() {
        try {
            byte[] bArrA = this.c.a(this.d);
            return C1818sd.a(bArrA) ? this.a.b(this.b.a()) : this.a.b(this.b.a(bArrA));
        } catch (Throwable unused) {
            return this.a.b(this.b.a());
        }
    }

    C1478fh(C1451eh c1451eh, C1425dh c1425dh, Mi mi, String str) {
        this.b = c1451eh;
        this.a = c1425dh;
        this.c = mi;
        this.d = str;
    }

    public void a(C1398ch c1398ch) {
        this.c.a(this.d, this.b.a(this.a.a(c1398ch)));
    }
}
