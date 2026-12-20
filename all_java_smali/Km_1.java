package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.LocationListener;
import android.os.Looper;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Km extends AbstractC1828sn<Jm> {
    private final com.yandex.metrica.gpllibrary.c f;

    public Km(Context context, Fn fn, Hy hy, C1726oo c1726oo) {
        this(context, fn, hy, c1726oo, new C1661mc());
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1828sn
    public void b() {
        if (this.c.a(this.b)) {
            try {
                this.f.b();
            } catch (Throwable unused) {
            }
        }
    }

    private Km(Context context, Fn fn, Hy hy, C1726oo c1726oo, C1661mc c1661mc) {
        this(context, hy, new C1725on(fn), c1661mc.a(c1726oo));
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1828sn
    public boolean a(Jm jm) {
        if (jm.b == null || !this.c.a(this.b)) {
            return false;
        }
        try {
            this.f.a(jm.b.a);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    Km(Context context, Hy hy, LocationListener locationListener, InterfaceC1752po interfaceC1752po) {
        this(context, hy.getLooper(), locationListener, interfaceC1752po, a(context, locationListener, hy));
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1828sn
    public void a() {
        try {
            this.f.a();
        } catch (Throwable unused) {
        }
    }

    private static com.yandex.metrica.gpllibrary.c a(Context context, LocationListener locationListener, Hy hy) {
        if (_c.a("com.google.android.gms.location.LocationRequest")) {
            try {
                return new com.yandex.metrica.gpllibrary.b(context, locationListener, hy.getLooper(), hy, AbstractC1828sn.a);
            } catch (Throwable unused) {
            }
        }
        return new Am();
    }

    Km(Context context, Looper looper, LocationListener locationListener, InterfaceC1752po interfaceC1752po, com.yandex.metrica.gpllibrary.c cVar) {
        super(context, locationListener, interfaceC1752po, looper);
        this.f = cVar;
    }
}
