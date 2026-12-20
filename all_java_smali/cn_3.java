package com.inmobi.media;

import android.os.Build;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: TokenRequest.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cn extends gh {
    public String a;
    public Map<String, String> b;

    public cn(hy hyVar) {
        super("POST", null, false, hyVar, false, false, "application/x-www-form-urlencoded");
        this.v = gu.f();
        this.q = false;
    }

    @Override // com.inmobi.media.gh
    public final void a() {
        String strD;
        super.a();
        String strA = is.a();
        if (strA != null) {
            this.i.put("ufid", strA);
        }
        this.i.putAll(ib.a().d());
        this.i.putAll(hm.a());
        this.i.put("d-media-volume", String.valueOf(hi.a(gu.c(), this.u)));
        d(this.i);
        if (this.a != null) {
            this.i.put("p-keywords", this.a);
        }
        Map<String, String> map = this.b;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!this.i.containsKey(entry.getKey())) {
                    this.i.put(entry.getKey(), entry.getValue());
                }
            }
        }
        JSONObject jSONObject = ((fo) fb.a("signals", this.v, null)).ext;
        if (jSONObject != null && jSONObject.length() > 0) {
            this.i.put("im-ext", jSONObject.toString());
        }
        if (Build.VERSION.SDK_INT >= 29 && (strD = hj.d()) != null) {
            this.i.put("d-device-gesture-margins", strD);
        }
        Map<String, String> map2 = this.i;
        ez ezVar = (ez) fb.a("ads", this.v, null);
        map2.put("cct-enabled", String.valueOf((ezVar != null && ezVar.cctEnabled) && g.a(gu.c()) != null));
        this.i.putAll(hn.c());
        this.i.putAll(hj.c());
    }
}
