package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cw {
    private final List<Cw> a = new ArrayList();
    private final C1628kx b;

    static class a {
        final int a;
        final int b;
        final JSONObject c;

        a(int i, int i2, JSONObject jSONObject) {
            this.a = i;
            this.b = i2;
            this.c = jSONObject;
        }
    }

    public Cw(C1628kx c1628kx) {
        this.b = c1628kx;
    }

    public void a(Cw cw) {
        this.a.add(cw);
    }

    public C1628kx a() {
        return this.b;
    }

    public a a(Zw zw, C1627kw c1627kw, int i, int i2) {
        int i3;
        JSONObject jSONObject = new JSONObject();
        int i4 = i2 + 1;
        try {
            C1628kx.c cVarA = this.b.a(c1627kw);
            boolean z = true;
            boolean z2 = zw.f || this.b.a();
            if (cVarA != null && zw.i) {
                z = false;
            }
            if (z2 && z) {
                jSONObject = this.b.a(zw, cVarA);
            }
            JSONObject jSONObject2 = jSONObject;
            try {
                int length = i + jSONObject2.toString().getBytes().length;
                try {
                    JSONArray jSONArray = new JSONArray();
                    jSONObject2.put("ch", jSONArray);
                    int i5 = length + 8;
                    if (i5 <= zw.m && i4 <= zw.l) {
                        Iterator<Cw> it = this.a.iterator();
                        i3 = i5;
                        int i6 = i4;
                        while (it.hasNext()) {
                            try {
                                a aVarA = it.next().a(zw, c1627kw, jSONArray, i3, i6);
                                if (aVarA.a == 0) {
                                    break;
                                }
                                i6 += aVarA.b;
                                i3 += aVarA.a;
                            } catch (Throwable unused) {
                                length = i3;
                                i4 = i6;
                                i3 = length;
                                jSONObject = jSONObject2;
                            }
                        }
                        jSONObject = jSONObject2;
                        i4 = i6;
                        return new a(i3 - i, i4 - i2, jSONObject);
                    }
                    return new a(0, 0, null);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                i3 = i;
            }
        } catch (Throwable unused4) {
            i3 = i;
        }
    }

    private a a(Zw zw, C1627kw c1627kw, JSONArray jSONArray, int i, int i2) {
        a aVarA = a(zw, c1627kw, i + 1, i2);
        JSONObject jSONObject = aVarA.c;
        if (jSONObject != null) {
            jSONArray.put(jSONObject);
        }
        return aVarA;
    }
}
