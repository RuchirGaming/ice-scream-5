package com.yandex.metrica.impl.ob;

import com.yandex.metrica.IReporter;
import java.util.HashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1770qg extends AbstractC1744pg {
    private final IReporter b;

    public C1770qg(Qe qe, IReporter iReporter) {
        super(qe);
        this.b = iReporter;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        C1452ei c1452eiA = C1452ei.a(w.l());
        HashMap map = new HashMap();
        map.put("type", c1452eiA.b);
        map.put("delivery_method", c1452eiA.c);
        this.b.reportEvent("crash_saved", map);
        return false;
    }
}
