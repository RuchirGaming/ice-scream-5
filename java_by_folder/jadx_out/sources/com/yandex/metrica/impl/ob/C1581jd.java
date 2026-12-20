package com.yandex.metrica.impl.ob;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1581jd extends AbstractC1393cc<C1911vs, Du> {
    private final C1437du o;
    private Du p;
    private Tt q;
    private final C1704ns r;

    public C1581jd(C1437du c1437du, C1704ns c1704ns) {
        this(c1437du, c1704ns, new C1911vs(new C1623ks()), new C1528hd());
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected void C() {
        if (this.q == null) {
            this.q = Tt.UNKNOWN;
        }
        this.o.a(this.q);
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public boolean D() {
        return true;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected void a(Uri.Builder builder) {
        ((C1911vs) this.j).a(builder, this.r);
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected void b(Throwable th) {
        this.q = Tt.NETWORK;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public Zb.a d() {
        return Zb.a.STARTUP;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public Nt m() {
        return this.r.v();
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected boolean t() {
        a("Accept-Encoding", "encrypted");
        return this.o.e();
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public boolean w() {
        Du duF = F();
        this.p = duF;
        boolean z = duF != null;
        if (!z) {
            this.q = Tt.PARSE;
        }
        return z;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public void x() {
        super.x();
        this.q = Tt.NETWORK;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected void y() {
        Map<String, List<String>> map;
        Du du = this.p;
        if (du == null || (map = this.g) == null) {
            return;
        }
        this.o.a(du, this.r, map);
    }

    C1581jd(C1437du c1437du, C1704ns c1704ns, C1911vs c1911vs, C1528hd c1528hd) {
        super(c1528hd, c1911vs);
        this.o = c1437du;
        this.r = c1704ns;
        a(c1704ns.N());
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public String b() {
        return "Startup task for component: " + this.o.a().toString();
    }
}
