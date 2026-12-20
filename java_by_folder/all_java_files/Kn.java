package com.yandex.metrica.impl.ob;

import android.location.Location;
import android.location.LocationManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Kn implements InterfaceC1683my<LocationManager, Location> {
    final /* synthetic */ Ln a;

    Kn(Ln ln) {
        this.a = ln;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Location apply(LocationManager locationManager) throws Throwable {
        return locationManager.getLastKnownLocation(this.a.g);
    }
}
