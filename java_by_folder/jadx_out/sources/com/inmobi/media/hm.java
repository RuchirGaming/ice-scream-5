package com.inmobi.media;

import com.ironsource.sdk.constants.Constants;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: IdentityInfo.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hm {
    private static final String a = hm.class.getSimpleName();

    public static Map<String, String> a() {
        HashMap map = new HashMap();
        try {
            map.put("mk-version", gv.a());
            Boolean boolF = hx.a().f();
            if (boolF != null) {
                map.put("u-id-adt", String.valueOf(boolF.booleanValue() ? 1 : 0));
            }
            map.put("ts", String.valueOf(Calendar.getInstance().getTimeInMillis()));
            Calendar calendar = Calendar.getInstance();
            map.put(Constants.RequestParameters.TIMEZONE_ID, String.valueOf(calendar.get(15) + calendar.get(16)));
            ho hoVarA = ho.a();
            HashMap map2 = new HashMap();
            if (hoVarA.d && hoVarA.a != null) {
                map2.put("u-s-id", hoVarA.a);
            }
            map.putAll(map2);
        } catch (Exception unused) {
        }
        return map;
    }
}
