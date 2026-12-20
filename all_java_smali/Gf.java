package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Gf implements InterfaceC1924wf, Af<Qe> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1924wf
    public InterfaceC1898vf a(Context context, Bf bf, C1846tf c1846tf, Ge ge) {
        return new Ff(context, bf.b(new Le(c1846tf.b(), c1846tf.a()), ge, new C1583jf(this)));
    }

    @Override // com.yandex.metrica.impl.ob.Af
    public Qe b(Context context, Le le, Ge.a aVar, C1437du c1437du) {
        return new C1717of(context, le, aVar, Ba.g().s(), c1437du.d(), new C1545hu(c1437du));
    }

    @Override // com.yandex.metrica.impl.ob.Af
    public Lf a(Context context, Le le, Ge.a aVar, C1437du c1437du) {
        return new Lf(context, le, aVar, c1437du.d(), new C1545hu(c1437du), CounterConfiguration.a.MANUAL);
    }
}
