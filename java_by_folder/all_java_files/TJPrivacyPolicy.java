package com.tapjoy;

import com.tapjoy.internal.ag;
import com.tapjoy.internal.gg;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class TJPrivacyPolicy {
    private static final TJPrivacyPolicy a = new TJPrivacyPolicy();

    public static TJPrivacyPolicy getInstance() {
        return a;
    }

    public void setSubjectToGDPR(boolean z) {
        gg.a().a(z);
    }

    public void setUserConsent(String str) {
        gg.a().a(str);
    }

    public void setBelowConsentAge(boolean z) {
        gg.a().b(z);
    }

    public void setUSPrivacy(String str) {
        gg ggVarA = gg.a();
        if (ag.a(str)) {
            return;
        }
        ggVarA.b = str;
        if (ggVarA.c()) {
            return;
        }
        ggVarA.c = true;
    }
}
