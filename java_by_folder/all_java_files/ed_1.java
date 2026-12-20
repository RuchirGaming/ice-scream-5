package com.tapjoy.internal;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ed extends dy {
    public ed(dz.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(bVar, hashSet, jSONObject, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.dz, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public final void onPostExecute(String str) {
        dc dcVarA;
        if (!TextUtils.isEmpty(str) && (dcVarA = dc.a()) != null) {
            for (cx cxVar : Collections.unmodifiableCollection(dcVarA.a)) {
                if (this.a.contains(cxVar.f)) {
                    dt dtVar = cxVar.c;
                    if (this.c >= dtVar.d) {
                        dtVar.c = dt.a.b;
                        dg.a().b(dtVar.c(), str);
                    }
                }
            }
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ String doInBackground(Object[] objArr) {
        if (dn.b(this.b, this.e.a())) {
            return null;
        }
        this.e.a(this.b);
        return this.b.toString();
    }
}
