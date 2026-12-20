package com.yodo1.nohttp;

import android.text.TextUtils;
import com.yodo1.nohttp.tools.BasicMultiValueMap;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class Params extends BasicMultiValueMap<String, Object> {
    public Params() {
        super(new LinkedHashMap<String, List<Object>>() { // from class: com.yodo1.nohttp.Params.1
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public boolean containsKey(Object obj) {
                if (obj != null) {
                    obj = Params.formatKey(obj.toString());
                }
                return super.containsKey(obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public List<Object> get(Object obj) {
                if (obj != null) {
                    obj = Params.formatKey(obj.toString());
                }
                return (List) super.get(obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public List<Object> put(String str, List<Object> list) {
                return (List) super.put(Params.formatKey(str), list);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public List<Object> remove(Object obj) {
                if (obj != null) {
                    obj = Params.formatKey(obj.toString());
                }
                return (List) super.remove(obj);
            }
        });
    }

    public static String formatKey(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }
}
