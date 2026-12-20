package com.fyber.inneractive.sdk.config;

import android.app.Application;
import android.content.SharedPreferences;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class d {
    public Boolean a = null;
    public String b = null;
    public InneractiveAdManager.GdprConsentSource c = null;
    String d = null;
    public String e = null;
    public SharedPreferences f;

    public final void a() {
        Application applicationP = com.fyber.inneractive.sdk.util.l.p();
        if (this.f != null || applicationP == null) {
            return;
        }
        SharedPreferences sharedPreferences = applicationP.getSharedPreferences("IAConfigurationPreferences", 0);
        this.f = sharedPreferences;
        if (sharedPreferences != null) {
            if (sharedPreferences.contains("IAGDPRBool")) {
                this.a = Boolean.valueOf(sharedPreferences.getBoolean("IAGDPRBool", false));
            }
            if (sharedPreferences.contains("IAGdprConsentData")) {
                this.b = sharedPreferences.getString("IAGdprConsentData", null);
            }
            if (sharedPreferences.contains("IACCPAConsentData")) {
                this.e = sharedPreferences.getString("IACCPAConsentData", null);
            }
            if (sharedPreferences.contains("IAGdprSource")) {
                try {
                    this.c = InneractiveAdManager.GdprConsentSource.valueOf(sharedPreferences.getString("IAGdprSource", InneractiveAdManager.GdprConsentSource.Internal.toString()));
                } catch (Exception unused) {
                    this.c = InneractiveAdManager.GdprConsentSource.Internal;
                }
            }
            if (sharedPreferences.contains("keyUserID")) {
                this.d = sharedPreferences.getString("keyUserID", null);
            }
        }
    }

    public final Boolean b() {
        if (com.fyber.inneractive.sdk.util.l.p() == null) {
            return null;
        }
        return this.a;
    }

    public final boolean a(String str, String str2) {
        if (com.fyber.inneractive.sdk.util.l.p() == null) {
            return false;
        }
        a();
        if (this.f == null) {
            return false;
        }
        IAlog.b("Saving %s value = %s to sharedPrefs", str, str2);
        this.f.edit().putString(str, str2).apply();
        return true;
    }
}
