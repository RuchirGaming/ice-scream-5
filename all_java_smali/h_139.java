package com.fyber.inneractive.sdk.util;

import android.content.Context;
import android.location.Location;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class h {
    private static boolean a = false;
    private static Boolean b;

    public interface a {
        void a(Location location);
    }

    public static void a(Context context, final a aVar) {
        if (b == null) {
            try {
                a = (Class.forName("com.google.android.gms.common.GoogleApiAvailability") == null || Class.forName("com.google.android.gms.location.LocationServices") == null) ? false : true;
            } catch (ClassNotFoundException | NoClassDefFoundError | NoSuchMethodError unused) {
            }
            if (a) {
                b = Boolean.valueOf(g.a(context));
            } else {
                b = Boolean.FALSE;
            }
        }
        if (b.booleanValue()) {
            if (l.c("android.permission.ACCESS_FINE_LOCATION") || l.c("android.permission.ACCESS_COARSE_LOCATION")) {
                try {
                    LocationServices.getFusedLocationProviderClient(context).getLastLocation().addOnSuccessListener(new OnSuccessListener<Location>() { // from class: com.fyber.inneractive.sdk.util.f.1
                        @Override // com.google.android.gms.tasks.OnSuccessListener
                        public final /* synthetic */ void onSuccess(Location location) {
                            Location location2 = location;
                            h.a aVar2 = aVar;
                            if (aVar2 != null) {
                                aVar2.a(location2);
                            }
                        }
                    });
                } catch (Throwable unused2) {
                }
            }
        }
    }
}
