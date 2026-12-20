package com.yandex.mobile.ads.impl;

import android.view.Surface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class ly implements ln.a, me, mg, ni, sb, tl, wd.a, zh, zi {
    private final xw b;
    private ln e;
    private final CopyOnWriteArraySet<lz> a = new CopyOnWriteArraySet<>();
    private final b d = new b();
    private final lv.b c = new lv.b();

    public ly(xw xwVar) {
        this.b = (xw) xu.b(xwVar);
    }

    public final void a(ln lnVar) {
        xu.b(this.e == null || this.d.a.isEmpty());
        this.e = (ln) xu.b(lnVar);
    }

    public final void a() {
        for (a aVar : new ArrayList(this.d.a)) {
            b(aVar.c, aVar.a);
        }
    }

    @Override // com.yandex.mobile.ads.impl.sb
    public final void a(rx rxVar) {
        p();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.mg
    public final void c(nd ndVar) {
        p();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.mg
    public final void b(String str, long j, long j2) {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.mg
    public final void b(le leVar) {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.mg
    public final void a(int i, long j, long j2) {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.mg
    public final void d(nd ndVar) {
        o();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.me, com.yandex.mobile.ads.impl.mg
    public final void c(int i) {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.me
    public final void b() {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.zi
    public final void a(nd ndVar) {
        p();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.zi
    public final void a(String str, long j, long j2) {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.zi
    public final void a(le leVar) {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.zi
    public final void a(int i, long j) {
        o();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.zi
    public final void b(nd ndVar) {
        o();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.zi
    public final void a(Surface surface) {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.zh, com.yandex.mobile.ads.impl.zi
    public final void a(int i, int i2, int i3, float f) {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.zh
    public final void h() {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.tl
    public final void a(int i, tk.a aVar) {
        this.d.a(i, aVar);
        i(i, aVar);
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.tl
    public final void b(int i, tk.a aVar) {
        i(i, aVar);
        if (this.d.b(aVar)) {
            Iterator<lz> it = this.a.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.tl
    public final void c(int i, tk.a aVar) {
        i(i, aVar);
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.tl
    public final void d(int i, tk.a aVar) {
        i(i, aVar);
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.tl
    public final void e(int i, tk.a aVar) {
        i(i, aVar);
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.tl
    public final void f(int i, tk.a aVar) {
        i(i, aVar);
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.tl
    public final void g(int i, tk.a aVar) {
        this.d.c(aVar);
        i(i, aVar);
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.tl
    public final void h(int i, tk.a aVar) {
        i(i, aVar);
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ln.a
    public final void a(lv lvVar) {
        this.d.a(lvVar);
        p();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ln.a
    public final void c() {
        p();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ln.a
    public final void a(boolean z) {
        p();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ln.a
    public final void b(int i) {
        p();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ln.a
    public final void d() {
        p();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ln.a
    public final void b(boolean z) {
        p();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ln.a
    public final void a(kz kzVar) {
        o();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ln.a
    public final void e() {
        this.d.f();
        p();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ln.a
    public final void f() {
        p();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ln.a
    public final void g() {
        if (this.d.e()) {
            this.d.g();
            p();
            Iterator<lz> it = this.a.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.ni
    public final void j() {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ni
    public final void k() {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ni
    public final void l() {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ni
    public final void m() {
        q();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ni
    public final void n() {
        o();
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @RequiresNonNull({"player"})
    private lz.a a(lv lvVar, int i, tk.a aVar) {
        if (lvVar.a()) {
            aVar = null;
        }
        tk.a aVar2 = aVar;
        long jA = this.b.a();
        boolean z = lvVar == this.e.o() && i == this.e.h();
        long jA2 = 0;
        if (aVar2 != null && aVar2.a()) {
            if (z && this.e.l() == aVar2.b && this.e.m() == aVar2.c) {
                jA2 = this.e.j();
            }
        } else if (z) {
            jA2 = this.e.n();
        } else if (!lvVar.a()) {
            jA2 = kv.a(lvVar.a(i, this.c, 0L).l);
        }
        return new lz.a(jA, lvVar, i, aVar2, jA2, this.e.j(), this.e.k());
    }

    private lz.a a(a aVar) {
        xu.b(this.e);
        if (aVar == null) {
            int iH = this.e.h();
            a aVarA = this.d.a(iH);
            if (aVarA == null) {
                lv lvVarO = this.e.o();
                if (!(iH < lvVarO.b())) {
                    lvVarO = lv.a;
                }
                return a(lvVarO, iH, (tk.a) null);
            }
            aVar = aVarA;
        }
        return a(aVar.b, aVar.c, aVar.a);
    }

    private lz.a o() {
        return a(this.d.b());
    }

    private lz.a p() {
        return a(this.d.a());
    }

    private lz.a q() {
        return a(this.d.c());
    }

    private lz.a i(int i, tk.a aVar) {
        xu.b(this.e);
        if (aVar != null) {
            a aVarA = this.d.a(aVar);
            if (aVarA != null) {
                return a(aVarA);
            }
            return a(lv.a, i, aVar);
        }
        lv lvVarO = this.e.o();
        if (!(i < lvVarO.b())) {
            lvVarO = lv.a;
        }
        return a(lvVarO, i, (tk.a) null);
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    private static final class b {
        private a d;
        private a e;
        private a f;
        private boolean h;
        private final ArrayList<a> a = new ArrayList<>();
        private final HashMap<tk.a, a> b = new HashMap<>();
        private final lv.a c = new lv.a();
        private lv g = lv.a;

        public final a a() {
            if (this.a.isEmpty() || this.g.a() || this.h) {
                return null;
            }
            return this.a.get(0);
        }

        public final a b() {
            return this.e;
        }

        public final a c() {
            return this.f;
        }

        public final a d() {
            if (this.a.isEmpty()) {
                return null;
            }
            ArrayList<a> arrayList = this.a;
            return arrayList.get(arrayList.size() - 1);
        }

        public final a a(tk.a aVar) {
            return this.b.get(aVar);
        }

        public final boolean e() {
            return this.h;
        }

        public final a a(int i) {
            a aVar = null;
            for (int i2 = 0; i2 < this.a.size(); i2++) {
                a aVar2 = this.a.get(i2);
                int iA = this.g.a(aVar2.a.a);
                if (iA != -1 && this.g.a(iA, this.c, false).c == i) {
                    if (aVar != null) {
                        return null;
                    }
                    aVar = aVar2;
                }
            }
            return aVar;
        }

        public final void f() {
            this.e = this.d;
        }

        public final void a(lv lvVar) {
            for (int i = 0; i < this.a.size(); i++) {
                a aVarA = a(this.a.get(i), lvVar);
                this.a.set(i, aVarA);
                this.b.put(aVarA.a, aVarA);
            }
            a aVar = this.f;
            if (aVar != null) {
                this.f = a(aVar, lvVar);
            }
            this.g = lvVar;
            this.e = this.d;
        }

        public final void g() {
            this.h = false;
            this.e = this.d;
        }

        public final void a(int i, tk.a aVar) {
            int iA = this.g.a(aVar.a);
            boolean z = iA != -1;
            lv lvVar = z ? this.g : lv.a;
            if (z) {
                i = this.g.a(iA, this.c, false).c;
            }
            a aVar2 = new a(aVar, lvVar, i);
            this.a.add(aVar2);
            this.b.put(aVar, aVar2);
            this.d = this.a.get(0);
            if (this.a.size() != 1 || this.g.a()) {
                return;
            }
            this.e = this.d;
        }

        public final boolean b(tk.a aVar) {
            a aVarRemove = this.b.remove(aVar);
            if (aVarRemove == null) {
                return false;
            }
            this.a.remove(aVarRemove);
            a aVar2 = this.f;
            if (aVar2 != null && aVar.equals(aVar2.a)) {
                this.f = this.a.isEmpty() ? null : this.a.get(0);
            }
            if (this.a.isEmpty()) {
                return true;
            }
            this.d = this.a.get(0);
            return true;
        }

        public final void c(tk.a aVar) {
            this.f = this.b.get(aVar);
        }

        private a a(a aVar, lv lvVar) {
            int iA = lvVar.a(aVar.a.a);
            if (iA == -1) {
                return aVar;
            }
            return new a(aVar.a, lvVar, lvVar.a(iA, this.c, false).c);
        }
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    private static final class a {
        public final tk.a a;
        public final lv b;
        public final int c;

        public a(tk.a aVar, lv lvVar, int i) {
            this.a = aVar;
            this.b = lvVar;
            this.c = i;
        }
    }

    @Override // com.yandex.mobile.ads.impl.wd.a
    public final void i() {
        a(this.d.d());
        Iterator<lz> it = this.a.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
