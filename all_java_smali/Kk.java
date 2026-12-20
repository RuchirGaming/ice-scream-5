package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Kk implements InterfaceC1774qk<C1411cu, C1702nq> {
    private C1851tk a = new C1851tk();
    private C1929wk b = new C1929wk();
    private Jk c = new Jk();
    private C2007zk d = new C2007zk();
    private Fk e = new Fk();
    private C1561ik f = new C1561ik();
    private C1955xk g = new C1955xk();
    private Lk h = new Lk();
    private Hk i = new Hk();
    private C1722ok j = new C1722ok();
    private Nk k = new Nk();
    private Wk l = new Wk();
    private Vk m = new Vk();
    private Mk n = new Mk();
    private C1454ek o = new C1454ek();
    private C1535hk p = new C1535hk();

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq a(C1411cu c1411cu) {
        C1702nq c1702nq = new C1702nq();
        c1702nq.E = c1411cu.I;
        c1702nq.F = c1411cu.J;
        c1702nq.l = new C1702nq.g[c1411cu.r.size()];
        Iterator<C1377bn> it = c1411cu.r.iterator();
        int i = 0;
        while (it.hasNext()) {
            c1702nq.l[i] = this.a.a(it.next());
            i++;
        }
        String str = c1411cu.a;
        if (str != null) {
            c1702nq.b = str;
        }
        String str2 = c1411cu.b;
        if (str2 != null) {
            c1702nq.A = str2;
        }
        String str3 = c1411cu.c;
        if (str3 != null) {
            c1702nq.C = str3;
        }
        String str4 = c1411cu.d;
        if (str4 != null) {
            c1702nq.B = str4;
        }
        List<String> list = c1411cu.j;
        if (list != null) {
            c1702nq.h = (String[]) list.toArray(new String[list.size()]);
        }
        List<String> list2 = c1411cu.k;
        if (list2 != null) {
            c1702nq.i = (String[]) list2.toArray(new String[list2.size()]);
        }
        List<String> list3 = c1411cu.e;
        if (list3 != null) {
            c1702nq.d = (String[]) list3.toArray(new String[list3.size()]);
        }
        List<String> list4 = c1411cu.i;
        if (list4 != null) {
            c1702nq.g = (String[]) list4.toArray(new String[list4.size()]);
        }
        List<String> list5 = c1411cu.l;
        if (list5 != null) {
            c1702nq.v = (String[]) list5.toArray(new String[list5.size()]);
        }
        List<String> list6 = c1411cu.m;
        if (list6 != null) {
            c1702nq.j = (String[]) list6.toArray(new String[list6.size()]);
        }
        Pn pn = c1411cu.s;
        if (pn != null) {
            c1702nq.m = this.b.a(pn);
        }
        Pt pt = c1411cu.t;
        if (pt != null) {
            c1702nq.n = this.c.a(pt);
        }
        Lt lt = c1411cu.C;
        if (lt != null) {
            c1702nq.H = this.d.a(lt);
        }
        String str5 = c1411cu.n;
        if (str5 != null) {
            c1702nq.p = str5;
        }
        String str6 = c1411cu.f;
        if (str6 != null) {
            c1702nq.e = str6;
        }
        String str7 = c1411cu.g;
        if (str7 != null) {
            c1702nq.f = str7;
        }
        String str8 = c1411cu.h;
        if (str8 != null) {
            c1702nq.D = str8;
        }
        String str9 = c1411cu.u;
        if (str9 != null) {
            c1702nq.t = str9;
        }
        String str10 = c1411cu.v;
        if (str10 != null) {
            c1702nq.Q = str10;
        }
        c1702nq.k = this.f.a(c1411cu.q);
        String str11 = c1411cu.o;
        if (str11 != null) {
            c1702nq.q = str11;
        }
        String str12 = c1411cu.p;
        if (str12 != null) {
            c1702nq.r = str12;
        }
        c1702nq.s = c1411cu.y;
        c1702nq.c = c1411cu.w;
        c1702nq.x = c1411cu.x;
        Nt nt = c1411cu.G;
        c1702nq.K = nt.a;
        c1702nq.L = nt.b;
        List<Mt> list7 = c1411cu.z;
        if (list7 != null) {
            c1702nq.o = a(list7);
        }
        String str13 = c1411cu.A;
        if (str13 != null) {
            c1702nq.u = str13;
        }
        List<String> list8 = c1411cu.S;
        c1702nq.U = (String[]) list8.toArray(new String[list8.size()]);
        List<C1803ro> list9 = c1411cu.D;
        if (list9 != null) {
            c1702nq.y = this.g.a(list9);
        }
        Ot ot = c1411cu.E;
        if (ot != null) {
            c1702nq.z = this.i.a(ot);
        }
        C1464eu c1464eu = c1411cu.B;
        if (c1464eu != null) {
            c1702nq.w = this.h.a(c1464eu);
        }
        c1702nq.G = c1411cu.K;
        Kt kt = c1411cu.F;
        if (kt != null) {
            c1702nq.I = this.j.a(kt);
        }
        At at = c1411cu.L;
        if (at != null) {
            c1702nq.J = this.k.a(at);
        }
        C1812rx c1812rx = c1411cu.M;
        if (c1812rx != null) {
            c1702nq.M = this.l.a(c1812rx);
        }
        Zw zw = c1411cu.N;
        if (zw != null) {
            c1702nq.O = this.m.a(zw);
        }
        Zw zw2 = c1411cu.O;
        if (zw2 != null) {
            c1702nq.P = this.m.a(zw2);
        }
        Zw zw3 = c1411cu.P;
        if (zw3 != null) {
            c1702nq.N = this.m.a(zw3);
        }
        C1491fu c1491fu = c1411cu.H;
        if (c1491fu != null) {
            c1702nq.R = this.n.a(c1491fu);
        }
        Bt bt = c1411cu.Q;
        if (bt != null) {
            c1702nq.S = this.o.a(bt);
        }
        c1702nq.T = this.p.a(c1411cu.R);
        return c1702nq;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1411cu b(C1702nq c1702nq) {
        C1411cu.a aVarF = new C1411cu.a(this.f.b(c1702nq.k)).m(c1702nq.b).b(c1702nq.A).c(c1702nq.C).d(c1702nq.B).f(c1702nq.p).g(c1702nq.e).i(Arrays.asList(c1702nq.d)).e(Arrays.asList(c1702nq.g)).b(Arrays.asList(c1702nq.i)).c(Arrays.asList(c1702nq.h)).k(c1702nq.f).l(c1702nq.D).a(Arrays.asList(c1702nq.v)).g(Arrays.asList(c1702nq.j)).e(c1702nq.t).j(c1702nq.Q).i(c1702nq.q).h(c1702nq.r).c(c1702nq.s).c(c1702nq.c).a(c1702nq.x).j(a(c1702nq.o)).b(c1702nq.E).a(c1702nq.F).a(c1702nq.u).b(c1702nq.G).a(new Nt(c1702nq.K, c1702nq.L)).f(Arrays.asList(c1702nq.U));
        if (c1702nq.l != null) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                C1702nq.g[] gVarArr = c1702nq.l;
                if (i >= gVarArr.length) {
                    break;
                }
                arrayList.add(this.a.b(gVarArr[i]));
                i++;
            }
            aVarF.d(arrayList);
        }
        C1702nq.t tVar = c1702nq.m;
        if (tVar != null) {
            aVarF.a(this.b.b(tVar));
        }
        C1702nq.l lVar = c1702nq.n;
        if (lVar != null) {
            aVarF.a(this.c.b(lVar));
        }
        C1702nq.i iVar = c1702nq.H;
        if (iVar != null) {
            aVarF.a(this.d.b(iVar));
        }
        C1702nq.h[] hVarArr = c1702nq.y;
        if (hVarArr != null) {
            aVarF.h(this.g.b(hVarArr));
        }
        C1702nq.k kVar = c1702nq.z;
        if (kVar != null) {
            aVarF.a(this.i.b(kVar));
        }
        C1702nq.m mVar = c1702nq.w;
        if (mVar != null) {
            aVarF.a(this.h.b(mVar));
        }
        C1702nq.f fVar = c1702nq.I;
        if (fVar != null) {
            aVarF.a(this.j.b(fVar));
        }
        C1702nq.a aVar = c1702nq.J;
        if (aVar != null) {
            aVarF.a(this.k.b(aVar));
        }
        C1702nq.q qVar = c1702nq.M;
        if (qVar != null) {
            aVarF.a(this.l.b(qVar));
        }
        C1702nq.p pVar = c1702nq.O;
        if (pVar != null) {
            aVarF.b(this.m.b(pVar));
        }
        C1702nq.p pVar2 = c1702nq.P;
        if (pVar2 != null) {
            aVarF.c(this.m.b(pVar2));
        }
        C1702nq.p pVar3 = c1702nq.N;
        if (pVar3 != null) {
            aVarF.a(this.m.b(pVar3));
        }
        C1702nq.n nVar = c1702nq.R;
        if (nVar != null) {
            aVarF.a(this.n.b(nVar));
        }
        C1702nq.b bVar = c1702nq.S;
        if (bVar != null) {
            aVarF.a(this.o.b(bVar));
        }
        C1702nq.d dVar = c1702nq.T;
        if (dVar != null) {
            aVarF.a(this.p.b(dVar));
        }
        return aVarF.a();
    }

    private C1702nq.j[] a(List<Mt> list) {
        C1702nq.j[] jVarArr = new C1702nq.j[list.size()];
        Iterator<Mt> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            jVarArr[i] = this.e.a(it.next());
            i++;
        }
        return jVarArr;
    }

    private List<Mt> a(C1702nq.j[] jVarArr) {
        ArrayList arrayList = new ArrayList(jVarArr.length);
        for (C1702nq.j jVar : jVarArr) {
            arrayList.add(this.e.b(jVar));
        }
        return arrayList;
    }
}
