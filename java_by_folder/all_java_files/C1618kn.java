package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.Location;
import android.os.Parcel;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1618kn implements B {
    private static volatile C1618kn a;
    public static final long b = TimeUnit.MINUTES.toMillis(1);
    private static final Object c = new Object();
    private final WeakHashMap<Object, Object> d;
    private boolean e;
    private _m f;
    private C1411cu g;
    private Cn h;
    private a i;
    private Runnable j;
    private final C2009zm k;
    private final Pi l;
    private final Oi m;
    private final C1881uo n;
    private boolean o;
    private final Object p;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kn$a */
    static class a {
        a() {
        }

        public Cn a(Dn dn) {
            return new Cn(dn);
        }
    }

    private C1618kn(Context context) {
        this(context, new C1645ln(context), new a(), (C1411cu) InterfaceC1509gl.a.a(C1411cu.class).a(context).read());
    }

    private void c() {
        this.k.b.execute(new RunnableC1484fn(this));
        h();
    }

    private void d() {
        if (this.j == null) {
            this.j = new RunnableC1538hn(this);
            f();
        }
    }

    private void e() {
        if (this.o) {
            if (!this.e || this.d.isEmpty()) {
                c();
                this.o = false;
                return;
            }
            return;
        }
        if (!this.e || this.d.isEmpty()) {
            return;
        }
        b();
        this.o = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.k.b.a(this.j, b);
    }

    private void g() {
        this.k.b.execute(new RunnableC1457en(this));
    }

    private void h() {
        Runnable runnable = this.j;
        if (runnable != null) {
            this.k.b.a(runnable);
        }
    }

    public static C1618kn a(Context context) {
        if (a == null) {
            synchronized (c) {
                if (a == null) {
                    a = new C1618kn(context.getApplicationContext());
                }
            }
        }
        return a;
    }

    public void b(Object obj) {
        synchronized (this.p) {
            this.d.remove(obj);
            e();
        }
    }

    C1618kn(Context context, C1645ln c1645ln, a aVar, C1411cu c1411cu) {
        this.e = false;
        this.o = false;
        this.p = new Object();
        this.k = new C2009zm(context, c1645ln.a(), c1645ln.d());
        this.l = c1645ln.c();
        this.m = c1645ln.b();
        this.n = c1645ln.e();
        this.d = new WeakHashMap<>();
        this.i = aVar;
        this.g = c1411cu;
    }

    private void b() {
        if (this.h == null) {
            this.h = this.i.a(Dn.a(this.k, this.l, this.m, this.g, this.f));
        }
        this.k.b.execute(new RunnableC1511gn(this));
        d();
        g();
    }

    public void a(Object obj) {
        synchronized (this.p) {
            this.d.put(obj, null);
            e();
        }
    }

    public Location a() {
        Cn cn = this.h;
        if (cn == null) {
            return null;
        }
        return cn.b();
    }

    public static byte[] a(Location location) {
        if (location != null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeValue(location);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                return bArrMarshall;
            } catch (Throwable unused) {
                parcelObtain.recycle();
            }
        }
        return null;
    }

    public static Location a(byte[] bArr) {
        if (bArr != null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.unmarshall(bArr, 0, bArr.length);
                parcelObtain.setDataPosition(0);
                Location location = (Location) parcelObtain.readValue(Location.class.getClassLoader());
                parcelObtain.recycle();
                return location;
            } catch (Throwable unused) {
                parcelObtain.recycle();
            }
        }
        return null;
    }

    public void a(boolean z) {
        synchronized (this.p) {
            if (this.e != z) {
                this.e = z;
                this.n.a(z);
                this.k.c.a(this.n.a());
                e();
            }
        }
    }

    public void a(C1411cu c1411cu, _m _mVar) {
        synchronized (this.p) {
            this.g = c1411cu;
            this.n.a(c1411cu);
            this.k.c.a(this.n.a());
            this.k.b.execute(new RunnableC1564in(this, c1411cu));
            if (!C1818sd.a(this.f, _mVar)) {
                a(_mVar);
            }
        }
    }

    public void a(_m _mVar) {
        synchronized (this.p) {
            this.f = _mVar;
        }
        this.k.b.execute(new RunnableC1591jn(this, _mVar));
    }
}
