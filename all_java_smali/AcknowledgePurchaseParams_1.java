package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class AcknowledgePurchaseParams {
    private String zza;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
    public static final class Builder {
        private String zza;

        private Builder() {
        }

        public final Builder setPurchaseToken(String str) {
            this.zza = str;
            return this;
        }

        public final AcknowledgePurchaseParams build() {
            if (this.zza == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            AcknowledgePurchaseParams acknowledgePurchaseParams = new AcknowledgePurchaseParams();
            acknowledgePurchaseParams.zza = this.zza;
            return acknowledgePurchaseParams;
        }
    }

    private AcknowledgePurchaseParams() {
    }

    public final String getPurchaseToken() {
        return this.zza;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}
