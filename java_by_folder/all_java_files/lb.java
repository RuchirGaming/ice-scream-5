package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.C;
import com.ironsource.sdk.constants.Constants;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class lb extends kt implements la {
    final vz b;
    private final lp[] c;
    private final vy d;
    private final Handler e;
    private final lc f;
    private final Handler g;
    private final CopyOnWriteArrayList<kt.a> h;
    private final lv.a i;
    private final ArrayDeque<Runnable> j;
    private tk k;
    private boolean l;
    private int m;
    private int n;
    private boolean o;
    private int p;
    private boolean q;
    private boolean r;
    private int s;
    private lm t;
    private lt u;
    private ll v;
    private int w;
    private int x;
    private long y;

    public lb(lp[] lpVarArr, vy vyVar, lg lgVar, wd wdVar, xw xwVar, Looper looper) {
        ye.b("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.11.7] [" + yw.e + Constants.RequestParameters.RIGHT_BRACKETS);
        xu.b(lpVarArr.length > 0);
        this.c = (lp[]) xu.b(lpVarArr);
        this.d = (vy) xu.b(vyVar);
        this.l = false;
        this.n = 0;
        this.o = false;
        this.h = new CopyOnWriteArrayList<>();
        this.b = new vz(new lr[lpVarArr.length], new vv[lpVarArr.length], null);
        this.i = new lv.a();
        this.t = lm.a;
        this.u = lt.e;
        this.m = 0;
        this.e = new Handler(looper) { // from class: com.yandex.mobile.ads.impl.lb.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                lb.this.a(message);
            }
        };
        this.v = ll.a(0L, this.b);
        this.j = new ArrayDeque<>();
        this.f = new lc(lpVarArr, vyVar, this.b, lgVar, wdVar, this.l, this.n, this.o, this.e, xwVar);
        this.g = new Handler(this.f.b());
    }

    public final Looper c() {
        return this.e.getLooper();
    }

    public final void a(ln.a aVar) {
        this.h.addIfAbsent(new kt.a(aVar));
    }

    public final void b(ln.a aVar) {
        for (kt.a aVar2 : this.h) {
            if (aVar2.a.equals(aVar)) {
                aVar2.a();
                this.h.remove(aVar2);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final int d() {
        return this.v.e;
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final int e() {
        return this.m;
    }

    public final void a(tk tkVar) {
        this.k = tkVar;
        ll llVarA = a(true, true, true, 2);
        this.q = true;
        this.p++;
        this.f.a(tkVar);
        a(llVarA, false, 4, 1, false);
    }

    public final void a(final boolean z, final int i) {
        boolean zA = a();
        boolean z2 = this.l && this.m == 0;
        boolean z3 = z && i == 0;
        if (z2 != z3) {
            this.f.a(z3);
        }
        final boolean z4 = this.l != z;
        final boolean z5 = this.m != i;
        this.l = z;
        this.m = i;
        final boolean zA2 = a();
        final boolean z6 = zA != zA2;
        if (z4 || z5 || z6) {
            final int i2 = this.v.e;
            a(new kt.b() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$lb$8sQnDRCp_tryVAXktG9AnpKBJ-U
                @Override // com.yandex.mobile.ads.impl.kt.b
                public final void invokeListener(ln.a aVar) {
                    lb.a(z4, z, i2, z5, i, z6, zA2, aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(boolean z, boolean z2, int i, boolean z3, int i2, boolean z4, boolean z5, ln.a aVar) {
        if (z) {
            aVar.b(i);
        }
        if (z3) {
            aVar.d();
        }
        if (z4) {
            aVar.b(z5);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final boolean f() {
        return this.l;
    }

    public final void g() {
        ye.b("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.11.7] [" + yw.e + "] [" + ld.a() + Constants.RequestParameters.RIGHT_BRACKETS);
        this.k = null;
        this.f.a();
        this.e.removeCallbacksAndMessages(null);
        this.v = a(false, false, false, 1);
    }

    public final lo a(lo.b bVar) {
        return new lo(this.f, bVar, this.v.a, h(), this.g);
    }

    private int p() {
        if (r()) {
            return this.x;
        }
        return this.v.a.a(this.v.b.a);
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final int h() {
        if (r()) {
            return this.w;
        }
        return this.v.a.a(this.v.b.a, this.i).c;
    }

    public final long i() {
        if (q()) {
            tk.a aVar = this.v.b;
            this.v.a.a(aVar.a, this.i);
            return kv.a(this.i.c(aVar.b, aVar.c));
        }
        return b();
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final long j() {
        if (r()) {
            return this.y;
        }
        if (this.v.b.a()) {
            return kv.a(this.v.m);
        }
        tk.a aVar = this.v.b;
        long jA = kv.a(this.v.m);
        this.v.a.a(aVar.a, this.i);
        return jA + this.i.a();
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final long k() {
        return kv.a(this.v.l);
    }

    private boolean q() {
        return !r() && this.v.b.a();
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final int l() {
        if (q()) {
            return this.v.b.b;
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final int m() {
        if (q()) {
            return this.v.b.c;
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final long n() {
        if (q()) {
            this.v.a.a(this.v.b.a, this.i);
            if (this.v.d != C.TIME_UNSET) {
                return this.i.a() + kv.a(this.v.d);
            }
            return kv.a(this.v.a.a(h(), this.a, 0L).l);
        }
        return j();
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final lv o() {
        return this.v.a;
    }

    final void a(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                final lm lmVar = (lm) message.obj;
                if (message.arg1 != 0) {
                    this.s--;
                }
                if (this.s != 0 || this.t.equals(lmVar)) {
                    return;
                }
                this.t = lmVar;
                a(new kt.b() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$lb$Tfzy2wWen0XdZWXDjV2GSx7K1a4
                    @Override // com.yandex.mobile.ads.impl.kt.b
                    public final void invokeListener(ln.a aVar) {
                        lm lmVar2 = lmVar;
                        aVar.f();
                    }
                });
                return;
            }
            throw new IllegalStateException();
        }
        ll llVarA = (ll) message.obj;
        int i2 = message.arg1;
        boolean z = message.arg2 != -1;
        int i3 = message.arg2;
        int i4 = this.p - i2;
        this.p = i4;
        if (i4 == 0) {
            if (llVarA.c == C.TIME_UNSET) {
                llVarA = llVarA.a(llVarA.b, 0L, llVarA.d, llVarA.l);
            }
            ll llVar = llVarA;
            if (!this.v.a.a() && llVar.a.a()) {
                this.x = 0;
                this.w = 0;
                this.y = 0L;
            }
            int i5 = this.q ? 0 : 2;
            boolean z2 = this.r;
            this.q = false;
            this.r = false;
            a(llVar, z, i3, i5, z2);
        }
    }

    private ll a(boolean z, boolean z2, boolean z3, int i) {
        if (z) {
            this.w = 0;
            this.x = 0;
            this.y = 0L;
        } else {
            this.w = h();
            this.x = p();
            this.y = j();
        }
        boolean z4 = z || z2;
        tk.a aVarA = z4 ? this.v.a(this.a, this.i) : this.v.b;
        long j = z4 ? 0L : this.v.m;
        return new ll(z2 ? lv.a : this.v.a, aVarA, j, z4 ? C.TIME_UNSET : this.v.d, i, z3 ? null : this.v.f, false, z2 ? tv.a : this.v.h, z2 ? this.b : this.v.i, aVarA, j, 0L, j);
    }

    private void a(ll llVar, boolean z, int i, int i2, boolean z2) {
        boolean zA = a();
        ll llVar2 = this.v;
        this.v = llVar;
        a(new a(llVar, llVar2, this.h, this.d, z, i, i2, z2, this.l, zA != a()));
    }

    private void a(final kt.b bVar) {
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.h);
        a(new Runnable() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$lb$B3ulIYDr76TtjpWcK7b_NgoCunY
            @Override // java.lang.Runnable
            public final void run() {
                lb.b(copyOnWriteArrayList, bVar);
            }
        });
    }

    private void a(Runnable runnable) {
        boolean z = !this.j.isEmpty();
        this.j.addLast(runnable);
        if (z) {
            return;
        }
        while (!this.j.isEmpty()) {
            this.j.peekFirst().run();
            this.j.removeFirst();
        }
    }

    private boolean r() {
        return this.v.a.a() || this.p > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class a implements Runnable {
        private final ll a;
        private final CopyOnWriteArrayList<kt.a> b;
        private final vy c;
        private final boolean d;
        private final int e;
        private final int f;
        private final boolean g;
        private final boolean h;
        private final boolean i;
        private final boolean j;
        private final boolean k;
        private final boolean l;
        private final boolean m;
        private final boolean n;

        public a(ll llVar, ll llVar2, CopyOnWriteArrayList<kt.a> copyOnWriteArrayList, vy vyVar, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
            this.a = llVar;
            this.b = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
            this.c = vyVar;
            this.d = z;
            this.e = i;
            this.f = i2;
            this.g = z2;
            this.m = z3;
            this.n = z4;
            this.h = llVar2.e != llVar.e;
            this.i = (llVar2.f == llVar.f || llVar.f == null) ? false : true;
            this.j = llVar2.a != llVar.a;
            this.k = llVar2.g != llVar.g;
            this.l = llVar2.i != llVar.i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.j || this.f == 0) {
                lb.b(this.b, new kt.b() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$lb$a$qniNDiMLiSZlWQ2FMKDP0HoLNK8
                    @Override // com.yandex.mobile.ads.impl.kt.b
                    public final void invokeListener(ln.a aVar) {
                        this.f$0.g(aVar);
                    }
                });
            }
            if (this.d) {
                lb.b(this.b, new kt.b() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$lb$a$-LI5Yep0oS6dIXhWvGc-mDxf7aQ
                    @Override // com.yandex.mobile.ads.impl.kt.b
                    public final void invokeListener(ln.a aVar) {
                        this.f$0.f(aVar);
                    }
                });
            }
            if (this.i) {
                lb.b(this.b, new kt.b() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$lb$a$C9imm9mJ_zPKfBAAcaJ94MkWFog
                    @Override // com.yandex.mobile.ads.impl.kt.b
                    public final void invokeListener(ln.a aVar) {
                        this.f$0.e(aVar);
                    }
                });
            }
            if (this.l) {
                this.c.a(this.a.i.d);
                lb.b(this.b, new kt.b() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$lb$a$9aBRYPWnMKltRN8UXLt9J9C_HSg
                    @Override // com.yandex.mobile.ads.impl.kt.b
                    public final void invokeListener(ln.a aVar) {
                        this.f$0.d(aVar);
                    }
                });
            }
            if (this.k) {
                lb.b(this.b, new kt.b() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$lb$a$cUfAD20UM4G4EjfsCUK4sHGZT_c
                    @Override // com.yandex.mobile.ads.impl.kt.b
                    public final void invokeListener(ln.a aVar) {
                        this.f$0.c(aVar);
                    }
                });
            }
            if (this.h) {
                lb.b(this.b, new kt.b() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$lb$a$WKDMINzjId9UJQla83T4ev-B65I
                    @Override // com.yandex.mobile.ads.impl.kt.b
                    public final void invokeListener(ln.a aVar) {
                        this.f$0.b(aVar);
                    }
                });
            }
            if (this.n) {
                lb.b(this.b, new kt.b() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$lb$a$KoFUuaAsloE1IMEXer7BwmccwsU
                    @Override // com.yandex.mobile.ads.impl.kt.b
                    public final void invokeListener(ln.a aVar) {
                        this.f$0.a(aVar);
                    }
                });
            }
            if (this.g) {
                lb.b(this.b, new kt.b() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$ztbxrk1vAOgOJ7cLiJQkML3uvco
                    @Override // com.yandex.mobile.ads.impl.kt.b
                    public final void invokeListener(ln.a aVar) {
                        aVar.g();
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(ln.a aVar) {
            aVar.a(this.a.a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(ln.a aVar) {
            aVar.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(ln.a aVar) {
            aVar.a(this.a.f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(ln.a aVar) {
            aVar.c();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(ln.a aVar) {
            aVar.a(this.a.g);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(ln.a aVar) {
            aVar.b(this.a.e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(ln.a aVar) {
            aVar.b(this.a.e == 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(CopyOnWriteArrayList<kt.a> copyOnWriteArrayList, kt.b bVar) {
        Iterator<kt.a> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
    }
}
