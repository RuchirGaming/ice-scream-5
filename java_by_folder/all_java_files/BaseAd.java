package com.my.target.common;

import com.my.target.a;
import com.my.target.ae;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class BaseAd {
    protected final a adConfig;

    protected BaseAd(int i, String str) {
        this.adConfig = a.newConfig(i, str);
    }

    public static void setDebugMode(boolean z) {
        ae.enabled = z;
        if (z) {
            ae.a("Debug mode enabled");
        }
    }

    public CustomParams getCustomParams() {
        return this.adConfig.getCustomParams();
    }

    public boolean isTrackingEnvironmentEnabled() {
        return this.adConfig.isTrackingEnvironmentEnabled();
    }

    public boolean isTrackingLocationEnabled() {
        return this.adConfig.isTrackingLocationEnabled();
    }

    public void setTrackingEnvironmentEnabled(boolean z) {
        this.adConfig.setTrackingEnvironmentEnabled(z);
    }

    public void setTrackingLocationEnabled(boolean z) {
        this.adConfig.setTrackingLocationEnabled(z);
    }

    public void withTestDevices(String... strArr) {
        this.adConfig.setTestDevices(strArr);
    }
}
