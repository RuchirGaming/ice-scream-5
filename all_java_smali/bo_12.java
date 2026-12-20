package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.yandex.mobile.ads.AdRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bo implements bi {
    protected final hg a;

    public bo(hg hgVar) {
        this.a = hgVar;
    }

    @Override // com.yandex.mobile.ads.impl.bi
    public Map<String, Object> a(Context context) {
        HashMap map = new HashMap();
        AdRequest adRequestC = this.a.c();
        if (adRequestC != null) {
            Map<String, String> parameters = adRequestC.getParameters();
            if (parameters != null) {
                map.putAll(parameters);
            }
            map.put("age", adRequestC.getAge());
            map.put("context_tags", adRequestC.getContextTags());
            map.put(InneractiveMediationDefs.KEY_GENDER, adRequestC.getGender());
            map.put("location", adRequestC.getLocation());
            ht htVarA = hs.a().a(context);
            Boolean boolG = htVarA != null ? htVarA.g() : null;
            if (boolG != null) {
                map.put("user_consent", boolG);
            }
        }
        return map;
    }

    @Override // com.yandex.mobile.ads.impl.bi
    public final Map<String, String> a(bv bvVar) {
        return bvVar.b();
    }
}
