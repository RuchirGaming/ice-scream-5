package com.yandex.mobile.ads;

import android.content.Context;
import com.yandex.mobile.ads.impl.hs;
import com.yandex.mobile.ads.impl.jg;
import com.yandex.mobile.ads.impl.kq;
import com.yodo1.mas.mediation.yandex.BuildConfig;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class MobileAds {
    public static String getLibraryVersion() {
        return BuildConfig.SDK_VERSION_NAME;
    }

    public static void enableLogging(boolean z) {
        kq.a(z);
    }

    public static void enableDebugErrorIndicator(boolean z) {
        hs.a().a(z);
    }

    public static void setUserConsent(boolean z) {
        hs.a().b(z);
    }

    public static void initialize(Context context, InitializationListener initializationListener) {
        jg.a().a(context, initializationListener);
    }
}
