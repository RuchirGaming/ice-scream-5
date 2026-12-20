package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Gc implements Kv {
    final /* synthetic */ C1353aq a;
    final /* synthetic */ Hc b;

    Gc(Hc hc, C1353aq c1353aq) {
        this.b = hc;
        this.a = c1353aq;
    }

    private void b(Jv jv, C1353aq c1353aq) {
        List<Bv> listD = jv.d();
        if (C1818sd.b(listD)) {
            return;
        }
        c1353aq.g = new C1353aq.f[listD.size()];
        for (int i = 0; i < listD.size(); i++) {
            c1353aq.g[i] = C1947xc.a(listD.get(i));
            this.b.x += C1363b.a(c1353aq.g[i]);
            this.b.x += C1363b.d(10);
        }
    }

    @Override // com.yandex.metrica.impl.ob.Kv
    public void a(Jv jv) {
        a(jv, this.a);
        b(jv, this.a);
    }

    private void a(Jv jv, C1353aq c1353aq) {
        List<String> listC = jv.c();
        if (C1818sd.b(listC)) {
            return;
        }
        c1353aq.f = new String[listC.size()];
        for (int i = 0; i < listC.size(); i++) {
            String str = listC.get(i);
            if (!TextUtils.isEmpty(str)) {
                String[] strArr = c1353aq.f;
                strArr[i] = str;
                this.b.x += C1363b.a(strArr[i]);
                this.b.x += C1363b.d(9);
            }
        }
    }
}
