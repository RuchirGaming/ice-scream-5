package com.yandex.metrica.impl.ob;

import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Bi implements InterfaceC1481fk<Throwable, Wp> {
    private C1979yi a = new C1979yi();

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ Throwable b(Wp wp) {
        a(wp);
        throw null;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Wp a(Throwable th) {
        return a(th, 1, 0);
    }

    private Wp a(Throwable th, int i, int i2) {
        Wp wp = new Wp();
        wp.c = th.getClass().getName();
        wp.d = (String) C1549hy.a(th.getMessage(), "");
        wp.e = this.a.a(Arrays.asList(C1818sd.b(th)));
        if (th.getCause() != null && i2 < i) {
            wp.f = a(th.getCause(), 30, i2 + 1);
        }
        if (C1818sd.a(19) && i2 < i) {
            a(wp, th.getSuppressed(), i2);
        } else {
            wp.g = new Wp[0];
        }
        return wp;
    }

    public Throwable a(Wp wp) {
        throw new UnsupportedOperationException();
    }

    private void a(Wp wp, Throwable[] thArr, int i) {
        int i2 = 0;
        if (thArr == null) {
            wp.g = new Wp[0];
            return;
        }
        wp.g = new Wp[thArr.length];
        int length = thArr.length;
        int i3 = 0;
        while (i2 < length) {
            wp.g[i3] = a(thArr[i2], 1, i + 1);
            i2++;
            i3++;
        }
    }
}
