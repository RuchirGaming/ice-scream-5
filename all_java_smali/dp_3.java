package com.inmobi.media;

import android.app.Application;
import android.view.View;
import android.webkit.WebView;
import com.moat.analytics.mobile.inm.MoatAnalytics;
import com.moat.analytics.mobile.inm.MoatFactory;
import com.moat.analytics.mobile.inm.MoatOptions;
import com.moat.analytics.mobile.inm.NativeDisplayTracker;
import com.moat.analytics.mobile.inm.ReactiveVideoTracker;
import com.moat.analytics.mobile.inm.ReactiveVideoTrackerPlugin;
import com.moat.analytics.mobile.inm.WebAdTracker;
import java.util.Map;

/* JADX INFO: compiled from: InMobiMoatFactory.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dp {
    private static final String a = dp.class.getSimpleName();
    private static boolean b = false;

    public static void a(Application application) {
        if (b) {
            return;
        }
        try {
            MoatOptions moatOptions = new MoatOptions();
            moatOptions.loggingEnabled = false;
            id.a();
            moatOptions.disableLocationServices = id.e().locationEnabled ? false : true;
            Boolean boolF = hx.a().f();
            if (boolF == null || boolF.booleanValue()) {
                moatOptions.disableAdIdCollection = true;
            }
            MoatAnalytics.getInstance().start(moatOptions, application);
            b = true;
        } catch (Exception e) {
            fq.a().a(new gq(e));
        }
    }

    static WebAdTracker a(Application application, WebView webView) {
        if (!b) {
            a(application);
        }
        return MoatFactory.create().createWebAdTracker(webView);
    }

    static NativeDisplayTracker a(Application application, String str, View view, Map<String, String> map) {
        if (!b) {
            a(application);
        }
        MoatAnalytics.getInstance().prepareNativeDisplayTracking(str);
        return MoatFactory.create().createNativeDisplayTracker(view, map);
    }

    static ReactiveVideoTracker a(Application application, String str) {
        if (!b) {
            a(application);
        }
        return (ReactiveVideoTracker) MoatFactory.create().createCustomTracker(new ReactiveVideoTrackerPlugin(str));
    }
}
