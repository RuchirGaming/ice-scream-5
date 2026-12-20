package com.adcolony.sdk;

import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class AdColonyAdOptions {
    boolean a;
    boolean b;
    AdColonyUserMetadata c;
    JSONObject d = x.b();

    public AdColonyAdOptions enableConfirmationDialog(boolean z) {
        this.a = z;
        x.b(this.d, "confirmation_enabled", true);
        return this;
    }

    public AdColonyAdOptions enableResultsDialog(boolean z) {
        this.b = z;
        x.b(this.d, "results_enabled", true);
        return this;
    }

    public Object getOption(String str) {
        return x.h(this.d, str);
    }

    @Deprecated
    public AdColonyUserMetadata getUserMetadata() {
        return this.c;
    }

    public AdColonyAdOptions setOption(String str, boolean z) {
        if (s0.e(str)) {
            x.b(this.d, str, z);
        }
        return this;
    }

    @Deprecated
    public AdColonyAdOptions setUserMetadata(AdColonyUserMetadata adColonyUserMetadata) {
        this.c = adColonyUserMetadata;
        x.a(this.d, "user_metadata", adColonyUserMetadata.b);
        return this;
    }

    public AdColonyAdOptions setOption(String str, double d) {
        if (s0.e(str)) {
            x.a(this.d, str, d);
        }
        return this;
    }

    public AdColonyAdOptions setOption(String str, String str2) {
        if (str != null) {
            x.a(this.d, str, str2);
        }
        return this;
    }
}
