package com.sensorsdata.analytics.android.minisdk;

import android.content.SharedPreferences;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class PersistentFirstDay extends PersistentIdentity<String> {
    PersistentFirstDay(Future<SharedPreferences> future) {
        super(future, "first_day", new PersistentIdentity.PersistentSerializer<String>() { // from class: com.sensorsdata.analytics.android.minisdk.PersistentFirstDay.1
            @Override // com.sensorsdata.analytics.android.minisdk.PersistentIdentity.PersistentSerializer
            public String create() {
                return null;
            }

            @Override // com.sensorsdata.analytics.android.minisdk.PersistentIdentity.PersistentSerializer
            public String load(String str) {
                return str;
            }

            @Override // com.sensorsdata.analytics.android.minisdk.PersistentIdentity.PersistentSerializer
            public String save(String str) {
                return str;
            }
        });
    }
}
