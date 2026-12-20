package com.fyber.inneractive.sdk.util;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailability;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class g {
    static boolean a(Context context) {
        try {
            return GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0;
        } catch (Throwable th) {
            IAlog.a(q.a(th), new Object[0]);
            return false;
        }
    }
}
