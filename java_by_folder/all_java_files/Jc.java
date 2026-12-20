package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Jc implements Ka {
    private Context a;
    private Ee b;
    private Rc c;
    private Handler d;
    private Xt e;
    private Map<String, Ja> f;
    private final Iz<String> g;
    private final List<String> h;

    public Jc(Context context, Ee ee, Rc rc, Handler handler, Xt xt) {
        HashMap map = new HashMap();
        this.f = map;
        this.g = new Ez(new Kz(map));
        this.h = Arrays.asList("20799a27-fa80-4b36-b2db-0f8141f24180", "0e5e9c33-f8c3-4568-86c5-2e4f57523f72");
        this.a = context;
        this.b = ee;
        this.c = rc;
        this.d = handler;
        this.e = xt;
    }

    @Override // com.yandex.metrica.impl.ob.Ka
    public Jc a() {
        return this;
    }

    C1419db a(com.yandex.metrica.u uVar, boolean z, Ij ij) {
        this.g.a(uVar.apiKey);
        C1419db c1419db = new C1419db(this.a, this.b, uVar, this.c, this.e, new C1792rd(this, "20799a27-fa80-4b36-b2db-0f8141f24180"), new C1792rd(this, "0e5e9c33-f8c3-4568-86c5-2e4f57523f72"), ij);
        a(c1419db);
        c1419db.a(uVar, z);
        c1419db.f();
        this.c.a(c1419db);
        this.f.put(uVar.apiKey, c1419db);
        return c1419db;
    }

    synchronized Ja b(com.yandex.metrica.o oVar) {
        Ja ja;
        Ja ja2 = this.f.get(oVar.apiKey);
        ja = ja2;
        if (ja2 == null) {
            if (!this.h.contains(oVar.apiKey)) {
                this.e.d();
            }
            C1445eb c1445eb = new C1445eb(this.a, this.b, oVar, this.c);
            a(c1445eb);
            c1445eb.f();
            this.f.put(oVar.apiKey, c1445eb);
            ja = c1445eb;
        }
        return ja;
    }

    synchronized void a(com.yandex.metrica.o oVar) {
        if (this.f.containsKey(oVar.apiKey)) {
            Wx wxB = Mx.b(oVar.apiKey);
            if (wxB.c()) {
                wxB.e("Reporter with apiKey=%s already exists.", oVar.apiKey);
            }
        } else {
            b(oVar);
            Log.i("AppMetrica", "Activate reporter with APIKey " + C1818sd.a(oVar.apiKey));
        }
    }

    synchronized Ma a(com.yandex.metrica.u uVar) {
        Ma ma;
        Ja ja = this.f.get(uVar.apiKey);
        ma = ja;
        if (ja == null) {
            X x = new X(this.a, this.b, uVar, this.c);
            a(x);
            x.a(uVar);
            x.f();
            ma = x;
        }
        return ma;
    }

    private void a(AbstractC1918w abstractC1918w) {
        abstractC1918w.a(new Va(this.d, abstractC1918w));
        abstractC1918w.a(this.e);
    }
}
