package com.my.target;

import com.my.target.common.CustomParams;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class a {
    private int bannersCount;
    private String bidId;
    private volatile String format;
    private int slotId;
    private String[] testDevices;
    private final CustomParams customParams = new CustomParams();
    private long cachePeriod = 86400000;
    private boolean trackingLocationEnabled = true;
    private boolean trackingEnvironmentEnabled = true;
    private boolean mediationEnabled = true;
    private boolean refreshAd = true;
    private int videoQuality = 360;
    private int cachePolicy = 0;

    private a(int i, String str) {
        this.slotId = i;
        this.format = str;
    }

    public static a newConfig(int i, String str) {
        return new a(i, str);
    }

    public int getBannersCount() {
        return this.bannersCount;
    }

    public String getBidId() {
        return this.bidId;
    }

    public long getCachePeriod() {
        return this.cachePeriod;
    }

    public int getCachePolicy() {
        return this.cachePolicy;
    }

    public CustomParams getCustomParams() {
        return this.customParams;
    }

    public String getFormat() {
        return this.format;
    }

    public int getSlotId() {
        return this.slotId;
    }

    public String[] getTestDevices() {
        return this.testDevices;
    }

    public int getVideoQuality() {
        return this.videoQuality;
    }

    public boolean isMediationEnabled() {
        return this.mediationEnabled;
    }

    public boolean isRefreshAd() {
        return this.refreshAd;
    }

    public boolean isTrackingEnvironmentEnabled() {
        return this.trackingEnvironmentEnabled;
    }

    public boolean isTrackingLocationEnabled() {
        return this.trackingLocationEnabled;
    }

    public void setBannersCount(int i) {
        this.bannersCount = i;
    }

    public void setBidId(String str) {
        this.bidId = str;
    }

    public void setCachePeriod(long j) {
        if (j < 0) {
            this.cachePeriod = 0L;
        } else {
            this.cachePeriod = j;
        }
    }

    public void setCachePolicy(int i) {
        this.cachePolicy = i;
    }

    public void setFormat(String str) {
        this.format = str;
    }

    public void setMediationEnabled(boolean z) {
        this.mediationEnabled = z;
    }

    public void setRefreshAd(boolean z) {
        this.refreshAd = z;
    }

    public void setSlotId(int i) {
        this.slotId = i;
    }

    public void setTestDevices(String[] strArr) {
        this.testDevices = strArr;
    }

    public void setTrackingEnvironmentEnabled(boolean z) {
        this.trackingEnvironmentEnabled = z;
    }

    public void setTrackingLocationEnabled(boolean z) {
        this.trackingLocationEnabled = z;
    }

    public void setVideoQuality(int i) {
        this.videoQuality = i;
    }
}
