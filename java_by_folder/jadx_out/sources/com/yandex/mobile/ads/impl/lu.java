package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class lu extends kt implements la {
    private int A;
    private nd B;
    private nd C;
    private int D;
    private mc E;
    private float F;
    private tk G;
    private List<ty> H;
    private boolean I;
    private yn J;
    private boolean K;
    private boolean L;
    protected final lp[] b;
    private final lb c;
    private final Handler d;
    private final b e;
    private final CopyOnWriteArraySet<zh> f;
    private final CopyOnWriteArraySet<me> g;
    private final CopyOnWriteArraySet<uh> h;
    private final CopyOnWriteArraySet<sb> i;
    private final CopyOnWriteArraySet<zi> j;
    private final CopyOnWriteArraySet<mg> k;
    private final wd l;
    private final ly m;
    private final kr n;
    private final ks o;
    private final lw p;
    private final lx q;
    private le r;
    private le s;
    private ze t;
    private Surface u;
    private boolean v;
    private int w;
    private SurfaceHolder x;
    private TextureView y;
    private int z;

    public static final class a {
        private final Context a;
        private final ls b;
        private xw c;
        private vy d;
        private lg e;
        private wd f;
        private ly g;
        private Looper h;
        private boolean i;
        private boolean j;

        public a(Context context) {
            this(context, new ky(context));
        }

        private a(Context context, ls lsVar) {
            this(context, lsVar, new vs(context), new kw(), wm.a(context), yw.a(), new ly(xw.a), xw.a);
        }

        private a(Context context, ls lsVar, vy vyVar, lg lgVar, wd wdVar, Looper looper, ly lyVar, xw xwVar) {
            this.a = context;
            this.b = lsVar;
            this.d = vyVar;
            this.e = lgVar;
            this.f = wdVar;
            this.h = looper;
            this.g = lyVar;
            this.i = true;
            this.c = xwVar;
        }

        public final lu a() {
            xu.b(!this.j);
            this.j = true;
            return new lu(this.a, this.b, this.d, this.e, this.f, this.g, this.c, this.h);
        }
    }

    protected lu(Context context, ls lsVar, vy vyVar, lg lgVar, wd wdVar, ly lyVar, xw xwVar, Looper looper) {
        this(context, lsVar, vyVar, lgVar, nm.CC.c(), wdVar, lyVar, xwVar, looper);
    }

    @Deprecated
    private lu(Context context, ls lsVar, vy vyVar, lg lgVar, nm<nq> nmVar, wd wdVar, ly lyVar, xw xwVar, Looper looper) {
        this.l = wdVar;
        this.m = lyVar;
        this.e = new b(this, (byte) 0);
        this.f = new CopyOnWriteArraySet<>();
        this.g = new CopyOnWriteArraySet<>();
        this.h = new CopyOnWriteArraySet<>();
        this.i = new CopyOnWriteArraySet<>();
        this.j = new CopyOnWriteArraySet<>();
        this.k = new CopyOnWriteArraySet<>();
        Handler handler = new Handler(looper);
        this.d = handler;
        b bVar = this.e;
        this.b = lsVar.a(handler, bVar, bVar, bVar, bVar, nmVar);
        this.F = 1.0f;
        this.D = 0;
        this.E = mc.a;
        this.w = 1;
        this.H = Collections.emptyList();
        lb lbVar = new lb(this.b, vyVar, lgVar, wdVar, xwVar, looper);
        this.c = lbVar;
        lyVar.a(lbVar);
        this.c.a(lyVar);
        this.c.a(this.e);
        this.j.add(lyVar);
        this.f.add(lyVar);
        this.k.add(lyVar);
        this.g.add(lyVar);
        this.i.add(lyVar);
        wdVar.a(this.d, lyVar);
        if (nmVar instanceof nj) {
            ((nj) nmVar).a(this.d, lyVar);
        }
        this.n = new kr(context, this.d, this.e);
        this.o = new ks(context, this.d, this.e);
        this.p = new lw(context);
        this.q = new lx(context);
    }

    public final void a(TextureView textureView) {
        q();
        i();
        if (textureView != null) {
            q();
            for (lp lpVar : this.b) {
                if (lpVar.a() == 2) {
                    this.c.a(lpVar).a(8).a((Object) null).i();
                }
            }
            this.t = null;
        }
        this.y = textureView;
        if (textureView == null) {
            a((Surface) null, true);
            a(0, 0);
            return;
        }
        if (textureView.getSurfaceTextureListener() != null) {
            ye.c("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.e);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            a((Surface) null, true);
            a(0, 0);
        } else {
            a(new Surface(surfaceTexture), true);
            a(textureView.getWidth(), textureView.getHeight());
        }
    }

    public final void a(float f) {
        q();
        float fA = yw.a(f, 0.0f, 1.0f);
        if (this.F == fA) {
            return;
        }
        this.F = fA;
        p();
        Iterator<me> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public final void a(ln.a aVar) {
        q();
        this.c.a(aVar);
    }

    public final void b(ln.a aVar) {
        q();
        this.c.b(aVar);
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final int d() {
        q();
        return this.c.d();
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final int e() {
        q();
        return this.c.e();
    }

    public final void a(boolean z) {
        q();
        a(z, this.o.a(z, d()));
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final boolean f() {
        q();
        return this.c.f();
    }

    public final void c() {
        q();
        this.n.a();
        this.p.a(false);
        this.q.a(false);
        this.o.b();
        this.c.g();
        i();
        Surface surface = this.u;
        if (surface != null) {
            if (this.v) {
                surface.release();
            }
            this.u = null;
        }
        tk tkVar = this.G;
        if (tkVar != null) {
            tkVar.a(this.m);
            this.G = null;
        }
        if (this.K) {
            ((yn) xu.b(this.J)).b();
            this.K = false;
        }
        this.l.a(this.m);
        this.H = Collections.emptyList();
        this.L = true;
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final lv o() {
        q();
        return this.c.o();
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final int h() {
        q();
        return this.c.h();
    }

    public final long g() {
        q();
        return this.c.i();
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final long j() {
        q();
        return this.c.j();
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final long k() {
        q();
        return this.c.k();
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final int l() {
        q();
        return this.c.l();
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final int m() {
        q();
        return this.c.m();
    }

    @Override // com.yandex.mobile.ads.impl.ln
    public final long n() {
        q();
        return this.c.n();
    }

    private void i() {
        TextureView textureView = this.y;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.e) {
                ye.c("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.y.setSurfaceTextureListener(null);
            }
            this.y = null;
        }
        SurfaceHolder surfaceHolder = this.x;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.e);
            this.x = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Surface surface, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (lp lpVar : this.b) {
            if (lpVar.a() == 2) {
                arrayList.add(this.c.a(lpVar).a(1).a(surface).i());
            }
        }
        Surface surface2 = this.u;
        if (surface2 != null && surface2 != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((lo) it.next()).k();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.v) {
                this.u.release();
            }
        }
        this.u = surface;
        this.v = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2) {
        if (i == this.z && i2 == this.A) {
            return;
        }
        this.z = i;
        this.A = i2;
        Iterator<zh> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        float fA = this.F * this.o.a();
        for (lp lpVar : this.b) {
            if (lpVar.a() == 1) {
                this.c.a(lpVar).a(2).a(Float.valueOf(fA)).i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, int i) {
        int i2 = 0;
        boolean z2 = z && i != -1;
        if (z2 && i != 1) {
            i2 = 1;
        }
        this.c.a(z2, i2);
    }

    private void q() {
        if (Looper.myLooper() != this.c.c()) {
            ye.a("SimpleExoPlayer", "Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread", this.I ? null : new IllegalStateException());
            this.I = true;
        }
    }

    private final class b implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, kr.b, ks.b, ln.a, mg, sb, uh, zi {
        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void a(kz kzVar) {
            ln.a.CC.$default$a(this, kzVar);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void a(lv lvVar) {
            ln.a.CC.$default$a(this, lvVar);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void b(boolean z) {
            ln.a.CC.$default$b(this, z);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void c() {
            ln.a.CC.$default$c(this);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void d() {
            ln.a.CC.$default$d(this);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void e() {
            ln.a.CC.$default$e(this);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void f() {
            ln.a.CC.$default$f(this);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void g() {
            ln.a.CC.$default$g(this);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        private b() {
        }

        /* synthetic */ b(lu luVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.zi
        public final void a(nd ndVar) {
            lu.this.B = ndVar;
            Iterator it = lu.this.j.iterator();
            while (it.hasNext()) {
                ((zi) it.next()).a(ndVar);
            }
        }

        @Override // com.yandex.mobile.ads.impl.zi
        public final void a(String str, long j, long j2) {
            Iterator it = lu.this.j.iterator();
            while (it.hasNext()) {
                ((zi) it.next()).a(str, j, j2);
            }
        }

        @Override // com.yandex.mobile.ads.impl.zi
        public final void a(le leVar) {
            lu.this.r = leVar;
            Iterator it = lu.this.j.iterator();
            while (it.hasNext()) {
                ((zi) it.next()).a(leVar);
            }
        }

        @Override // com.yandex.mobile.ads.impl.zi
        public final void a(int i, long j) {
            Iterator it = lu.this.j.iterator();
            while (it.hasNext()) {
                ((zi) it.next()).a(i, j);
            }
        }

        @Override // com.yandex.mobile.ads.impl.zi
        public final void a(int i, int i2, int i3, float f) {
            for (zh zhVar : lu.this.f) {
                if (!lu.this.j.contains(zhVar)) {
                    zhVar.a(i, i2, i3, f);
                }
            }
            Iterator it = lu.this.j.iterator();
            while (it.hasNext()) {
                ((zi) it.next()).a(i, i2, i3, f);
            }
        }

        @Override // com.yandex.mobile.ads.impl.zi
        public final void a(Surface surface) {
            if (lu.this.u == surface) {
                Iterator it = lu.this.f.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
            Iterator it2 = lu.this.j.iterator();
            while (it2.hasNext()) {
                ((zi) it2.next()).a(surface);
            }
        }

        @Override // com.yandex.mobile.ads.impl.zi
        public final void b(nd ndVar) {
            Iterator it = lu.this.j.iterator();
            while (it.hasNext()) {
                ((zi) it.next()).b(ndVar);
            }
            lu.this.r = null;
            lu.this.B = null;
        }

        @Override // com.yandex.mobile.ads.impl.mg
        public final void c(nd ndVar) {
            lu.this.C = ndVar;
            Iterator it = lu.this.k.iterator();
            while (it.hasNext()) {
                ((mg) it.next()).c(ndVar);
            }
        }

        @Override // com.yandex.mobile.ads.impl.mg
        public final void c(int i) {
            if (lu.this.D == i) {
                return;
            }
            lu.this.D = i;
            for (me meVar : lu.this.g) {
                if (!lu.this.k.contains(meVar)) {
                    meVar.c(i);
                }
            }
            Iterator it = lu.this.k.iterator();
            while (it.hasNext()) {
                ((mg) it.next()).c(i);
            }
        }

        @Override // com.yandex.mobile.ads.impl.mg
        public final void b(String str, long j, long j2) {
            Iterator it = lu.this.k.iterator();
            while (it.hasNext()) {
                ((mg) it.next()).b(str, j, j2);
            }
        }

        @Override // com.yandex.mobile.ads.impl.mg
        public final void b(le leVar) {
            lu.this.s = leVar;
            Iterator it = lu.this.k.iterator();
            while (it.hasNext()) {
                ((mg) it.next()).b(leVar);
            }
        }

        @Override // com.yandex.mobile.ads.impl.mg
        public final void a(int i, long j, long j2) {
            Iterator it = lu.this.k.iterator();
            while (it.hasNext()) {
                ((mg) it.next()).a(i, j, j2);
            }
        }

        @Override // com.yandex.mobile.ads.impl.mg
        public final void d(nd ndVar) {
            Iterator it = lu.this.k.iterator();
            while (it.hasNext()) {
                ((mg) it.next()).d(ndVar);
            }
            lu.this.s = null;
            lu.this.C = null;
            lu.this.D = 0;
        }

        @Override // com.yandex.mobile.ads.impl.uh
        public final void a(List<ty> list) {
            lu.this.H = list;
            Iterator it = lu.this.h.iterator();
            while (it.hasNext()) {
                ((uh) it.next()).a(list);
            }
        }

        @Override // com.yandex.mobile.ads.impl.sb
        public final void a(rx rxVar) {
            Iterator it = lu.this.i.iterator();
            while (it.hasNext()) {
                ((sb) it.next()).a(rxVar);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            lu.this.a(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            lu.this.a(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            lu.this.a((Surface) null, false);
            lu.this.a(0, 0);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            lu.this.a(new Surface(surfaceTexture), true);
            lu.this.a(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            lu.this.a(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            lu.this.a((Surface) null, true);
            lu.this.a(0, 0);
            return true;
        }

        @Override // com.yandex.mobile.ads.impl.ks.b
        public final void b() {
            lu.this.p();
        }

        @Override // com.yandex.mobile.ads.impl.ks.b
        public final void a(int i) {
            lu luVar = lu.this;
            luVar.a(luVar.f(), i);
        }

        @Override // com.yandex.mobile.ads.impl.kr.b
        public final void a() {
            lu.this.a(false);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public final void a(boolean z) {
            if (lu.this.J != null) {
                if (!z || lu.this.K) {
                    if (z || !lu.this.K) {
                        return;
                    }
                    lu.this.J.b();
                    lu.this.K = false;
                    return;
                }
                lu.this.J.a();
                lu.this.K = true;
            }
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public final void b(int i) {
            lu.l(lu.this);
        }
    }

    public final void a(tk tkVar) {
        q();
        tk tkVar2 = this.G;
        if (tkVar2 != null) {
            tkVar2.a(this.m);
            this.m.a();
        }
        this.G = tkVar;
        tkVar.a(this.d, this.m);
        boolean zF = f();
        a(zF, this.o.a(zF, 2));
        this.c.a(tkVar);
    }

    static /* synthetic */ void l(lu luVar) {
        int iD = luVar.d();
        if (iD != 1) {
            if (iD == 2 || iD == 3) {
                luVar.p.a(luVar.f());
                luVar.q.a(luVar.f());
                return;
            } else if (iD != 4) {
                throw new IllegalStateException();
            }
        }
        luVar.p.a(false);
        luVar.q.a(false);
    }
}
