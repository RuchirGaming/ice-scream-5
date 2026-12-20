package com.android.billingclient.api;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class SkuDetailsParams {
    private String zza;
    private String zzb;
    private List<String> zzc;
    private List<zzap> zzd;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
    public static class Builder {
        private String zza;
        private List<String> zzb;

        private Builder() {
        }

        public Builder setSkusList(List<String> list) {
            this.zzb = new ArrayList(list);
            return this;
        }

        public Builder setType(String str) {
            this.zza = str;
            return this;
        }

        public SkuDetailsParams build() {
            if (this.zza == null) {
                throw new IllegalArgumentException("SKU type must be set");
            }
            if (this.zzb == null) {
                throw new IllegalArgumentException("SKU list or SkuWithOffer list must be set");
            }
            SkuDetailsParams skuDetailsParams = new SkuDetailsParams();
            skuDetailsParams.zza = this.zza;
            skuDetailsParams.zzc = this.zzb;
            SkuDetailsParams.zzb(skuDetailsParams, (List) null);
            SkuDetailsParams.zzb(skuDetailsParams, (String) null);
            return skuDetailsParams;
        }
    }

    public String getSkuType() {
        return this.zza;
    }

    public List<String> getSkusList() {
        return this.zzc;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    static /* synthetic */ List zzb(SkuDetailsParams skuDetailsParams, List list) {
        skuDetailsParams.zzd = null;
        return null;
    }

    static /* synthetic */ String zzb(SkuDetailsParams skuDetailsParams, String str) {
        skuDetailsParams.zzb = null;
        return null;
    }
}
