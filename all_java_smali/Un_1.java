package com.yandex.metrica.impl.ob;

import android.location.Location;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Un {
    public _p.b a(C1958xn c1958xn) {
        _p.b bVar = new _p.b();
        Location locationC = c1958xn.c();
        bVar.c = c1958xn.b() == null ? bVar.c : c1958xn.b().longValue();
        bVar.e = TimeUnit.MILLISECONDS.toSeconds(locationC.getTime());
        bVar.m = C1947xc.a(c1958xn.a);
        bVar.d = TimeUnit.MILLISECONDS.toSeconds(c1958xn.e());
        bVar.n = TimeUnit.MILLISECONDS.toSeconds(c1958xn.d());
        bVar.f = locationC.getLatitude();
        bVar.g = locationC.getLongitude();
        bVar.h = Math.round(locationC.getAccuracy());
        bVar.i = Math.round(locationC.getBearing());
        bVar.j = Math.round(locationC.getSpeed());
        bVar.k = (int) Math.round(locationC.getAltitude());
        bVar.l = a(locationC.getProvider());
        bVar.o = C1947xc.a(c1958xn.a());
        return bVar;
    }

    private static int a(String str) {
        if ("gps".equals(str)) {
            return 1;
        }
        if ("network".equals(str)) {
            return 2;
        }
        return "fused".equals(str) ? 3 : 0;
    }
}
