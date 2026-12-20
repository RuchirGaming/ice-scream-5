package com.my.target;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fd extends fb {
    private boolean hB = false;

    fd() {
    }

    private void K(Context context) {
        ae.a("send google AId");
        String id = null;
        try {
            id = AdvertisingIdClient.getAdvertisingIdInfo(context).getId();
            ae.a("google AId: " + id);
            int i = 1;
            boolean z = !AdvertisingIdClient.getAdvertisingIdInfo(context).isLimitAdTrackingEnabled();
            StringBuilder sb = new StringBuilder();
            sb.append("ad tracking enabled: ");
            sb.append(!z);
            ae.a(sb.toString());
            addParam(TapjoyConstants.TJC_ADVERTISING_ID, id);
            StringBuilder sb2 = new StringBuilder();
            if (!z) {
                i = 0;
            }
            sb2.append(i);
            sb2.append("");
            addParam("advertising_tracking_enabled", sb2.toString());
        } catch (Throwable th) {
            ae.a("failed to send google AId, " + th.getMessage());
        }
        if (aa(id)) {
            return;
        }
        L(context);
    }

    private void L(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            return;
        }
        String string = Settings.Secure.getString(contentResolver, TapjoyConstants.TJC_ANDROID_ID);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        addParam(TapjoyConstants.TJC_ANDROID_ID, string);
    }

    private static boolean aa(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return !str.matches("^[0]+(-[0]+)+$");
    }

    @Override // com.my.target.fb
    public synchronized void collectData(Context context) {
        if (af.isMainThread()) {
            ae.a("You must not call collectData method from main thread");
        } else {
            if (this.hB) {
                return;
            }
            K(context);
            this.hB = true;
        }
    }
}
