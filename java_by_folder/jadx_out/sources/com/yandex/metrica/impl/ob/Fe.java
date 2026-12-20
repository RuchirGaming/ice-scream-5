package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Fe extends Qe {
    public Fe(Context context, C1411cu c1411cu, Le le, Ge.a aVar, C1650ls.e eVar, AbstractC1518gu abstractC1518gu) {
        this(context, le, new Qe.a(), new C1741pd(), new Se(context, le, aVar, abstractC1518gu, c1411cu, eVar, Ba.g().p().e(), C1818sd.c(context, le.b())));
    }

    @Override // com.yandex.metrica.impl.ob.Qe
    public CounterConfiguration.a v() {
        return CounterConfiguration.a.APPMETRICA;
    }

    Fe(Context context, Le le, Qe.a aVar, C1741pd c1741pd, Se se) {
        super(context, le, aVar, c1741pd, se);
    }
}
