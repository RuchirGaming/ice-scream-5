package com.yandex.metrica.gpllibrary;

import android.location.Location;
import android.location.LocationListener;
import android.util.Log;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class GplOnSuccessListener implements OnSuccessListener<Location> {
    private static final String TAG = "[GplOnSuccessListener]";
    private final LocationListener mLocationListener;

    GplOnSuccessListener(LocationListener locationListener) {
        this.mLocationListener = locationListener;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Location location) {
        Log.d(TAG, "onSuccess: " + location);
        this.mLocationListener.onLocationChanged(location);
    }
}
