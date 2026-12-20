package com.tapjoy.internal;

import com.tapjoy.TapjoyConstants;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class ik<Result> extends bu<Result> {
    @Override // com.tapjoy.internal.bv
    public final String b() {
        return "POST";
    }

    @Override // com.tapjoy.internal.bv
    public final String d() {
        return "application/json";
    }

    @Override // com.tapjoy.internal.bv
    public Map<String, Object> e() {
        Map<String, Object> mapE = super.e();
        hb hbVarA = hb.a();
        mapE.put("sdk_ver", hbVarA.l + "/Android");
        mapE.put(TapjoyConstants.TJC_API_KEY, hbVarA.k);
        if (gy.a) {
            mapE.put("debug", Boolean.TRUE);
        }
        return mapE;
    }

    @Override // com.tapjoy.internal.bv
    public Result f() throws Exception {
        try {
            return (Result) super.f();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override // com.tapjoy.internal.bu
    @Nullable
    public Result a(bi biVar) {
        biVar.s();
        return null;
    }
}
