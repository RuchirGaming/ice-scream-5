package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class _h extends Yh {
    private final Uh b;
    private final Vd c;

    public _h(Context context, Uh uh, Vd vd) {
        super(context);
        this.b = uh;
        this.c = vd;
    }

    @Override // com.yandex.metrica.impl.ob.Yh
    public void a(Bundle bundle, Vh vh) {
        this.b.a();
        Vd vd = this.c;
        if (vd != null) {
            vd.a(a());
        }
        if (vh != null) {
            vh.a();
        }
    }
}
