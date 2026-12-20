package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cc {
    private boolean b(String str) {
        return str.contains(Constants.RequestParameters.EQUAL);
    }

    private Map<String, String> c(String str) {
        Map<String, String> mapE = e(str);
        HashMap map = new HashMap(mapE.size());
        for (Map.Entry<String, String> entry : mapE.entrySet()) {
            map.put(Uri.decode(entry.getKey()), Uri.decode(entry.getValue()));
        }
        return map;
    }

    private String d(String str) {
        int iLastIndexOf = str.lastIndexOf(63);
        return iLastIndexOf >= 0 ? str.substring(iLastIndexOf + 1) : str;
    }

    private Map<String, String> e(String str) {
        HashMap map = new HashMap();
        if (str != null) {
            String strD = d(str);
            if (b(strD)) {
                for (String str2 : strD.split(Constants.RequestParameters.AMPERSAND)) {
                    int iIndexOf = str2.indexOf(Constants.RequestParameters.EQUAL);
                    if (iIndexOf >= 0) {
                        map.put(str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1));
                    } else {
                        map.put(str2, "");
                    }
                }
            }
        }
        return map;
    }

    public C1578ja a(String str) {
        String strDecode = Uri.decode(e(str).get("appmetrica_deep_link"));
        return new C1578ja(strDecode, !TextUtils.isEmpty(strDecode) ? c(strDecode) : null, str);
    }
}
