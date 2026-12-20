package com.my.target;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class v extends e.a {
    private v() {
    }

    public static v k() {
        return new v();
    }

    @Override // com.my.target.e.a
    public int b(a aVar, Context context) {
        return ij.ac(context).getFlags();
    }

    @Override // com.my.target.e.a
    protected Map<String, String> c(a aVar, Context context) {
        Map<String, String> mapC = super.c(aVar, context);
        Map<String, String> mapSnapshot = cs.cf().snapshot();
        if (mapSnapshot != null && mapSnapshot.size() > 0) {
            StringBuilder sb = new StringBuilder();
            boolean z = false;
            for (String str : mapSnapshot.keySet()) {
                if (z) {
                    sb.append(",");
                } else {
                    z = true;
                }
                sb.append(str);
            }
            String string = sb.toString();
            mapC.put("exb", string);
            ae.a("Exclude list: " + string);
        }
        return mapC;
    }
}
