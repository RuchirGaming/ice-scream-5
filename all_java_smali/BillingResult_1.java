package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class BillingResult {
    private int zza;
    private String zzb;

    public final int getResponseCode() {
        return this.zza;
    }

    /* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
    public static class Builder {
        private int zza;
        private String zzb;

        private Builder() {
            this.zzb = "";
        }

        public Builder setResponseCode(int i) {
            this.zza = i;
            return this;
        }

        public Builder setDebugMessage(String str) {
            this.zzb = str;
            return this;
        }

        public BillingResult build() {
            BillingResult billingResult = new BillingResult();
            billingResult.zza = this.zza;
            billingResult.zzb = this.zzb;
            return billingResult;
        }
    }

    public final String getDebugMessage() {
        return this.zzb;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}
