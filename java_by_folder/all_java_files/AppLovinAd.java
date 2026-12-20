package com.applovin.sdk;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface AppLovinAd {
    long getAdIdNumber();

    String getAdValue(String str);

    String getAdValue(String str, String str2);

    AppLovinAdSize getSize();

    AppLovinAdType getType();

    String getZoneId();

    boolean isVideoAd();
}
