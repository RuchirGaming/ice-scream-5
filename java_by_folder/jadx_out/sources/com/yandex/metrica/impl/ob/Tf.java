package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.Ye;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Tf<T, C extends Ye> {
    private final AbstractC1343ag<T> a;
    private final C b;

    protected interface a<T> {
        boolean a(T t, W w);
    }

    protected Tf(AbstractC1343ag<T> abstractC1343ag, C c) {
        this.a = abstractC1343ag;
        this.b = c;
    }

    protected boolean a(W w, a<T> aVar) {
        Iterator<? extends T> it = a(w).a().iterator();
        while (it.hasNext()) {
            if (aVar.a(it.next(), w)) {
                return true;
            }
        }
        return false;
    }

    Xf<T> a(W w) {
        return this.a.a(w.l());
    }
}
