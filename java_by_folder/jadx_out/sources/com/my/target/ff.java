package com.my.target;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ff extends fb {
    ff() {
    }

    private void a(NetworkInfo networkInfo) {
        String typeName = "";
        if (networkInfo.getType() == 0) {
            if (networkInfo.getSubtypeName() != null) {
                typeName = networkInfo.getSubtypeName();
            }
        } else if (networkInfo.getTypeName() != null) {
            typeName = networkInfo.getTypeName();
        }
        addParam(TapjoyConstants.TJC_CONNECTION_TYPE, typeName);
    }

    @Override // com.my.target.fb
    public synchronized void collectData(Context context) {
        removeAll();
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null) {
                addParam("connection", activeNetworkInfo.getTypeName());
                a(activeNetworkInfo);
            }
        } catch (Throwable unused) {
            ae.a("No permissions for access to network state");
        }
    }
}
