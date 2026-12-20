package com.yandex.metrica.impl.ob;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C2003zg extends AbstractC1744pg {
    private final Wo b;
    private final Hj c;
    private final C1657lz d;

    public C2003zg(Qe qe) {
        this(qe, qe.r(), Ba.g().j(), new C1657lz());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        Qe qeA = a();
        if (this.c.d()) {
            return false;
        }
        W wE = qeA.p().X() ? W.e(w) : W.c(w);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appInstaller", (String) C1549hy.a(this.d.a(qeA.j(), qeA.a().b()), ""));
            jSONObject.put("preloadInfo", this.b.a().a());
        } catch (Throwable unused) {
        }
        qeA.u().b(wE.e(jSONObject.toString()));
        this.c.f();
        return false;
    }

    C2003zg(Qe qe, Hj hj, Wo wo, C1657lz c1657lz) {
        super(qe);
        this.c = hj;
        this.b = wo;
        this.d = c1657lz;
    }
}
