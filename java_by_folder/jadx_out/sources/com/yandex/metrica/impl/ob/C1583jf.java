package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.impl.ob.InterfaceC1342af;
import com.yandex.metrica.impl.ob.Ye;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1583jf<COMPONENT extends InterfaceC1342af & Ye> implements Ue<Cif> {
    private final Af<COMPONENT> a;

    public C1583jf(Af<COMPONENT> af) {
        this.a = af;
    }

    @Override // com.yandex.metrica.impl.ob.Ue
    public Cif a(Context context, Le le, Ge ge) {
        return new Cif(context, le, ge, this.a);
    }
}
