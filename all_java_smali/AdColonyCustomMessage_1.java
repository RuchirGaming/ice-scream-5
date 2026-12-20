package com.adcolony.sdk;

import com.tapjoy.TJAdUnitConstants;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class AdColonyCustomMessage {
    private String a;
    private String b;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AdColony.c();
            JSONObject jSONObjectB = x.b();
            x.a(jSONObjectB, "type", AdColonyCustomMessage.this.a);
            x.a(jSONObjectB, TJAdUnitConstants.String.MESSAGE, AdColonyCustomMessage.this.b);
            new c0("CustomMessage.native_send", 1, jSONObjectB).d();
        }
    }

    public AdColonyCustomMessage(String str, String str2) {
        if (s0.e(str) || s0.e(str2)) {
            this.a = str;
            this.b = str2;
        }
    }

    public String getMessage() {
        return this.b;
    }

    public String getType() {
        return this.a;
    }

    public void send() {
        try {
            AdColony.a.execute(new a());
        } catch (RejectedExecutionException unused) {
        }
    }

    public AdColonyCustomMessage set(String str, String str2) {
        this.a = str;
        this.b = str2;
        return this;
    }
}
