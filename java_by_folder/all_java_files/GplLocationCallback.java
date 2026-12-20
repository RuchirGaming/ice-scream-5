package com.yandex.metrica.gpllibrary;

import android.location.LocationListener;
import android.util.Log;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class GplLocationCallback extends LocationCallback {
    private static final String TAG = "[GplLocationCallback]";
    private final LocationListener mLocationListener;

    GplLocationCallback(LocationListener locationListener) {
        this.mLocationListener = locationListener;
    }

    public void onLocationResult(LocationResult locationResult) {
        Log.d(TAG, "onLocationResult: " + locationResult);
        this.mLocationListener.onLocationChanged(locationResult.getLastLocation());
    }
}
