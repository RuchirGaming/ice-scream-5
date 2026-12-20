package com.fyber.inneractive.sdk.util;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class s {
    public Context a;
    Location b;
    public h.a c;
    Runnable d;
    public LocationListener e;
    public LocationListener f;
    long g;

    /* synthetic */ s(byte b) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static class a {
        private static s a = new s(0);
    }

    private s() {
        this.b = null;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0151  */
    /* JADX WARN: Code duplicated, block: B:45:0x0155  */
    /* JADX WARN: Code duplicated, block: B:46:0x0160  */
    /* JADX WARN: Code duplicated, block: B:48:0x016a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0191  */
    /* JADX WARN: Code duplicated, block: B:59:0x019f  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e0  */
    public final Location a() {
        boolean z;
        Location lastKnownLocation;
        Location lastKnownLocation2;
        Context context;
        boolean z2;
        h.a aVar;
        Location location = null;
        boolean z3 = true;
        if (this.a == null) {
            IAlog.b("%sgetBestLastKnownLocation called, but context is null!", "Location Manager: ");
            return null;
        }
        if (l.c("android.permission.ACCESS_FINE_LOCATION")) {
            IAlog.b("%sgetBestLastKnownLocation: Found fine location permission", "Location Manager: ");
            z = true;
        } else if (l.c("android.permission.ACCESS_COARSE_LOCATION")) {
            IAlog.b("%sgetBestLastKnownLocation: Found coarse location permission", "Location Manager: ");
            z = false;
        } else {
            IAlog.b("%sgetBestLastKnownLocation: did not find any location permissions", "Location Manager: ");
            return null;
        }
        LocationManager locationManager = (LocationManager) this.a.getSystemService("location");
        if (z) {
            try {
                if (locationManager.isProviderEnabled("gps")) {
                    lastKnownLocation = locationManager.getLastKnownLocation("gps");
                    IAlog.b("%slast known GPS location: %s", "Location Manager: ", lastKnownLocation);
                    if (lastKnownLocation != null) {
                        IAlog.b("%slast known network location time delta = %d", "Location Manager: ", Long.valueOf(System.currentTimeMillis() - lastKnownLocation.getTime()));
                    }
                } else {
                    IAlog.b("%sgetBestLastKnownLocation: Gps location permission available, but GPS provider is disabled!", "Location Manager: ");
                    lastKnownLocation = null;
                }
            } catch (Throwable unused) {
            }
        } else {
            lastKnownLocation = null;
        }
        try {
            if (locationManager.isProviderEnabled("network")) {
                lastKnownLocation2 = locationManager.getLastKnownLocation("network");
                IAlog.b("%slast known network location: %s", "Location Manager: ", lastKnownLocation2);
                if (lastKnownLocation2 != null) {
                    IAlog.b("%slast known network location time delta = %d", "Location Manager: ", Long.valueOf(System.currentTimeMillis() - lastKnownLocation2.getTime()));
                }
            } else {
                IAlog.b("%sgetBestLastKnownLocation: Network location permission available, but Network provider is disabled!", "Location Manager: ");
                lastKnownLocation2 = null;
            }
        } catch (Throwable unused2) {
        }
        try {
            Location locationA = a(a(lastKnownLocation, lastKnownLocation2), this.b);
            IAlog.b("%sgetBestLastKnownLocation: returning - %s", "Location Manager: ", locationA);
            location = locationA;
        } catch (Throwable unused3) {
        }
        Context context2 = this.a;
        if (context2 != null && (aVar = this.c) != null) {
            h.a(context2, aVar);
        }
        if (location != null) {
            int i = IAConfigManager.n.h.i;
            IAlog.b("%sisLastKnownLocationGoodEnough: maxTimeAccInMin = %d", "Location Manager: ", Integer.valueOf(i));
            long j = i * 60 * 1000;
            IAlog.b("%sisLastKnownLocationGoodEnough: max time accuracy in msec = %d", "Location Manager: ", Long.valueOf(j));
            long jAbs = Math.abs(System.currentTimeMillis() - location.getTime());
            IAlog.b("%sisLastKnownLocationGoodEnough: location: = %s tss = %d tssM = %d", "Location Manager: ", location, Long.valueOf(jAbs), Long.valueOf(jAbs / DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS));
            boolean z4 = jAbs <= j;
            IAlog.b("%sisLastKnownLocationGoodEnough: returns - %s", "Location Manager: ", Boolean.valueOf(z4));
            if (!z4) {
                context = this.a;
                if (context == null) {
                    IAlog.b("%sregisterForLocationUpdates called, but context is null!", "Location Manager: ");
                } else {
                    LocationManager locationManager2 = (LocationManager) context.getSystemService("location");
                    if (this.e == null) {
                        if ((!l.c("android.permission.ACCESS_COARSE_LOCATION") || l.c("android.permission.ACCESS_FINE_LOCATION")) && locationManager2.isProviderEnabled("network")) {
                            IAlog.b("%sregisterting for network location updates", "Location Manager: ");
                            LocationListener locationListener = new LocationListener() { // from class: com.fyber.inneractive.sdk.util.s.2
                                @Override // android.location.LocationListener
                                public final void onProviderDisabled(String str) {
                                }

                                @Override // android.location.LocationListener
                                public final void onProviderEnabled(String str) {
                                }

                                @Override // android.location.LocationListener
                                public final void onLocationChanged(Location location2) {
                                    if (location2 == null) {
                                        return;
                                    }
                                    long jAbs2 = Math.abs(System.currentTimeMillis() - location2.getTime());
                                    IAlog.b("%snetwork location changed: %s tss = %d tssM = %d", "Location Manager: ", location2, Long.valueOf(jAbs2), Long.valueOf(jAbs2 / DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS));
                                    IAlog.b("%snetwork location sampling took: %d msec", "Location Manager: ", Long.valueOf(System.currentTimeMillis() - s.this.g));
                                    s sVar = s.this;
                                    sVar.a(sVar.e);
                                    s.this.e = null;
                                    if (s.this.f == null) {
                                        s.this.b();
                                    }
                                }

                                @Override // android.location.LocationListener
                                public final void onStatusChanged(String str, int i2, Bundle bundle) {
                                    IAlog.b("%snetwork location listener - onStatusChanged: %dextras = %s", "Location Manager: ", Integer.valueOf(i2), bundle);
                                }
                            };
                            this.e = locationListener;
                            a("network", locationListener);
                            z2 = true;
                        }
                        if (this.f == null) {
                            if (!l.c("android.permission.ACCESS_FINE_LOCATION") && locationManager2.isProviderEnabled("gps")) {
                                IAlog.b("%sregisterting for gps location updates", "Location Manager: ");
                                LocationListener locationListener2 = new LocationListener() { // from class: com.fyber.inneractive.sdk.util.s.3
                                    @Override // android.location.LocationListener
                                    public final void onProviderDisabled(String str) {
                                    }

                                    @Override // android.location.LocationListener
                                    public final void onProviderEnabled(String str) {
                                    }

                                    @Override // android.location.LocationListener
                                    public final void onLocationChanged(Location location2) {
                                        if (location2 == null) {
                                            return;
                                        }
                                        long jAbs2 = Math.abs(System.currentTimeMillis() - location2.getTime());
                                        IAlog.b("%sgps location changed: %s tss = %d tssM = %d", "Location Manager: ", location2, Long.valueOf(jAbs2), Long.valueOf(jAbs2 / DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS));
                                        IAlog.b("%sgps location sampling took: %d msec", "Location Manager: ", Long.valueOf(System.currentTimeMillis() - s.this.g));
                                        s sVar = s.this;
                                        sVar.a(sVar.f);
                                        s.this.f = null;
                                        if (s.this.e == null) {
                                            s.this.b();
                                        }
                                    }

                                    @Override // android.location.LocationListener
                                    public final void onStatusChanged(String str, int i2, Bundle bundle) {
                                        IAlog.b("%sgps location listener - onStatusChanged: %dextras = %s", "Location Manager: ", Integer.valueOf(i2), bundle);
                                    }
                                };
                                this.f = locationListener2;
                                a("gps", locationListener2);
                            }
                            if (z3) {
                                this.g = System.currentTimeMillis();
                                if (this.d == null) {
                                    this.d = new Runnable() { // from class: com.fyber.inneractive.sdk.util.s.4
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            IAlog.b("%sSampling timeout reached! unregistering location request listeners", "Location Manager: ");
                                            s sVar = s.this;
                                            sVar.a(sVar.f);
                                            s sVar2 = s.this;
                                            sVar2.a(sVar2.e);
                                            s.this.f = null;
                                            s.this.e = null;
                                        }
                                    };
                                }
                                if (this.d != null) {
                                    m.a().postDelayed(this.d, IAConfigManager.n.h.j * 1000);
                                }
                            }
                        } else {
                            IAlog.b("%sgps location listener already registered", "Location Manager: ");
                        }
                        z3 = z2;
                        if (z3) {
                            this.g = System.currentTimeMillis();
                            if (this.d == null) {
                                this.d = new Runnable() { // from class: com.fyber.inneractive.sdk.util.s.4
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        IAlog.b("%sSampling timeout reached! unregistering location request listeners", "Location Manager: ");
                                        s sVar = s.this;
                                        sVar.a(sVar.f);
                                        s sVar2 = s.this;
                                        sVar2.a(sVar2.e);
                                        s.this.f = null;
                                        s.this.e = null;
                                    }
                                };
                            }
                            if (this.d != null) {
                                m.a().postDelayed(this.d, IAConfigManager.n.h.j * 1000);
                            }
                        }
                    } else {
                        IAlog.b("%snetwork location listener already registered", "Location Manager: ");
                    }
                    z2 = false;
                    if (this.f == null) {
                        if (!l.c("android.permission.ACCESS_FINE_LOCATION")) {
                        }
                        if (z3) {
                            this.g = System.currentTimeMillis();
                            if (this.d == null) {
                                this.d = new Runnable() { // from class: com.fyber.inneractive.sdk.util.s.4
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        IAlog.b("%sSampling timeout reached! unregistering location request listeners", "Location Manager: ");
                                        s sVar = s.this;
                                        sVar.a(sVar.f);
                                        s sVar2 = s.this;
                                        sVar2.a(sVar2.e);
                                        s.this.f = null;
                                        s.this.e = null;
                                    }
                                };
                            }
                            if (this.d != null) {
                                m.a().postDelayed(this.d, IAConfigManager.n.h.j * 1000);
                            }
                        }
                    } else {
                        IAlog.b("%sgps location listener already registered", "Location Manager: ");
                    }
                    z3 = z2;
                    if (z3) {
                        this.g = System.currentTimeMillis();
                        if (this.d == null) {
                            this.d = new Runnable() { // from class: com.fyber.inneractive.sdk.util.s.4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    IAlog.b("%sSampling timeout reached! unregistering location request listeners", "Location Manager: ");
                                    s sVar = s.this;
                                    sVar.a(sVar.f);
                                    s sVar2 = s.this;
                                    sVar2.a(sVar2.e);
                                    s.this.f = null;
                                    s.this.e = null;
                                }
                            };
                        }
                        if (this.d != null) {
                            m.a().postDelayed(this.d, IAConfigManager.n.h.j * 1000);
                        }
                    }
                }
            }
        } else {
            context = this.a;
            if (context == null) {
                IAlog.b("%sregisterForLocationUpdates called, but context is null!", "Location Manager: ");
            } else {
                LocationManager locationManager3 = (LocationManager) context.getSystemService("location");
                if (this.e == null) {
                    if (!l.c("android.permission.ACCESS_COARSE_LOCATION")) {
                        IAlog.b("%sregisterting for network location updates", "Location Manager: ");
                        LocationListener locationListener3 = new LocationListener() { // from class: com.fyber.inneractive.sdk.util.s.2
                            @Override // android.location.LocationListener
                            public final void onProviderDisabled(String str) {
                            }

                            @Override // android.location.LocationListener
                            public final void onProviderEnabled(String str) {
                            }

                            @Override // android.location.LocationListener
                            public final void onLocationChanged(Location location2) {
                                if (location2 == null) {
                                    return;
                                }
                                long jAbs2 = Math.abs(System.currentTimeMillis() - location2.getTime());
                                IAlog.b("%snetwork location changed: %s tss = %d tssM = %d", "Location Manager: ", location2, Long.valueOf(jAbs2), Long.valueOf(jAbs2 / DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS));
                                IAlog.b("%snetwork location sampling took: %d msec", "Location Manager: ", Long.valueOf(System.currentTimeMillis() - s.this.g));
                                s sVar = s.this;
                                sVar.a(sVar.e);
                                s.this.e = null;
                                if (s.this.f == null) {
                                    s.this.b();
                                }
                            }

                            @Override // android.location.LocationListener
                            public final void onStatusChanged(String str, int i2, Bundle bundle) {
                                IAlog.b("%snetwork location listener - onStatusChanged: %dextras = %s", "Location Manager: ", Integer.valueOf(i2), bundle);
                            }
                        };
                        this.e = locationListener3;
                        a("network", locationListener3);
                        z2 = true;
                    } else {
                        IAlog.b("%sregisterting for network location updates", "Location Manager: ");
                        LocationListener locationListener4 = new LocationListener() { // from class: com.fyber.inneractive.sdk.util.s.2
                            @Override // android.location.LocationListener
                            public final void onProviderDisabled(String str) {
                            }

                            @Override // android.location.LocationListener
                            public final void onProviderEnabled(String str) {
                            }

                            @Override // android.location.LocationListener
                            public final void onLocationChanged(Location location2) {
                                if (location2 == null) {
                                    return;
                                }
                                long jAbs2 = Math.abs(System.currentTimeMillis() - location2.getTime());
                                IAlog.b("%snetwork location changed: %s tss = %d tssM = %d", "Location Manager: ", location2, Long.valueOf(jAbs2), Long.valueOf(jAbs2 / DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS));
                                IAlog.b("%snetwork location sampling took: %d msec", "Location Manager: ", Long.valueOf(System.currentTimeMillis() - s.this.g));
                                s sVar = s.this;
                                sVar.a(sVar.e);
                                s.this.e = null;
                                if (s.this.f == null) {
                                    s.this.b();
                                }
                            }

                            @Override // android.location.LocationListener
                            public final void onStatusChanged(String str, int i2, Bundle bundle) {
                                IAlog.b("%snetwork location listener - onStatusChanged: %dextras = %s", "Location Manager: ", Integer.valueOf(i2), bundle);
                            }
                        };
                        this.e = locationListener4;
                        a("network", locationListener4);
                        z2 = true;
                    }
                    if (this.f == null) {
                        if (!l.c("android.permission.ACCESS_FINE_LOCATION")) {
                        }
                        if (z3) {
                            this.g = System.currentTimeMillis();
                            if (this.d == null) {
                                this.d = new Runnable() { // from class: com.fyber.inneractive.sdk.util.s.4
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        IAlog.b("%sSampling timeout reached! unregistering location request listeners", "Location Manager: ");
                                        s sVar = s.this;
                                        sVar.a(sVar.f);
                                        s sVar2 = s.this;
                                        sVar2.a(sVar2.e);
                                        s.this.f = null;
                                        s.this.e = null;
                                    }
                                };
                            }
                            if (this.d != null) {
                                m.a().postDelayed(this.d, IAConfigManager.n.h.j * 1000);
                            }
                        }
                    } else {
                        IAlog.b("%sgps location listener already registered", "Location Manager: ");
                    }
                    z3 = z2;
                    if (z3) {
                        this.g = System.currentTimeMillis();
                        if (this.d == null) {
                            this.d = new Runnable() { // from class: com.fyber.inneractive.sdk.util.s.4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    IAlog.b("%sSampling timeout reached! unregistering location request listeners", "Location Manager: ");
                                    s sVar = s.this;
                                    sVar.a(sVar.f);
                                    s sVar2 = s.this;
                                    sVar2.a(sVar2.e);
                                    s.this.f = null;
                                    s.this.e = null;
                                }
                            };
                        }
                        if (this.d != null) {
                            m.a().postDelayed(this.d, IAConfigManager.n.h.j * 1000);
                        }
                    }
                } else {
                    IAlog.b("%snetwork location listener already registered", "Location Manager: ");
                }
                z2 = false;
                if (this.f == null) {
                    if (!l.c("android.permission.ACCESS_FINE_LOCATION")) {
                    }
                    if (z3) {
                        this.g = System.currentTimeMillis();
                        if (this.d == null) {
                            this.d = new Runnable() { // from class: com.fyber.inneractive.sdk.util.s.4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    IAlog.b("%sSampling timeout reached! unregistering location request listeners", "Location Manager: ");
                                    s sVar = s.this;
                                    sVar.a(sVar.f);
                                    s sVar2 = s.this;
                                    sVar2.a(sVar2.e);
                                    s.this.f = null;
                                    s.this.e = null;
                                }
                            };
                        }
                        if (this.d != null) {
                            m.a().postDelayed(this.d, IAConfigManager.n.h.j * 1000);
                        }
                    }
                } else {
                    IAlog.b("%sgps location listener already registered", "Location Manager: ");
                }
                z3 = z2;
                if (z3) {
                    this.g = System.currentTimeMillis();
                    if (this.d == null) {
                        this.d = new Runnable() { // from class: com.fyber.inneractive.sdk.util.s.4
                            @Override // java.lang.Runnable
                            public final void run() {
                                IAlog.b("%sSampling timeout reached! unregistering location request listeners", "Location Manager: ");
                                s sVar = s.this;
                                sVar.a(sVar.f);
                                s sVar2 = s.this;
                                sVar2.a(sVar2.e);
                                s.this.f = null;
                                s.this.e = null;
                            }
                        };
                    }
                    if (this.d != null) {
                        m.a().postDelayed(this.d, IAConfigManager.n.h.j * 1000);
                    }
                }
            }
        }
        return location;
    }

    public final void b() {
        if (this.d != null) {
            m.a().removeCallbacks(this.d);
        }
    }

    public final void a(LocationListener locationListener) {
        if (locationListener != null) {
            IAlog.b("%sunregistering location listener: %s", "Location Manager: ", locationListener);
            Context context = this.a;
            if (context == null) {
                IAlog.b("%sunregisterFromLocationUpdates called, but context is null!", "Location Manager: ");
            } else if (locationListener != null) {
                try {
                    ((LocationManager) context.getSystemService("location")).removeUpdates(locationListener);
                } catch (Exception unused) {
                    IAlog.b("%sError retrieved when trying to stop location updates - updates were already paused.", "Location Manager: ");
                }
            }
        }
    }

    private void a(String str, LocationListener locationListener) {
        Context context = this.a;
        if (context == null) {
            IAlog.b("%sregisterForASingleLocationUpdate called, but context is null!", "Location Manager: ");
            return;
        }
        try {
            ((LocationManager) context.getSystemService("location")).requestLocationUpdates(str, 0L, 0.0f, locationListener, this.a.getMainLooper());
            IAlog.b("%sSuccessfully registered for %s location update", "Location Manager: ", str);
        } catch (IllegalArgumentException unused) {
            IAlog.b("%sError retrieved when trying to get the network location - device has no network provider.", "Location Manager: ");
        } catch (NullPointerException unused2) {
            IAlog.b("%sError retrieved when trying to get the network location - NPE.", "Location Manager: ");
        } catch (SecurityException unused3) {
            IAlog.b("%sError retrieved when trying to get the network location - access appears to be disabled.", "Location Manager: ");
        }
    }

    private static Location a(Location location, Location location2) {
        if (location == null && location2 == null) {
            return null;
        }
        if (location == null || location2 == null) {
            return location != null ? location : location2;
        }
        return location.getTime() > location2.getTime() ? location : location2;
    }
}
