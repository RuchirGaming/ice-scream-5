package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class ConsumeParams {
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

        public final ConsumeParams build() {
            if (this.zza == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            ConsumeParams consumeParams = new ConsumeParams();
            consumeParams.zza = this.zza;
            return consumeParams;
        }
    }

    private ConsumeParams() {
    }

    public final String getPurchaseToken() {
        return this.zza;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}
