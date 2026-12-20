package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.CounterConfiguration;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1476ff extends Qe implements Or, Nr {
    private final C1608kd A;
    private final Sb B;
    private final Di C;
    private final Tb D;
    private final Wr y;
    private final Yr z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ff$a */
    public class a implements Wr.a {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.Wr.a
        public void a(Xr xr, Rr rr) {
            C1476ff.this.a(new W().a(xr.a()).c(C1789ra.a.EVENT_TYPE_SEND_REFERRER.b()));
        }
    }

    public C1476ff(Context context, C1411cu c1411cu, Le le, Ge.a aVar, Wr wr, C1608kd c1608kd, AbstractC1518gu abstractC1518gu) {
        this(context, le, new Qe.a(), new C1741pd(), new C1841ta(), new C1503gf(context, le, aVar, abstractC1518gu, c1411cu, new C1396cf(c1608kd), Ba.g().p().e(), C1818sd.c(context, le.b())), wr, c1608kd);
    }

    private void I() {
        w().b(p().K()).a();
    }

    @Override // com.yandex.metrica.impl.ob.Qe
    public void G() {
        this.y.a(this.z);
    }

    @Override // com.yandex.metrica.impl.ob.Or
    public boolean c() {
        return i().s();
    }

    @Override // com.yandex.metrica.impl.ob.Nr
    public void d() {
        i().r();
    }

    @Override // com.yandex.metrica.impl.ob.Qe, com.yandex.metrica.impl.ob.Te
    public void destroy() {
        this.C.b();
        this.y.b(this.z);
        super.destroy();
    }

    @Override // com.yandex.metrica.impl.ob.Qe
    public CounterConfiguration.a v() {
        return CounterConfiguration.a.MAIN;
    }

    @Override // com.yandex.metrica.impl.ob.Qe, com.yandex.metrica.impl.ob.InterfaceC1342af
    public synchronized void a(Ge.a aVar) {
        super.a(aVar);
        I();
        this.A.a(aVar.l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file) {
        this.B.a(file.getAbsolutePath(), new C1449ef(this), true);
    }

    C1476ff(Context context, Le le, Qe.a aVar, C1741pd c1741pd, C1841ta c1841ta, C1503gf c1503gf, Wr wr, C1608kd c1608kd) {
        super(context, le, aVar, c1741pd, c1503gf);
        this.y = wr;
        Yf yfN = n();
        yfN.a(C1789ra.a.EVENT_TYPE_REGULAR, new Sg(yfN.a()));
        this.z = c1503gf.b(this);
        this.A = c1608kd;
        Tb tbA = c1503gf.a(this);
        this.D = tbA;
        this.B = c1503gf.a(tbA, i());
        Di diA = c1503gf.a(c1841ta, new C1423df(this));
        this.C = diA;
        diA.a();
        this.B.a();
    }
}
