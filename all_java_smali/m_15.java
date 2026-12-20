package com.bytedance.sdk.openadsdk.d;

import android.content.Context;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: compiled from: StatsBatchEventRepertoryImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class m extends o {
    @Override // com.bytedance.sdk.openadsdk.d.o
    public String c() {
        return "logstatsbatch";
    }

    public m(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.d.o, com.bytedance.sdk.openadsdk.d.f
    public int b() {
        return this.a.b("stats_serverbusy_retrycount", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.d.o, com.bytedance.sdk.openadsdk.d.f
    public void a(int i) {
        this.a.a("stats_serverbusy_retrycount", i);
    }

    public static String d() {
        return "CREATE TABLE IF NOT EXISTS logstatsbatch (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , " + TapjoyConstants.TJC_RETRY + " INTEGER default 0)";
    }
}
