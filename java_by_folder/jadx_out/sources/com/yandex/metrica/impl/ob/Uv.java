package com.yandex.metrica.impl.ob;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Uv {
    private final LinkedList<JSONObject> a;
    private final Ij b;
    private final LinkedList<String> c;
    private final InterfaceC1837sw d;
    private int e;

    Uv(int i, Ij ij) {
        this(i, ij, new Pv());
    }

    private JSONObject c() {
        JSONObject jSONObjectRemoveLast = this.a.removeLast();
        this.c.removeLast();
        return jSONObjectRemoveLast;
    }

    void a(JSONObject jSONObject) {
        if (this.a.size() == this.e) {
            c();
        }
        b(jSONObject);
        if (this.c.isEmpty()) {
            return;
        }
        this.b.a(this.c);
    }

    public List<JSONObject> b() {
        return this.a;
    }

    Uv(int i, Ij ij, InterfaceC1837sw interfaceC1837sw) {
        this.a = new LinkedList<>();
        this.c = new LinkedList<>();
        this.e = i;
        this.b = ij;
        this.d = interfaceC1837sw;
        a(ij);
    }

    private void b(JSONObject jSONObject) {
        String string = jSONObject.toString();
        this.a.addFirst(jSONObject);
        this.c.addFirst(string);
    }

    private void a(Ij ij) {
        List<String> listE = ij.e();
        for (int iMax = Math.max(0, listE.size() - this.e); iMax < listE.size(); iMax++) {
            String str = listE.get(iMax);
            try {
                a(new JSONObject(str), str);
            } catch (Throwable unused) {
            }
        }
    }

    public JSONObject a() {
        return this.d.a(new JSONArray((Collection) this.a));
    }

    private void a(JSONObject jSONObject, String str) {
        this.a.addLast(jSONObject);
        this.c.addLast(str);
    }
}
