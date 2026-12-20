package com.yandex.metrica.impl.ob;

import java.util.HashMap;
import org.json.JSONException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Tx extends HashMap<String, String> {
    private int a;

    public Tx() {
        this.a = 0;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String put(String str, String str2) {
        if (!containsKey(str)) {
            if (str2 == null) {
                return null;
            }
            this.a += str.length() + str2.length();
            return (String) super.put(str, str2);
        }
        if (str2 == null) {
            return remove((Object) str);
        }
        String str3 = get(str);
        this.a += str2.length() - (str3 == null ? 0 : str3.length());
        return (String) super.put(str, str2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public String remove(Object obj) {
        if (containsKey(obj)) {
            String str = get(obj);
            this.a -= ((String) obj).length() + (str == null ? 0 : str.length());
        }
        return (String) super.remove(obj);
    }

    public Tx(String str) throws JSONException {
        super(Lx.d(str));
        this.a = 0;
        for (String str2 : keySet()) {
            String str3 = (String) get(str2);
            this.a += str2.length() + (str3 == null ? 0 : str3.length());
        }
    }

    public int a() {
        return this.a;
    }
}
