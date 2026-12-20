package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yn {
    private final Pi a;
    private final Oi b;
    private final Vn c;
    private final Tn d;

    public Yn(Context context) {
        this(C1616kl.a(context).d(), C1616kl.a(context).c(), new Cm(context), new Un(), new Sn());
    }

    private _p.b[] b(Map<Long, String> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Long, String> entry : map.entrySet()) {
            _p.b bVarA = this.c.a(entry.getKey().longValue(), entry.getValue());
            if (bVarA != null) {
                arrayList.add(bVarA);
            }
        }
        return (_p.b[]) arrayList.toArray(new _p.b[arrayList.size()]);
    }

    public Xn a(int i) {
        Map<Long, String> mapA = this.a.a(i);
        Map<Long, String> mapA2 = this.b.a(i);
        _p _pVar = new _p();
        _pVar.b = b(mapA);
        _pVar.c = a(mapA2);
        return new Xn(mapA.isEmpty() ? -1L : ((Long) Collections.max(mapA.keySet())).longValue(), mapA2.isEmpty() ? -1L : ((Long) Collections.max(mapA2.keySet())).longValue(), _pVar);
    }

    Yn(Pi pi, Oi oi, Cm cm, Un un, Sn sn) {
        this(pi, oi, new Vn(cm, un), new Tn(cm, sn));
    }

    Yn(Pi pi, Oi oi, Vn vn, Tn tn) {
        this.a = pi;
        this.b = oi;
        this.c = vn;
        this.d = tn;
    }

    public void a(Xn xn) {
        long j = xn.a;
        if (j >= 0) {
            this.a.d(j);
        }
        long j2 = xn.b;
        if (j2 >= 0) {
            this.b.d(j2);
        }
    }

    private _p.a[] a(Map<Long, String> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Long, String> entry : map.entrySet()) {
            _p.a aVarA = this.d.a(entry.getKey().longValue(), entry.getValue());
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
        }
        return (_p.a[]) arrayList.toArray(new _p.a[arrayList.size()]);
    }
}
