package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Sv {
    private final List<Ax> a;

    Sv(List<Ax> list) {
        this.a = list;
    }

    C1628kx.c a(String str) {
        for (Ax ax : this.a) {
            if (ax.a(str)) {
                return ax.a();
            }
        }
        return null;
    }
}
