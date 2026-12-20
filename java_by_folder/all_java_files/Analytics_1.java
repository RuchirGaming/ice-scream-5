package com.unity3d.services.analytics.interfaces;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Analytics {
    public static void initialize(IAnalytics iAnalytics) {
        com.unity3d.services.analytics.core.api.Analytics.setAnalyticsInterface(iAnalytics);
    }
}
