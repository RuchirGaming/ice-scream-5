package com.tapjoy.internal;

import com.tapjoy.TJAdUnitConstants;
import java.io.InputStream;
import java.net.URI;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class bu<Result> extends bv<Result> {
    protected abstract Result a(bi biVar);

    @Override // com.tapjoy.internal.bv
    public final Map<String, Object> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Accept", "application/json");
        return linkedHashMap;
    }

    @Override // com.tapjoy.internal.bv
    public final Result a(URI uri, InputStream inputStream) {
        bi biVarA = bi.a(inputStream);
        biVarA.a("BASE_URI", uri);
        int iR = 0;
        try {
            biVarA.h();
            Result resultA = null;
            String strM = null;
            while (biVarA.j()) {
                String strL = biVarA.l();
                if ("status".equals(strL)) {
                    iR = biVarA.r();
                } else if (TJAdUnitConstants.String.MESSAGE.equals(strL)) {
                    strM = biVarA.m();
                } else if ("data".equals(strL)) {
                    resultA = a(biVarA);
                } else {
                    biVarA.s();
                }
            }
            biVarA.i();
            if (iR != 200) {
                throw new bw(iR, strM);
            }
            biVarA.close();
            return resultA;
        } catch (Throwable th) {
            biVarA.close();
            throw th;
        }
    }
}
