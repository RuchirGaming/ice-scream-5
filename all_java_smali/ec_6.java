package com.tapjoy.internal;

import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ec extends dy {
    public ec(dz.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(bVar, hashSet, jSONObject, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.dz, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        dc dcVarA = dc.a();
        if (dcVarA != null) {
            for (cx cxVar : Collections.unmodifiableCollection(dcVarA.a)) {
                if (this.a.contains(cxVar.f)) {
                    dt dtVar = cxVar.c;
                    if (this.c >= dtVar.d && dtVar.c != dt.a.c) {
                        dtVar.c = dt.a.c;
                        dg.a().b(dtVar.c(), str);
                    }
                }
            }
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ String doInBackground(Object[] objArr) {
        return this.b.toString();
    }
}
