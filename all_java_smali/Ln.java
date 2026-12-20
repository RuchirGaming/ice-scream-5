package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ln extends AbstractC1828sn<Em> {
    private final LocationManager f;
    private final String g;

    public Ln(Context context, Looper looper, LocationManager locationManager, Fn fn, InterfaceC1752po interfaceC1752po, String str) {
        this(context, looper, locationManager, interfaceC1752po, str, new C1725on(fn));
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1828sn
    public void b() {
        if (this.c.a(this.b)) {
            this.d.onLocationChanged((Location) C1818sd.a(new Kn(this), this.f, "getting last known location for provider " + this.g, "location manager"));
        }
    }

    Ln(Context context, Looper looper, LocationManager locationManager, InterfaceC1752po interfaceC1752po, String str, LocationListener locationListener) {
        super(context, locationListener, interfaceC1752po, looper);
        this.f = locationManager;
        this.g = str;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1828sn
    public boolean a(Em em) {
        if (this.c.a(this.b)) {
            return a(this.g, 0.0f, AbstractC1828sn.a, this.d, this.e);
        }
        return false;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1828sn
    public void a() {
        LocationManager locationManager = this.f;
        if (locationManager != null) {
            try {
                locationManager.removeUpdates(this.d);
            } catch (Throwable unused) {
            }
        }
    }

    private boolean a(String str, float f, long j, LocationListener locationListener, Looper looper) {
        LocationManager locationManager = this.f;
        if (locationManager == null) {
            return false;
        }
        try {
            locationManager.requestLocationUpdates(str, j, f, locationListener, looper);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
