package com.yandex.metrica.impl.ob;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1494fx implements InterfaceC1889uw {
    private final List<C1628kx> a;

    public C1494fx(List<C1628kx> list) {
        this.a = list;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1889uw
    public Object a(Uw uw, Zw zw, C1627kw c1627kw, int i) {
        JSONArray jSONArray = new JSONArray();
        if (this.a.isEmpty()) {
            return jSONArray;
        }
        Iterator<C1628kx> it = this.a.iterator();
        while (it.hasNext()) {
            i += a(it.next(), jSONArray, zw, c1627kw, i);
        }
        return jSONArray;
    }

    private int a(C1628kx c1628kx, JSONArray jSONArray, Zw zw, C1627kw c1627kw, int i) {
        C1628kx.c cVarA = c1628kx.a(c1627kw);
        if ((!zw.f && !c1628kx.a()) || (cVarA != null && zw.i)) {
            return 0;
        }
        JSONObject jSONObjectA = c1628kx.a(zw, cVarA);
        int length = jSONObjectA.toString().getBytes().length + 1;
        int length2 = jSONArray.length();
        if (i + length > zw.m || length2 >= zw.l) {
            return 0;
        }
        jSONArray.put(jSONObjectA);
        return length;
    }
}
