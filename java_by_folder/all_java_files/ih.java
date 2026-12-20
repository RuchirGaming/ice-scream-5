package com.my.target;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ih {
    private final a adConfig;
    private final ct section;

    private ih(ct ctVar, a aVar) {
        this.section = ctVar;
        this.adConfig = aVar;
    }

    public static ih a(ct ctVar, a aVar) {
        return new ih(ctVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(cj cjVar) {
        String id = cjVar.getId();
        try {
            JSONObject jSONObjectCi = this.section.ci();
            if (jSONObjectCi == null) {
                ae.a("unable to change cached notification for banner " + id + ": no raw data in section");
                return null;
            }
            JSONObject jSONObject = jSONObjectCi.getJSONObject(this.section.getName());
            if (jSONObject == null) {
                ae.a("unable to change cached notification for banner " + id + ": no section object in raw data");
                return null;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("banners");
            if (jSONArray == null) {
                ae.a("unable to change cached notification for banner " + id + ": no banners array in section object");
                return null;
            }
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = (JSONObject) jSONArray.get(i);
                String string = jSONObject2.getString("bannerID");
                if (string != null && string.equals(id)) {
                    jSONObject2.put("hasNotification", cjVar.isHasNotification());
                    ae.a("notification changed in raw data for banner " + id);
                    return jSONObjectCi.toString();
                }
            }
            return null;
        } catch (Throwable th) {
            ae.a("error updating cached notification for section " + this.section.getName() + " and banner " + id + ": " + th);
        }
    }

    public void a(final cj cjVar, boolean z, Context context) {
        if (cjVar.isHasNotification() != z) {
            cjVar.setHasNotification(z);
            final Context applicationContext = context.getApplicationContext();
            af.a(new Runnable() { // from class: com.my.target.ih.1
                @Override // java.lang.Runnable
                public void run() {
                    String strB = ih.this.b(cjVar);
                    if (strB == null) {
                        return;
                    }
                    hy hyVarY = hy.Y(applicationContext);
                    if (hyVarY != null) {
                        hyVarY.a(ih.this.adConfig.getSlotId(), strB, true);
                        return;
                    }
                    ae.a("unable to open disk cache and save text data for slotId: " + ih.this.adConfig.getSlotId());
                }
            });
        }
    }
}
