package com.sensorsdata.analytics.android.minisdk;

import android.content.SharedPreferences;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class PersistentFirstStart extends PersistentIdentity<Boolean> {
    PersistentFirstStart(Future<SharedPreferences> future) {
        super(future, "first_start", new PersistentIdentity.PersistentSerializer<Boolean>() { // from class: com.sensorsdata.analytics.android.minisdk.PersistentFirstStart.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.sensorsdata.analytics.android.minisdk.PersistentIdentity.PersistentSerializer
            public Boolean create() {
                return true;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.sensorsdata.analytics.android.minisdk.PersistentIdentity.PersistentSerializer
            public Boolean load(String str) {
                return false;
            }

            @Override // com.sensorsdata.analytics.android.minisdk.PersistentIdentity.PersistentSerializer
            public String save(Boolean bool) {
                return String.valueOf(true);
            }
        });
    }
}
