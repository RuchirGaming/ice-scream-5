package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Uq {
    private final Map<String, Sq> a;
    private final C1461er b;
    private final Gy c;

    private static class a {
        private static final Uq a = new Uq(L.d().a(), new C1461er(), null);
    }

    /* synthetic */ Uq(Gy gy, C1461er c1461er, Tq tq) {
        this(gy, c1461er);
    }

    private Sq b(Context context, String str) {
        if (this.b.d() == null) {
            this.c.execute(new Tq(this, context));
        }
        Sq sq = new Sq(this.c, context, str);
        this.a.put(str, sq);
        return sq;
    }

    private Uq(Gy gy, C1461er c1461er) {
        this.a = new HashMap();
        this.c = gy;
        this.b = c1461er;
    }

    public static Uq a() {
        return a.a;
    }

    public Sq a(Context context, String str) {
        Sq sq = this.a.get(str);
        if (sq == null) {
            synchronized (this.a) {
                sq = this.a.get(str);
                if (sq == null) {
                    Sq sqB = b(context, str);
                    sqB.a(str);
                    sq = sqB;
                }
            }
        }
        return sq;
    }

    public Sq a(Context context, com.yandex.metrica.o oVar) {
        Sq sq = this.a.get(oVar.apiKey);
        if (sq == null) {
            synchronized (this.a) {
                sq = this.a.get(oVar.apiKey);
                if (sq == null) {
                    Sq sqB = b(context, oVar.apiKey);
                    sqB.a(oVar);
                    sq = sqB;
                }
            }
        }
        return sq;
    }
}
