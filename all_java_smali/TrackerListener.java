package com.moat.analytics.mobile.inm;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface TrackerListener {
    void onTrackingFailedToStart(String str);

    void onTrackingStarted(String str);

    void onTrackingStopped(String str);
}
