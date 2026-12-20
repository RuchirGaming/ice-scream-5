package com.my.target;

import com.ironsource.sdk.constants.Constants;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class in {
    public static String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String value = entry.getValue();
            if (value != null) {
                String key = entry.getKey();
                String strEncode = ip.encode(value);
                if (z) {
                    z = false;
                } else {
                    sb.append(Constants.RequestParameters.AMPERSAND);
                }
                sb.append(key);
                sb.append(Constants.RequestParameters.EQUAL);
                sb.append(strEncode);
            }
        }
        return sb.toString();
    }
}
