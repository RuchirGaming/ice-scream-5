package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class D {
    private final Yc a;
    private final Tj<Xc> b;
    private Xc c;

    public D(Context context) {
        this(InterfaceC1509gl.a.a(Xc.class).a(context), new Yc(context));
    }

    public synchronized C1462es a(Map<String, String> map) {
        a();
        Map<String, String> map2 = this.c.a;
        if (map2 != null && !map2.isEmpty()) {
            return new C1462es(this.c.a, C1462es.a.SATELLITE);
        }
        return new C1462es(map, C1462es.a.API);
    }

    D(Tj<Xc> tj, Yc yc) {
        this.b = tj;
        this.c = tj.read();
        this.a = yc;
    }

    private void a() {
        if (this.c.b) {
            return;
        }
        Xc xc = new Xc(this.a.a(), true);
        this.c = xc;
        this.b.a(xc);
    }
}
