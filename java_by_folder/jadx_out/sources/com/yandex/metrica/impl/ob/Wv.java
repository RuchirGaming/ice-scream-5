package com.yandex.metrica.impl.ob;

import android.app.Activity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Wv implements InterfaceC1838sx {
    private final Ja a;
    private final Nw b;
    private final InterfaceC1468ey c;
    private Map<Long, Long> d;

    Wv() {
        this(C1490ft.a(), new Nw(), new C1441dy());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1838sx
    public synchronized void a(Activity activity, long j) {
        this.d.put(Long.valueOf(j), Long.valueOf(this.c.a()));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1838sx
    public void a(Activity activity, boolean z) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1761px
    public void a(Throwable th, C1812rx c1812rx) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1761px
    public boolean a(Xw xw) {
        return false;
    }

    Wv(Ja ja, Nw nw, InterfaceC1468ey interfaceC1468ey) {
        this.d = new HashMap();
        this.a = ja;
        this.b = nw;
        this.c = interfaceC1468ey;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1761px
    public synchronized void a(long j, Activity activity, Uw uw, List<C1628kx> list, Xw xw, C1654lw c1654lw) {
        long jA = this.c.a();
        Long l = this.d.get(Long.valueOf(j));
        if (l != null) {
            this.d.remove(Long.valueOf(j));
            this.a.reportEvent("ui_parsing_time", this.b.a(jA - l.longValue()).toString());
        } else {
            this.a.reportError("ui_parsing_diagnostics", new IllegalStateException("Unexpected situation: no start time"));
        }
    }
}
