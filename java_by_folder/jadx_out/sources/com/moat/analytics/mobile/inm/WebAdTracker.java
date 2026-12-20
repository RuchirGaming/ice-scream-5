package com.moat.analytics.mobile.inm;

import android.app.Activity;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface WebAdTracker {
    void removeListener();

    @Deprecated
    void setActivity(Activity activity);

    void setListener(TrackerListener trackerListener);

    void startTracking();

    void stopTracking();
}
