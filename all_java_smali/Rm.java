package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public class Rm {
    static final Set<String> a = new HashSet(Arrays.asList("gps"));
    private Context b;
    private LocationManager c;
    private C1726oo d;

    public Rm(Context context, LocationManager locationManager, C1726oo c1726oo) {
        this.b = context;
        this.c = locationManager;
        this.d = c1726oo;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    public Location a() {
        List<String> allProviders;
        Location lastKnownLocation;
        if (this.c == null) {
            return null;
        }
        boolean zF = this.d.f(this.b);
        boolean zG = this.d.g(this.b);
        try {
            allProviders = this.c.getAllProviders();
        } catch (Throwable unused) {
            allProviders = null;
        }
        if (allProviders == null) {
            return null;
        }
        Location location = null;
        for (String str : allProviders) {
            if (!a.contains(str)) {
                if (zF) {
                    try {
                        if (!"passive".equals(str) || zG) {
                            lastKnownLocation = this.c.getLastKnownLocation(str);
                        } else {
                            lastKnownLocation = null;
                        }
                    } catch (Throwable unused2) {
                    }
                } else {
                    lastKnownLocation = null;
                }
                if (lastKnownLocation != null) {
                    if (C1672mn.a(lastKnownLocation, location, C1672mn.c, 200L)) {
                        location = lastKnownLocation;
                    }
                }
            }
        }
        return location;
    }
}
