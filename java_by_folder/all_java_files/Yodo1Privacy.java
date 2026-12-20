package com.yodo1.sdk.kit;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class Yodo1Privacy {
    private JSONObject a = new JSONObject();
    private boolean b = true;
    private boolean c = false;
    private boolean d = false;

    public boolean isAgeRestrictedUser() {
        return this.c;
    }

    public boolean isDoNotSell() {
        return this.d;
    }

    public boolean isHasUserConsent() {
        return this.b;
    }

    public boolean isReportData() {
        if (this.b && !this.c) {
            return !this.d;
        }
        return false;
    }

    public void setAgeRestrictedUser(boolean z) {
        this.c = z;
    }

    public void setDoNotSell(boolean z) {
        this.d = z;
    }

    public void setHasUserConsent(boolean z) {
        this.b = z;
    }

    public JSONObject toJson() {
        try {
            this.a.put("hasUserConsent", this.b);
            this.a.put("isAgeRestrictedUser", this.c);
            this.a.put("isDoNotSell", this.d);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this.a;
    }
}
