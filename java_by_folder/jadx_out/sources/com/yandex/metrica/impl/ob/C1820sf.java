package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1820sf extends Gf {
    C1820sf() {
    }

    @Override // com.yandex.metrica.impl.ob.Gf, com.yandex.metrica.impl.ob.Af
    public Lf a(Context context, Le le, Ge.a aVar, C1437du c1437du) {
        return new Lf(context, le, aVar, c1437du.d(), new C1625ku(), CounterConfiguration.a.APPMETRICA);
    }

    @Override // com.yandex.metrica.impl.ob.Gf, com.yandex.metrica.impl.ob.Af
    public Qe b(Context context, Le le, Ge.a aVar, C1437du c1437du) {
        return new Fe(context, c1437du.d(), le, aVar, new C1743pf(Ba.g().s()), new C1625ku());
    }
}
