package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ds {
    public JSONObject a(List<Fs> list) {
        JSONObject jSONObject = new JSONObject();
        for (Fs fs : list) {
            try {
                jSONObject.put(fs.a, new JSONObject().put("classes", new JSONArray((Collection) fs.b)));
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }

    public List<Fs> b(List<Fs> list) {
        ArrayList arrayList = new ArrayList();
        for (Fs fs : list) {
            ArrayList arrayList2 = new ArrayList(fs.b.size());
            for (String str : fs.b) {
                if (_c.a(str)) {
                    arrayList2.add(str);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new Fs(fs.a, arrayList2));
            }
        }
        return arrayList;
    }
}
