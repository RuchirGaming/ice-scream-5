package com.android.billingclient.api;

import android.text.TextUtils;

/* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class zzap {
    private final String zza;
    private final String zzb;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@3.0.1 */
    public static class zza {
        private String zza;

        private zza() {
        }

        public final zza zza(String str) {
            this.zza = str;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final zzap zza() {
            if (TextUtils.isEmpty(this.zza)) {
                throw new IllegalArgumentException("SKU must be set.");
            }
            return new zzap(this.zza);
        }
    }

    private zzap(String str, String str2) {
        this.zza = str;
        this.zzb = null;
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
