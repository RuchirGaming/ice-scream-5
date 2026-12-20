package com.yandex.mobile.ads.impl;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.ironsource.environment.TokenConstants;
import com.yandex.mobile.ads.impl.no;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class nh<T extends no> implements nl<T> {
    public final List<nk.a> a;
    final ns b;
    final UUID c;
    final nh<T>.e d;
    private final np<T> e;
    private final a<T> f;
    private final b<T> g;
    private final int h;
    private final boolean i;
    private final boolean j;
    private final HashMap<String, String> k;
    private final yb<ni> l;
    private final wu m;
    private int n;
    private int o;
    private HandlerThread p;
    private nh<T>.c q;
    private T r;
    private nl.a s;
    private byte[] t;
    private byte[] u;
    private np.a v;
    private np.c w;

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    public interface a<T extends no> {
        void a();

        void a(nh<T> nhVar);

        void a(Exception exc);
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    public interface b<T extends no> {
        void onSessionReleased(nh<T> nhVar);
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    public static final class f extends IOException {
        public f(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    public nh(UUID uuid, np<T> npVar, a<T> aVar, b<T> bVar, List<nk.a> list, int i, boolean z, boolean z2, byte[] bArr, HashMap<String, String> map, ns nsVar, Looper looper, yb<ni> ybVar, wu wuVar) {
        if (i == 1 || i == 3) {
            xu.b(bArr);
        }
        this.c = uuid;
        this.f = aVar;
        this.g = bVar;
        this.e = npVar;
        this.h = i;
        this.i = z;
        this.j = z2;
        if (bArr != null) {
            this.u = bArr;
            this.a = null;
        } else {
            this.a = Collections.unmodifiableList((List) xu.b(list));
        }
        this.k = map;
        this.b = nsVar;
        this.l = ybVar;
        this.m = wuVar;
        this.n = 2;
        this.d = new e(looper);
    }

    public final boolean a(byte[] bArr) {
        return Arrays.equals(this.t, bArr);
    }

    public final void a() {
        this.w = this.e.d();
        ((c) yw.a(this.q)).a(0, xu.b(this.w), true);
    }

    public final void b() {
        if (a(false)) {
            b(true);
        }
    }

    public final void a(Exception exc) {
        c(exc);
    }

    @Override // com.yandex.mobile.ads.impl.nl
    public final int c() {
        return this.n;
    }

    @Override // com.yandex.mobile.ads.impl.nl
    public final boolean d() {
        return this.i;
    }

    @Override // com.yandex.mobile.ads.impl.nl
    public final nl.a e() {
        if (this.n == 1) {
            return this.s;
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.nl
    public final T f() {
        return this.r;
    }

    @Override // com.yandex.mobile.ads.impl.nl
    public final Map<String, String> g() {
        if (this.t == null) {
            return null;
        }
        return this.e.e();
    }

    @Override // com.yandex.mobile.ads.impl.nl
    public final void h() {
        xu.b(this.o >= 0);
        int i = this.o + 1;
        this.o = i;
        if (i == 1) {
            xu.b(this.n == 2);
            HandlerThread handlerThread = new HandlerThread("DrmRequestHandler");
            this.p = handlerThread;
            handlerThread.start();
            this.q = new c(this.p.getLooper());
            if (a(true)) {
                b(true);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.nl
    public final void i() {
        int i = this.o - 1;
        this.o = i;
        if (i == 0) {
            this.n = 0;
            ((e) yw.a(this.d)).removeCallbacksAndMessages(null);
            ((c) yw.a(this.q)).removeCallbacksAndMessages(null);
            this.q = null;
            ((HandlerThread) yw.a(this.p)).quit();
            this.p = null;
            this.r = null;
            this.s = null;
            this.v = null;
            this.w = null;
            if (this.t != null) {
                this.t = null;
                this.l.a(new yb.a() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$deWCqyAgUuX-Uh7c6d83gwT81ns
                    @Override // com.yandex.mobile.ads.impl.yb.a
                    public final void sendTo(Object obj) {
                        ((ni) obj).n();
                    }
                });
            }
            this.g.onSessionReleased(this);
        }
    }

    @EnsuresNonNullIf(expression = {TokenConstants.SESSION_ID}, result = true)
    private boolean a(boolean z) {
        if (k()) {
            return true;
        }
        try {
            this.t = this.e.a();
            this.r = (T) this.e.f();
            this.l.a(new yb.a() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$Y8fL-3XViPiFnE3fN8m-H_WtPKs
                @Override // com.yandex.mobile.ads.impl.yb.a
                public final void sendTo(Object obj) {
                    ((ni) obj).j();
                }
            });
            this.n = 3;
            xu.b(this.t);
            return true;
        } catch (NotProvisionedException e2) {
            if (z) {
                this.f.a(this);
                return false;
            }
            c(e2);
            return false;
        } catch (Exception e3) {
            c(e3);
            return false;
        }
    }

    @RequiresNonNull({TokenConstants.SESSION_ID})
    private void b(boolean z) {
        if (this.j) {
            return;
        }
        yw.a(this.t);
        int i = this.h;
        if (i != 0 && i != 1) {
            if (i == 2) {
                c(z);
                return;
            } else {
                if (i != 3) {
                    return;
                }
                xu.b(this.u);
                xu.b(this.t);
                c(z);
                return;
            }
        }
        if (this.u == null) {
            c(z);
            return;
        }
        long j = j();
        if (this.h == 0 && j <= 60) {
            ye.a("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: ".concat(String.valueOf(j)));
            c(z);
        } else if (j <= 0) {
            c(new nr());
        } else {
            this.n = 4;
            this.l.a($$Lambda$XcdVqPwxmGKgRzhgpHI3d11oGik.INSTANCE);
        }
    }

    private long j() {
        if (!kv.d.equals(this.c)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) xu.b(nu.a(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    private void c(boolean z) {
        try {
            this.v = this.e.b();
            ((c) yw.a(this.q)).a(1, xu.b(this.v), z);
        } catch (Exception e2) {
            b(e2);
        }
    }

    private void b(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.f.a(this);
        } else {
            c(exc);
        }
    }

    private void c(final Exception exc) {
        this.s = new nl.a(exc);
        this.l.a(new yb.a() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$nh$fDSKAkpa432aG1n0Ofj7hdGNk8Y
            @Override // com.yandex.mobile.ads.impl.yb.a
            public final void sendTo(Object obj) {
                Exception exc2 = exc;
                ((ni) obj).l();
            }
        });
        if (this.n != 4) {
            this.n = 1;
        }
    }

    @EnsuresNonNullIf(expression = {TokenConstants.SESSION_ID}, result = true)
    private boolean k() {
        int i = this.n;
        return i == 3 || i == 4;
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                nh.a(nh.this, obj, obj2);
            } else {
                if (i != 1) {
                    return;
                }
                nh.b(nh.this, obj, obj2);
            }
        }
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    private class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        final void a(int i, Object obj, boolean z) {
            obtainMessage(i, new d(z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* JADX WARN: Code duplicated, block: B:14:0x002d  */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object objA;
            d dVar = (d) message.obj;
            boolean z = true;
            try {
                int i = message.what;
                if (i == 0) {
                    objA = nh.this.b.a();
                } else if (i == 1) {
                    objA = nh.this.b.b();
                } else {
                    throw new RuntimeException();
                }
            } catch (Exception e) {
                d dVar2 = (d) message.obj;
                if (dVar2.a) {
                    dVar2.d++;
                    if (dVar2.d <= nh.this.m.a(3)) {
                        IOException fVar = e instanceof IOException ? (IOException) e : new f(e);
                        wu wuVar = nh.this.m;
                        SystemClock.elapsedRealtime();
                        long jA = wuVar.a(fVar, dVar2.d);
                        if (jA == C.TIME_UNSET) {
                            z = false;
                        } else {
                            sendMessageDelayed(Message.obtain(message), jA);
                        }
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    return;
                } else {
                    objA = e;
                }
            }
            nh.this.d.obtainMessage(message.what, Pair.create(dVar.c, objA)).sendToTarget();
        }
    }

    /* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
    private static final class d {
        public final boolean a;
        public final long b;
        public final Object c;
        public int d;

        public d(boolean z, long j, Object obj) {
            this.a = z;
            this.b = j;
            this.c = obj;
        }
    }

    public final void a(int i) {
        if (i == 2 && this.h == 0 && this.n == 4) {
            yw.a(this.t);
            b(false);
        }
    }

    static /* synthetic */ void a(nh nhVar, Object obj, Object obj2) {
        if (obj == nhVar.w) {
            if (nhVar.n == 2 || nhVar.k()) {
                nhVar.w = null;
                if (obj2 instanceof Exception) {
                    nhVar.f.a((Exception) obj2);
                } else {
                    nhVar.f.a();
                }
            }
        }
    }

    static /* synthetic */ void b(nh nhVar, Object obj, Object obj2) {
        if (obj == nhVar.v && nhVar.k()) {
            nhVar.v = null;
            if (obj2 instanceof Exception) {
                nhVar.b((Exception) obj2);
                return;
            }
            try {
                if (nhVar.h == 3) {
                    yw.a(nhVar.u);
                    nhVar.l.a($$Lambda$XcdVqPwxmGKgRzhgpHI3d11oGik.INSTANCE);
                    return;
                }
                byte[] bArrC = nhVar.e.c();
                if ((nhVar.h == 2 || (nhVar.h == 0 && nhVar.u != null)) && bArrC != null && bArrC.length != 0) {
                    nhVar.u = bArrC;
                }
                nhVar.n = 4;
                nhVar.l.a(new yb.a() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$XgWKiwzk9fglplEhcLwdvaTJ6KQ
                    @Override // com.yandex.mobile.ads.impl.yb.a
                    public final void sendTo(Object obj3) {
                        ((ni) obj3).k();
                    }
                });
            } catch (Exception e2) {
                nhVar.b(e2);
            }
        }
    }
}
