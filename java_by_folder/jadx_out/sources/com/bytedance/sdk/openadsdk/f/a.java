package com.bytedance.sdk.openadsdk.f;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.ironsource.sdk.controller.BannerJSAdapter;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsAppAdDownloadManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a implements c {
    private final i a;
    private final b b;
    private final Map<String, com.a.a.a.a.a.c> c = new HashMap();

    @Override // com.bytedance.sdk.openadsdk.f.c
    public void a() {
    }

    @Override // com.bytedance.sdk.openadsdk.f.c
    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.f.c
    public void b(JSONObject jSONObject) {
    }

    private a(b bVar, i iVar) {
        this.b = bVar;
        this.a = iVar;
    }

    public static a a(b bVar, i iVar) {
        return new a(bVar, iVar);
    }

    @Override // com.bytedance.sdk.openadsdk.f.c
    public void c() {
        this.c.clear();
    }

    private i a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        i iVar = new i();
        iVar.b(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            iVar.k(str);
        }
        if (this.a == null) {
            return iVar;
        }
        String strA = iVar.Q() != null ? iVar.Q().a() : null;
        if (TextUtils.isEmpty(strA)) {
            return this.a;
        }
        return (this.a.Q() == null || !strA.equals(this.a.Q().a())) ? iVar : this.a;
    }

    @Override // com.bytedance.sdk.openadsdk.f.c
    public void a(Context context, JSONObject jSONObject, String str, int i, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        a(context, a(jSONObjectOptJSONObject, str), jSONObjectOptJSONObject, i, z);
    }

    private void a(Context context, i iVar, JSONObject jSONObject, int i, boolean z) {
        if (context == null || iVar == null || iVar.Q() == null || jSONObject == null || this.b == null || this.c.get(iVar.Q().a()) != null) {
            return;
        }
        String strA = ag.a(i);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        this.c.put(iVar.Q().a(), a(context, iVar, jSONObject, strA, z));
    }

    @Override // com.bytedance.sdk.openadsdk.f.c
    public void a(Context context, JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        a(context, a(jSONObjectOptJSONObject, (String) null), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(Context context, i iVar, String str) {
        if (context == 0 || iVar == null) {
            return;
        }
        if (iVar.Q() == null) {
            com.a.a.a.a.a.d.a(context, iVar, str).d();
            return;
        }
        com.a.a.a.a.a.c cVar = this.c.get(iVar.Q().a());
        if (cVar != null) {
            cVar.d();
        }
        if (context instanceof com.bytedance.sdk.openadsdk.core.video.c.b) {
            ((com.bytedance.sdk.openadsdk.core.video.c.b) context).E();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.f.c
    public void a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        a(a(jSONObjectOptJSONObject, (String) null), jSONObjectOptJSONObject);
    }

    private void a(i iVar, JSONObject jSONObject) {
        if (this.b == null || iVar == null || iVar.Q() == null) {
            return;
        }
        String strA = iVar.Q().a();
        if (this.c.containsKey(strA)) {
            this.c.remove(strA);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(TJAdUnitConstants.String.MESSAGE, BannerJSAdapter.SUCCESS);
                jSONObject2.put("status", "unsubscribed");
                jSONObject2.put("appad", jSONObject);
                this.b.a("app_ad_event", jSONObject2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    private com.a.a.a.a.a.c a(Context context, i iVar, JSONObject jSONObject, String str, boolean z) {
        com.a.a.a.a.a.c cVarA = com.a.a.a.a.a.d.a(context, iVar, str);
        cVarA.a(true);
        return cVarA;
    }
}
