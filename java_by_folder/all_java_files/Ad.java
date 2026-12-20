package com.facebook.ads;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface Ad {

    public interface LoadAdConfig {
    }

    public interface LoadConfigBuilder {
        LoadAdConfig build();

        LoadConfigBuilder withBid(String str);
    }

    void destroy();

    String getPlacementId();

    boolean isAdInvalidated();

    void loadAd();

    @Deprecated
    void setExtraHints(ExtraHints extraHints);
}
