package com.inmobi.media;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.provider.Settings;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LocationInfo.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ib implements LocationListener {
    private static final String c = ib.class.getSimpleName();
    private static boolean e = false;
    LocationManager a;
    GoogleApiClient b;
    private HandlerThread d;

    /* JADX INFO: compiled from: LocationInfo.java */
    static class a {
        static final ib a = new ib(0);
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
    }

    /* synthetic */ ib(byte b) {
        this();
    }

    public static ib a() {
        return a.a;
    }

    private ib() {
        HandlerThread handlerThread = new HandlerThread("LThread");
        this.d = handlerThread;
        handlerThread.start();
        Context contextC = gu.c();
        if (contextC != null) {
            this.a = (LocationManager) contextC.getSystemService("location");
        }
    }

    private static boolean g() {
        try {
            GoogleApiClient.class.getName();
            FusedLocationProviderClient.class.getName();
            LocationServices.class.getName();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    final synchronized void b() {
        try {
            if (c() && e()) {
                if (this.a != null) {
                    Criteria criteria = new Criteria();
                    criteria.setBearingAccuracy(2);
                    criteria.setPowerRequirement(2);
                    criteria.setCostAllowed(false);
                    String bestProvider = this.a.getBestProvider(criteria, true);
                    if (bestProvider != null) {
                        this.a.requestSingleUpdate(bestProvider, this, this.d.getLooper());
                    }
                }
                if (!g()) {
                    Context contextC = gu.c();
                    try {
                        if (this.b == null) {
                            GoogleApiClient googleApiClientBuild = new GoogleApiClient.Builder(contextC).addConnectionCallbacks(new GoogleApiClient.ConnectionCallbacks() { // from class: com.inmobi.media.ib.2
                                public final void onConnected(Bundle bundle) {
                                    String unused = ib.c;
                                    boolean unused2 = ib.e = true;
                                }

                                public final void onConnectionSuspended(int i) {
                                    boolean unused = ib.e = false;
                                    String unused2 = ib.c;
                                }
                            }).addOnConnectionFailedListener(new GoogleApiClient.OnConnectionFailedListener() { // from class: com.inmobi.media.ib.1
                                public final void onConnectionFailed(ConnectionResult connectionResult) {
                                    boolean unused = ib.e = false;
                                }
                            }).addApi(LocationServices.API).build();
                            this.b = googleApiClientBuild;
                            googleApiClientBuild.connect();
                            return;
                        }
                        this.b.connect();
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception unused2) {
        }
    }

    public static boolean c() {
        try {
            return hc.a(gu.c(), "android.permission.ACCESS_FINE_LOCATION") || hc.a(gu.c(), "android.permission.ACCESS_COARSE_LOCATION");
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        if (location != null) {
            try {
                location.getTime();
                location.getLatitude();
                location.getLongitude();
                location.getAccuracy();
            } catch (Exception e2) {
                fq.a().a(new gq(e2));
                return;
            }
        }
        if (!c() || this.a == null) {
            return;
        }
        this.a.removeUpdates(this);
    }

    public final synchronized HashMap<String, String> d() {
        HashMap<String, String> map;
        HashMap<String, Object> mapA;
        map = new HashMap<>();
        id.a();
        Location locationH = id.g() ? h() : null;
        if (locationH != null) {
            mapA = a(locationH, true, hc.a(gu.c(), "android.permission.ACCESS_FINE_LOCATION") ? a(1, 3) : null);
        } else {
            mapA = a(hn.b(), false, null);
        }
        for (Map.Entry<String, Object> entry : mapA.entrySet()) {
            map.put(entry.getKey(), entry.getValue().toString());
        }
        return map;
    }

    public final boolean e() {
        int i;
        boolean zIsProviderEnabled;
        boolean zIsProviderEnabled2;
        Context contextC = gu.c();
        if (contextC == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            LocationManager locationManager = this.a;
            return locationManager != null && locationManager.isLocationEnabled();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                i = Settings.Secure.getInt(contextC.getContentResolver(), "location_mode");
            } catch (Settings.SettingNotFoundException unused) {
                i = 0;
            }
            return i != 0;
        }
        if (this.a == null) {
            return false;
        }
        try {
            if (hc.a(contextC, "android.permission.ACCESS_FINE_LOCATION")) {
                zIsProviderEnabled2 = this.a.isProviderEnabled("gps");
                zIsProviderEnabled = false;
            } else {
                zIsProviderEnabled = hc.a(contextC, "android.permission.ACCESS_COARSE_LOCATION") ? this.a.isProviderEnabled("network") : false;
                zIsProviderEnabled2 = false;
            }
        } catch (Exception unused2) {
        }
        return zIsProviderEnabled || zIsProviderEnabled2;
    }

    private Location h() {
        Location locationI;
        Location locationA;
        try {
            if (e() && c()) {
                locationI = e ? i() : null;
                try {
                    locationA = (this.a == null || !hc.a(gu.c(), "android.permission.ACCESS_COARSE_LOCATION")) ? null : a(2, 2);
                } catch (Exception unused) {
                }
            } else {
                locationI = null;
                locationA = null;
            }
        } catch (Exception unused2) {
            locationI = null;
        }
        if (locationI == null && locationA == null) {
            return null;
        }
        if (locationI == null) {
            locationA.getTime();
            return locationA;
        }
        if (locationA == null) {
            locationI.getTime();
            return locationI;
        }
        long time = locationI.getTime() - locationA.getTime();
        boolean z = time > 120000;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            locationI.getTime();
            return locationI;
        }
        if (z2) {
            locationA.getTime();
            return locationA;
        }
        int accuracy = (int) (locationI.getAccuracy() - locationA.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        if (z5 || (z3 && (!z4 || !z6))) {
            locationI.getTime();
            return locationI;
        }
        locationA.getTime();
        return locationA;
    }

    private Location a(int i, int i2) {
        String bestProvider;
        Criteria criteria = new Criteria();
        criteria.setAccuracy(i);
        criteria.setPowerRequirement(i2);
        criteria.setCostAllowed(false);
        LocationManager locationManager = this.a;
        Location lastKnownLocation = null;
        if (locationManager == null || (bestProvider = locationManager.getBestProvider(criteria, true)) == null) {
            return null;
        }
        try {
            lastKnownLocation = this.a.getLastKnownLocation(bestProvider);
        } catch (Exception unused) {
        }
        return (lastKnownLocation != null || i == 1) ? lastKnownLocation : j();
    }

    private static Location i() {
        try {
            return (Location) LocationServices.getFusedLocationProviderClient(gu.c()).getLastLocation().getResult();
        } catch (Exception unused) {
            return null;
        }
    }

    private Location j() {
        LocationManager locationManager = this.a;
        Location lastKnownLocation = null;
        if (locationManager != null) {
            List<String> providers = locationManager.getProviders(true);
            for (int size = providers.size() - 1; size >= 0; size--) {
                String str = providers.get(size);
                try {
                    if (this.a.isProviderEnabled(str)) {
                        try {
                            lastKnownLocation = this.a.getLastKnownLocation(str);
                        } catch (SecurityException unused) {
                        }
                        if (lastKnownLocation != null) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } catch (Exception unused2) {
                }
            }
        }
        return lastKnownLocation;
    }

    private HashMap<String, Object> a(Location location, boolean z, Location location2) {
        HashMap<String, Object> map = new HashMap<>();
        Context contextC = gu.c();
        if (contextC == null) {
            return map;
        }
        if (location != null) {
            if (location.getTime() > 0) {
                map.put("u-ll-ts", Long.valueOf(location.getTime()));
            }
            map.put("u-latlong-accu", a(location));
            map.put("sdk-collected", Integer.valueOf(z ? 1 : 0));
        }
        id.a();
        if (id.g()) {
            map.put("loc-allowed", Integer.valueOf(e() ? 1 : 0));
        }
        if (location2 != null) {
            map.put("u-latlong-accu-fine", a(location2));
            map.put("u-ll-ts-fine", Long.valueOf(location2.getTime()));
        }
        if (e() && c()) {
            if (hc.a(contextC, "android.permission.ACCESS_COARSE_LOCATION")) {
                map.put("loc-granularity", "coarse");
            }
        } else {
            map.put("loc-granularity", "none");
        }
        return map;
    }

    private static String a(Location location) {
        return location.getLatitude() + "," + location.getLongitude() + "," + ((int) location.getAccuracy());
    }
}
