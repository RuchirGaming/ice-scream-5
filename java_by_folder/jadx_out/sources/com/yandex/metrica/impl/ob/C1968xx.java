package com.yandex.metrica.impl.ob;

import android.app.Activity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1968xx {
    private Runnable a;
    private final Gy b;
    private final Vv c;
    private final Vw d;
    private final C1600jw e;
    private final a f;
    private final List<InterfaceC1838sx> g;
    private final List<Jw> h;
    private final C1654lw.a i;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xx$a */
    static class a {
        a() {
        }

        private boolean b(List<InterfaceC1761px> list, List<InterfaceC1838sx> list2, Xw xw) {
            Iterator<InterfaceC1761px> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().a(xw)) {
                    return true;
                }
            }
            Iterator<InterfaceC1838sx> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (it2.next().a(xw)) {
                    return true;
                }
            }
            return false;
        }

        InterfaceC1863tw a(List<InterfaceC1761px> list, List<InterfaceC1838sx> list2, Xw xw) {
            return b(list, list2, xw) ? new Iw() : new Zv();
        }
    }

    C1968xx(Gy gy, Vv vv, C1600jw c1600jw) {
        this(gy, vv, c1600jw, new Vw(), new a(), Collections.emptyList(), new C1654lw.a());
    }

    C1968xx(Gy gy, Vv vv, C1600jw c1600jw, Vw vw, a aVar, List<Jw> list, C1654lw.a aVar2) {
        this.g = new ArrayList();
        this.b = gy;
        this.c = vv;
        this.e = c1600jw;
        this.d = vw;
        this.f = aVar;
        this.h = list;
        this.i = aVar2;
    }

    void a(InterfaceC1838sx... interfaceC1838sxArr) {
        this.g.addAll(Arrays.asList(interfaceC1838sxArr));
    }

    void a(Activity activity, long j, Xw xw, C1812rx c1812rx, List<InterfaceC1761px> list) {
        boolean zA = a(activity, c1812rx);
        Runnable runnableA = a(activity, xw, c1812rx, this.i.a(this.e, xw), list, zA);
        Runnable runnable = this.a;
        if (runnable != null) {
            this.b.a(runnable);
        }
        this.a = runnableA;
        a(activity, zA);
        this.b.a(runnableA, j);
    }

    private Runnable a(Activity activity, Xw xw, C1812rx c1812rx, C1654lw c1654lw, List<InterfaceC1761px> list, boolean z) {
        return new RunnableC1942wx(this, list, xw, activity, c1812rx, c1654lw, z);
    }

    private void a(Activity activity, boolean z) {
        Iterator<InterfaceC1838sx> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().a(activity, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, long j) {
        Iterator<InterfaceC1838sx> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().a(activity, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<InterfaceC1761px> list, Uw uw, List<C1628kx> list2, Activity activity, Xw xw, C1654lw c1654lw, long j) {
        Iterator<InterfaceC1761px> it = list.iterator();
        while (it.hasNext()) {
            it.next().a(j, activity, uw, list2, xw, c1654lw);
        }
        Iterator<InterfaceC1838sx> it2 = this.g.iterator();
        while (it2.hasNext()) {
            it2.next().a(j, activity, uw, list2, xw, c1654lw);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<InterfaceC1761px> list, Throwable th, C1812rx c1812rx) {
        Iterator<InterfaceC1761px> it = list.iterator();
        while (it.hasNext()) {
            it.next().a(th, c1812rx);
        }
        Iterator<InterfaceC1838sx> it2 = this.g.iterator();
        while (it2.hasNext()) {
            it2.next().a(th, c1812rx);
        }
    }

    private boolean a(Activity activity, C1812rx c1812rx) {
        Iterator<Jw> it = this.h.iterator();
        while (it.hasNext()) {
            if (it.next().a(activity, c1812rx)) {
                return true;
            }
        }
        return false;
    }
}
