package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Mh {
    private final Ox a;
    private final Oh b;

    public Mh(Context context) {
        this(new Ox(), new Oh(context));
    }

    public Long a(List<Pm> list) {
        if (C1818sd.b(list)) {
            return null;
        }
        Pm pm = list.get(Math.min(this.b.a(), list.size()) - 1);
        long jA = pm.a;
        long j = pm.b;
        if (jA != j) {
            jA = this.a.a(jA, j);
        }
        return Long.valueOf(jA);
    }

    Mh(Ox ox, Oh oh) {
        this.a = ox;
        this.b = oh;
    }
}
