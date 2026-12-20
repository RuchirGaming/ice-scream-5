package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Pf {
    public static final Map<Integer, Integer> a = Collections.unmodifiableMap(new Of());
    private final W b;
    private final Qf c;
    private final Sf d;
    private final _y e;
    private final _y f;
    private final InterfaceC1468ey g;
    private final Ve h;

    public static class a {
        public Pf a(W w, Qf qf, Sf sf, Jj jj) {
            return new Pf(w, qf, sf, jj);
        }
    }

    public Pf(W w, Qf qf, Sf sf, Jj jj) {
        this(w, qf, sf, new Ve(jj), new _y(1024, "diagnostic event name"), new _y(204800, "diagnostic event value"), new C1441dy());
    }

    public byte[] a() {
        C1353aq c1353aq = new C1353aq();
        C1353aq.e eVar = new C1353aq.e();
        c1353aq.b = new C1353aq.e[]{eVar};
        Sf.a aVarA = this.d.a();
        eVar.c = aVarA.a;
        eVar.d = new C1353aq.e.b();
        C1353aq.e.b bVar = eVar.d;
        bVar.d = 2;
        bVar.b = new C1353aq.g();
        C1353aq.g gVar = eVar.d.b;
        long j = aVarA.b;
        gVar.b = j;
        gVar.c = C1495fy.a(j);
        eVar.d.c = this.c.n();
        C1353aq.e.a aVar = new C1353aq.e.a();
        eVar.e = new C1353aq.e.a[]{aVar};
        aVar.c = aVarA.c;
        aVar.r = this.h.a(this.b.l());
        aVar.d = this.g.b() - aVarA.b;
        aVar.e = a.get(Integer.valueOf(this.b.l())).intValue();
        if (!TextUtils.isEmpty(this.b.g())) {
            aVar.f = this.f.a(this.b.g());
        }
        if (!TextUtils.isEmpty(this.b.n())) {
            String strN = this.b.n();
            String strA = this.e.a(strN);
            if (!TextUtils.isEmpty(strA)) {
                aVar.g = strA.getBytes();
            }
            int length = strN.getBytes().length;
            byte[] bArr = aVar.g;
            aVar.l = length - (bArr != null ? bArr.length : 0);
        }
        return AbstractC1443e.a(c1353aq);
    }

    public Pf(W w, Qf qf, Sf sf, Ve ve, _y _yVar, _y _yVar2, InterfaceC1468ey interfaceC1468ey) {
        this.b = w;
        this.c = qf;
        this.d = sf;
        this.h = ve;
        this.f = _yVar;
        this.e = _yVar2;
        this.g = interfaceC1468ey;
    }
}
