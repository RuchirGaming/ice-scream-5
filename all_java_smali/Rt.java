package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Rt {
    private final C1736oy<String, Zt> a = new C1736oy<>();
    private final HashMap<String, C1437du> b = new HashMap<>();
    private C1411cu c = null;
    private final InterfaceC1357au d = new Qt(this);

    private static final class a {
        static final Rt a = new Rt();
    }

    public C1437du b(Context context, Le le, C1704ns.a aVar) {
        C1437du c1437du = this.b.get(le.b());
        boolean z = true;
        if (c1437du == null) {
            synchronized (this.b) {
                c1437du = this.b.get(le.b());
                if (c1437du == null) {
                    C1437du c1437duA = a(context, le, aVar);
                    this.b.put(le.b(), c1437duA);
                    c1437du = c1437duA;
                    z = false;
                }
            }
        }
        if (z) {
            c1437du.a(aVar);
        }
        return c1437du;
    }

    public static final Rt a() {
        return a.a;
    }

    C1437du a(Context context, Le le, C1704ns.a aVar) {
        return new C1437du(context, le.b(), aVar, this.d);
    }

    public void a(Le le, Zt zt) {
        synchronized (this.b) {
            this.a.a(le.b(), zt);
            if (this.c != null) {
                zt.a(this.c);
            }
        }
    }
}
