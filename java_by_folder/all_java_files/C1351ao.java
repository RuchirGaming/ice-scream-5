package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1351ao extends C1435ds {
    private final _m u;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ao$a */
    public static class a {
        public final C1411cu a;
        public final _m b;

        public a(C1411cu c1411cu, _m _mVar) {
            this.a = c1411cu;
            this.b = _mVar;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ao$b */
    protected static class b implements C1435ds.d<C1351ao, a> {
        private final Context a;

        protected b(Context context) {
            this.a = context;
        }

        @Override // com.yandex.metrica.impl.ob.C1435ds.d
        public C1351ao a(a aVar) {
            C1351ao c1351ao = new C1351ao(aVar.b);
            Context context = this.a;
            c1351ao.b(C1818sd.a(context, context.getPackageName()));
            Context context2 = this.a;
            c1351ao.a(C1818sd.b(context2, context2.getPackageName()));
            c1351ao.i((String) C1549hy.a(S.a(this.a).a(aVar.a), ""));
            c1351ao.a(aVar.a);
            c1351ao.a(S.a(this.a));
            c1351ao.h(this.a.getPackageName());
            c1351ao.j(aVar.a.a);
            c1351ao.d(aVar.a.b);
            c1351ao.e(aVar.a.c);
            c1351ao.a(Ba.g().q().a(this.a));
            return c1351ao;
        }
    }

    public _m D() {
        return this.u;
    }

    public List<String> E() {
        return A().i;
    }

    private C1351ao(_m _mVar) {
        this.u = _mVar;
    }
}
