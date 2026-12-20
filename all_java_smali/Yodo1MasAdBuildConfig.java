package com.yodo1.mas.helper.model;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yodo1MasAdBuildConfig {
    private boolean enableAdaptiveBanner;
    private boolean enableUserPrivacyDialog;
    private String privacyPolicyUrl;
    private String userAgreementUrl;

    public Yodo1MasAdBuildConfig(Builder builder) {
        this.enableAdaptiveBanner = builder.enableAdaptiveBanner;
        this.enableUserPrivacyDialog = builder.enableUserPrivacyDialog;
        this.userAgreementUrl = builder.userAgreementUrl;
        this.privacyPolicyUrl = builder.privacyPolicyUrl;
    }

    public boolean isEnableAdaptiveBanner() {
        return this.enableAdaptiveBanner;
    }

    public void isEnableAdaptiveBanner(boolean z) {
        this.enableAdaptiveBanner = z;
    }

    public void enableUserPrivacyDialog(boolean z) {
        this.enableUserPrivacyDialog = z;
    }

    public boolean enableUserPrivacyDialog() {
        return this.enableUserPrivacyDialog;
    }

    public String getUserAgreementUrl() {
        return this.userAgreementUrl;
    }

    public String getPrivacyPolicyUrl() {
        return this.privacyPolicyUrl;
    }

    public static class Builder {
        private boolean enableAdaptiveBanner;
        private boolean enableUserPrivacyDialog;
        private String privacyPolicyUrl;
        private String userAgreementUrl;

        public Builder enableAdaptiveBanner(boolean z) {
            this.enableAdaptiveBanner = z;
            return this;
        }

        public Builder enableUserPrivacyDialog(boolean z) {
            this.enableUserPrivacyDialog = z;
            return this;
        }

        public Builder userAgreementUrl(String str) {
            this.userAgreementUrl = str;
            return this;
        }

        public Builder privacyPolicyUrl(String str) {
            this.privacyPolicyUrl = str;
            return this;
        }

        public Yodo1MasAdBuildConfig build() {
            return new Yodo1MasAdBuildConfig(this);
        }
    }
}
