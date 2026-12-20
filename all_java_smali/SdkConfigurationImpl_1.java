package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinSdkConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class SdkConfigurationImpl implements AppLovinSdkConfiguration {
    private final k a;

    public SdkConfigurationImpl(k kVar) {
        this.a = kVar;
    }

    @Override // com.applovin.sdk.AppLovinSdkConfiguration
    public AppLovinSdkConfiguration.ConsentDialogState getConsentDialogState() {
        String str = (String) this.a.a(com.applovin.impl.sdk.c.b.eO);
        if ("applies".equalsIgnoreCase(str)) {
            return AppLovinSdkConfiguration.ConsentDialogState.APPLIES;
        }
        return "does_not_apply".equalsIgnoreCase(str) ? AppLovinSdkConfiguration.ConsentDialogState.DOES_NOT_APPLY : AppLovinSdkConfiguration.ConsentDialogState.UNKNOWN;
    }

    @Override // com.applovin.sdk.AppLovinSdkConfiguration
    public String getCountryCode() {
        return (String) this.a.a(com.applovin.impl.sdk.c.b.eP);
    }

    public String toString() {
        return "AppLovinSdkConfiguration{consentDialogState=" + getConsentDialogState() + ", countryCode=" + getCountryCode() + '}';
    }
}
