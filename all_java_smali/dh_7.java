package com.my.target;

import android.content.Context;
import android.os.Build;
import android.util.Base64;
import com.google.android.exoplayer2.C;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.nio.charset.Charset;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dh {
    private static String eY = "https://ad.mail.ru/sdk/log/";
    public static boolean eZ = true;
    private String fa;
    private String fb;
    private String fc;
    private String n;
    private final String name;
    private int slotId;
    private final String type;

    private dh(String str, String str2) {
        this.name = str;
        this.type = str2;
    }

    public static dh M(String str) {
        return new dh(str, "error");
    }

    public dh N(String str) {
        this.fa = str;
        return this;
    }

    public dh O(String str) {
        this.fb = str;
        return this;
    }

    public dh P(String str) {
        this.fc = str;
        return this;
    }

    String cN() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TapjoyConstants.TJC_SDK_PLACEMENT, "myTarget");
            jSONObject.put("sdkver", "5.11.12");
            jSONObject.put("os", Constants.JAVASCRIPT_INTERFACE_NAME);
            jSONObject.put("osver", Build.VERSION.RELEASE);
            jSONObject.put("type", this.type);
            jSONObject.put("name", this.name);
            if (this.fa != null) {
                jSONObject.put(TJAdUnitConstants.String.MESSAGE, this.fa);
            }
            if (this.slotId > 0) {
                jSONObject.put("slot", this.slotId);
            }
            if (this.fb != null) {
                jSONObject.put("url", this.fb);
            }
            if (this.fc != null) {
                jSONObject.put("bannerId", this.fc);
            }
            if (this.n != null) {
                jSONObject.put("data", this.n);
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public dh v(int i) {
        this.slotId = i;
        return this;
    }

    public void v(final Context context) {
        af.b(new Runnable() { // from class: com.my.target.dh.1
            @Override // java.lang.Runnable
            public void run() {
                String strCN = dh.this.cN();
                ae.a("send message to log:\n " + strCN);
                if (dh.eZ) {
                    dd.cH().L(Base64.encodeToString(strCN.getBytes(Charset.forName(C.UTF8_NAME)), 0)).f(dh.eY, context);
                }
            }
        });
    }
}
