package com.sensorsdata.analytics.android.minisdk;

import android.content.SharedPreferences;
import android.util.Log;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class PersistentSuperProperties extends PersistentIdentity<JSONObject> {
    PersistentSuperProperties(Future<SharedPreferences> future) {
        super(future, "super_properties", new PersistentIdentity.PersistentSerializer<JSONObject>() { // from class: com.sensorsdata.analytics.android.minisdk.PersistentSuperProperties.1
            @Override // com.sensorsdata.analytics.android.minisdk.PersistentIdentity.PersistentSerializer
            public JSONObject create() {
                return new JSONObject();
            }

            @Override // com.sensorsdata.analytics.android.minisdk.PersistentIdentity.PersistentSerializer
            public JSONObject load(String str) {
                try {
                    return new JSONObject(str);
                } catch (JSONException e) {
                    Log.e("Persistent", "failed to load SuperProperties from SharedPreferences.", e);
                    return null;
                }
            }

            @Override // com.sensorsdata.analytics.android.minisdk.PersistentIdentity.PersistentSerializer
            public String save(JSONObject jSONObject) {
                return jSONObject.toString();
            }
        });
    }
}
