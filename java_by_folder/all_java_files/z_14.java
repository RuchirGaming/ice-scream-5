package com.fyber.inneractive.sdk.h;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.exoplayer2.C;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class z extends ab<com.fyber.inneractive.sdk.j.e> implements j {
    StringBuffer a;
    com.fyber.inneractive.sdk.config.a.s b;
    private final InneractiveAdRequest g;
    private Map<String, String> h;
    private final com.fyber.inneractive.sdk.l.c i;
    private com.fyber.inneractive.sdk.dv.g j;

    @Override // com.fyber.inneractive.sdk.h.y
    public final boolean g() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.h.y
    public final int h() {
        return 0;
    }

    public z(r<com.fyber.inneractive.sdk.j.e> rVar, InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.config.a.s sVar) {
        this(rVar, inneractiveAdRequest, new com.fyber.inneractive.sdk.l.b(sVar), new f(), sVar);
    }

    private z(r<com.fyber.inneractive.sdk.j.e> rVar, InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.l.c cVar, e eVar, com.fyber.inneractive.sdk.config.a.s sVar) {
        super(rVar, eVar);
        this.j = null;
        this.b = sVar;
        this.g = inneractiveAdRequest;
        this.i = cVar;
    }

    @Override // com.fyber.inneractive.sdk.h.y
    public final u c() {
        return u.POST;
    }

    @Override // com.fyber.inneractive.sdk.h.ab, com.fyber.inneractive.sdk.h.y
    public final Map<String, String> d() {
        String strE = com.fyber.inneractive.sdk.config.f.e();
        if (TextUtils.isEmpty(strE)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("mockadnetworkresponseid", strE);
        IAlog.b("NetworkRequestAd: Adding mock response header - %s", strE);
        return map;
    }

    @Override // com.fyber.inneractive.sdk.h.y
    public final int m() {
        return ah.a;
    }

    @Override // com.fyber.inneractive.sdk.h.ab, com.fyber.inneractive.sdk.h.y
    public final com.fyber.inneractive.sdk.config.a.s o() {
        return this.b;
    }

    @Override // com.fyber.inneractive.sdk.h.ab, com.fyber.inneractive.sdk.h.y
    public final byte[] e() {
        byte[] bytes = new byte[0];
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArrayI = this.i.i();
            if (jSONArrayI != null && jSONArrayI.length() > 0) {
                jSONObject2.put("experiments", jSONArrayI);
                jSONObject.put("sdk_experiments", jSONObject2);
            }
            UnitDisplayType unitDisplayTypeA = com.fyber.inneractive.sdk.l.a.a(this.g.getSpotId());
            JSONArray jSONArrayA = IAConfigManager.n().a.a(unitDisplayTypeA);
            if (jSONArrayA.length() > 0) {
                jSONObject.put("user_sessions", jSONArrayA);
            }
            int iA = IAConfigManager.c().a.a("dv_enabled", 0, 0);
            if (unitDisplayTypeA != null && iA == 1) {
                com.fyber.inneractive.sdk.dv.g gVarA = IAConfigManager.d().a(unitDisplayTypeA);
                this.j = gVarA;
                if (gVarA != null) {
                    jSONObject.put("gdem_signal", gVarA.a.getQuery());
                }
            }
            if (Build.VERSION.SDK_INT >= 19) {
                bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
            } else {
                bytes = jSONObject.toString().getBytes(C.UTF8_NAME);
            }
            IAlog.b("request json body - %s", jSONObject.toString());
        } catch (Exception unused) {
            IAlog.b("Failed building body for ad request!", new Object[0]);
        }
        return bytes;
    }

    @Override // com.fyber.inneractive.sdk.h.j
    public final Map<String, String> a() {
        return this.h;
    }

    @Override // com.fyber.inneractive.sdk.h.j
    public final StringBuffer b() {
        return this.a;
    }

    private static StringBuffer a(InputStream inputStream) {
        try {
            return com.fyber.inneractive.sdk.util.q.a(inputStream);
        } catch (Exception e) {
            IAlog.a("failed create response builder in network request ad", e, new Object[0]);
            return null;
        }
    }

    @Override // com.fyber.inneractive.sdk.h.y
    public final String k() {
        String strA;
        String strA2 = com.fyber.inneractive.sdk.config.f.a();
        if (TextUtils.isEmpty(strA2)) {
            strA = "https://" + IAConfigManager.n.h.g;
        } else {
            strA = com.fyber.inneractive.sdk.config.a.a(strA2, "clientRequestEnhancedXmlAd");
        }
        return com.fyber.inneractive.sdk.util.ai.a(strA, new aa(this.g, this.i).a());
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Type inference failed for: r7v11, types: [T, com.fyber.inneractive.sdk.j.e] */
    @Override // com.fyber.inneractive.sdk.h.y
    public final w<com.fyber.inneractive.sdk.j.e> a(InputStream inputStream, Map<String, List<String>> map, int i) throws Exception {
        String str;
        List<String> list;
        if (map != null) {
            HashMap map2 = new HashMap();
            if (map != null) {
                for (String str2 : map.keySet()) {
                    if (str2 != null && (list = map.get(str2)) != null && list.size() > 0) {
                        map2.put(str2, list.get(0));
                    }
                }
            }
            this.h = map2;
        }
        if (inputStream != null) {
            this.a = a(inputStream);
        }
        x xVar = new x();
        if (map != null) {
            try {
                List<String> list2 = map.get(i.RETURNED_AD_TYPE.E);
                if (list2 != null) {
                    str = list2.get(0);
                } else {
                    str = null;
                }
            } catch (Exception e) {
                IAlog.a("failed parse ad network request", e, new Object[0]);
                throw new v(e);
            }
        } else {
            str = null;
        }
        int i2 = str != null ? Integer.parseInt(str) : 6;
        com.fyber.inneractive.sdk.j.a aVarA = com.fyber.inneractive.sdk.j.a.a(i2);
        if (aVarA == null) {
            aVarA = com.fyber.inneractive.sdk.j.a.RETURNED_ADTYPE_MRAID;
        }
        com.fyber.inneractive.sdk.j.b bVarA = com.fyber.inneractive.sdk.c.c.a.a.a(aVarA);
        if (bVarA != null) {
            IAlog.b("Received ad type %s - Got parser! %s", Integer.valueOf(i2), bVarA);
            bVarA.a(this);
            ?? A = bVarA.a((String) null);
            if (this.j != null) {
                A.a(this.j);
            }
            xVar.a = A;
            if (this.f != null) {
                this.f.a("sdkParsedResponse");
            }
            return xVar;
        }
        IAlog.d("Received ad type %s does not have an appropriate parser!", Integer.valueOf(i2));
        if (com.fyber.inneractive.sdk.c.c.a.a.a.size() == 0) {
            Log.e("Inneractive_error", "Critical error raised while fetching an ad - please make sure you have added all the required fyber libraries (ia-mraid-kit, ia-video-kit) to your project");
        }
        throw new v("Could not find parser for ad type " + i2);
    }

    @Override // com.fyber.inneractive.sdk.h.ab, com.fyber.inneractive.sdk.h.y
    public final ak q() {
        com.fyber.inneractive.sdk.config.a.a.a aVar;
        com.fyber.inneractive.sdk.config.a.s sVar = this.b;
        if (sVar != null && (aVar = (com.fyber.inneractive.sdk.config.a.a.a) sVar.a(com.fyber.inneractive.sdk.config.a.a.a.class)) != null) {
            return new ak(Math.max(aVar.a("connect_timeout", 5000), 1), Math.max(aVar.a("read_timeout", 5000), 1));
        }
        return super.q();
    }
}
