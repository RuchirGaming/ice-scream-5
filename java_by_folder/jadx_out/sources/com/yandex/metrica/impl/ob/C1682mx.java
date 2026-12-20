package com.yandex.metrica.impl.ob;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1682mx {
    private final b a;
    private final a b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mx$a */
    static class a {
        a() {
        }

        C1359aw a(Ew ew) {
            return new C1359aw(ew.a());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mx$b */
    static class b {
        b() {
        }

        Ew a(C1812rx c1812rx, C1864tx c1864tx, C1655lx c1655lx, C1627kw c1627kw) {
            return new Ew(c1812rx, c1864tx, c1655lx, c1627kw);
        }
    }

    public C1682mx() {
        this(new b(), new a());
    }

    public Uw a(Activity activity, InterfaceC1863tw interfaceC1863tw, C1812rx c1812rx, C1627kw c1627kw, C1864tx c1864tx, C1655lx c1655lx) {
        ViewGroup viewGroup;
        Uw uw = new Uw();
        try {
            viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        } catch (Throwable th) {
            c1864tx.a("ui_parsing_root", th);
            viewGroup = null;
        }
        if (viewGroup != null) {
            Ew ewA = this.a.a(c1812rx, c1864tx, c1655lx, c1627kw);
            uw.a(ewA, viewGroup, interfaceC1863tw);
            if (c1812rx.e) {
                C1359aw c1359awA = this.b.a(ewA);
                Iterator<Sw> it = ewA.b().iterator();
                while (it.hasNext()) {
                    c1359awA.a(it.next());
                }
            }
        }
        return uw;
    }

    C1682mx(b bVar, a aVar) {
        this.a = bVar;
        this.b = aVar;
    }
}
