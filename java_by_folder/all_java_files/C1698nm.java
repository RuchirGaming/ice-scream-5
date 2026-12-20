package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.ironsource.sdk.constants.Constants;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1698nm implements InterfaceC1555id {
    private final String a;
    private final Object b;
    private C1411cu c;
    private volatile FutureTask<C1724om> d;
    private final d e;
    private final d f;
    private final InterfaceC1617km g;
    private final InterfaceC1617km h;
    private Context i;
    private Gy j;
    private volatile C1724om k;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nm$a */
    public static class a implements d {
        @Override // com.yandex.metrica.impl.ob.C1698nm.d
        public boolean a(C1411cu c1411cu) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nm$b */
    public static class b implements d {
        @Override // com.yandex.metrica.impl.ob.C1698nm.d
        public boolean a(C1411cu c1411cu) {
            return c1411cu != null && (c1411cu.q.B || !c1411cu.x);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nm$c */
    public static class c implements d {
        @Override // com.yandex.metrica.impl.ob.C1698nm.d
        public boolean a(C1411cu c1411cu) {
            return c1411cu != null && c1411cu.q.B;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nm$d */
    interface d {
        boolean a(C1411cu c1411cu);
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nm$e */
    public static class e implements d {
        @Override // com.yandex.metrica.impl.ob.C1698nm.d
        public boolean a(C1411cu c1411cu) {
            return c1411cu != null && (c1411cu.q.q || !c1411cu.x);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.nm$f */
    public static class f implements d {
        @Override // com.yandex.metrica.impl.ob.C1698nm.d
        public boolean a(C1411cu c1411cu) {
            return c1411cu != null && c1411cu.q.q;
        }
    }

    public C1698nm(d dVar, d dVar2, Gy gy, String str) {
        this(dVar, dVar2, gy, new com.yandex.metrica.impl.ac.b(), new C1776qm(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1590jm e(Context context) {
        if (this.e.a(this.c)) {
            return this.g.a(context);
        }
        C1411cu c1411cu = this.c;
        if (c1411cu == null || !c1411cu.x) {
            return new C1590jm(null, Na.NO_STARTUP, "startup has not been received yet");
        }
        return !c1411cu.q.q ? new C1590jm(null, Na.FEATURE_DISABLED, "startup forbade ads identifiers collecting") : new C1590jm(null, Na.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1590jm f(Context context) {
        if (this.f.a(this.c)) {
            return this.h.a(context);
        }
        C1411cu c1411cu = this.c;
        if (c1411cu == null || !c1411cu.x) {
            return new C1590jm(null, Na.NO_STARTUP, "startup has not been received yet");
        }
        return !c1411cu.q.B ? new C1590jm(null, Na.FEATURE_DISABLED, "startup forbade ads identifiers collecting") : new C1590jm(null, Na.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
    }

    public void c(Context context) {
        this.i = context.getApplicationContext();
        if (this.d == null) {
            synchronized (this.b) {
                if (this.d == null) {
                    this.d = new FutureTask<>(new CallableC1644lm(this));
                    this.j.execute(this.d);
                }
            }
        }
    }

    public void d(Context context) {
        this.i = context.getApplicationContext();
    }

    C1698nm(d dVar, d dVar2, Gy gy, InterfaceC1617km interfaceC1617km, InterfaceC1617km interfaceC1617km2, String str) {
        this.b = new Object();
        this.e = dVar;
        this.f = dVar2;
        this.g = interfaceC1617km;
        this.h = interfaceC1617km2;
        this.j = gy;
        this.k = new C1724om();
        this.a = "[AdvertisingIdGetter" + str + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    private synchronized boolean d() {
        return (this.k.a().b == Na.UNKNOWN || this.k.b().b == Na.UNKNOWN) ? false : true;
    }

    public C1724om b(Context context) {
        FutureTask<C1724om> futureTask = new FutureTask<>(new CallableC1671mm(this, context.getApplicationContext()));
        this.j.execute(futureTask);
        this.k = a(futureTask);
        return this.k;
    }

    public void a(Context context, C1411cu c1411cu) {
        this.c = c1411cu;
        c(context);
    }

    public void a(C1411cu c1411cu) {
        this.c = c1411cu;
    }

    private C1724om a(FutureTask<C1724om> futureTask) {
        try {
            return futureTask.get();
        } catch (InterruptedException | ExecutionException unused) {
            return new C1724om();
        }
    }

    private void c() {
        if (this.i == null || d()) {
            return;
        }
        a(this.i);
    }

    @Deprecated
    public Boolean b() {
        c();
        C1563im c1563im = this.k.a().a;
        if (c1563im == null) {
            return null;
        }
        return c1563im.c;
    }

    public C1724om a(Context context) {
        c(context);
        this.k = a(this.d);
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1590jm a(C1590jm c1590jm, C1590jm c1590jm2) {
        Na na = c1590jm.b;
        return na != Na.OK ? new C1590jm(c1590jm2.a, na, c1590jm.c) : c1590jm;
    }

    @Deprecated
    public String a() {
        c();
        C1563im c1563im = this.k.a().a;
        if (c1563im == null) {
            return null;
        }
        return c1563im.b;
    }
}
