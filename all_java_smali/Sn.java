package com.yandex.metrica.impl.ob;

import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Sn {
    public _p.a a(Zm zm) {
        _p.a aVar = new _p.a();
        aVar.c = zm.f() == null ? aVar.c : zm.f().longValue();
        aVar.d = TimeUnit.MILLISECONDS.toSeconds(zm.d());
        aVar.g = TimeUnit.MILLISECONDS.toSeconds(zm.c());
        aVar.h = zm.b() == null ? 0 : C1947xc.a(zm.b());
        aVar.i = zm.e() == null ? 3 : C1947xc.a(zm.e());
        JSONArray jSONArrayA = zm.a();
        if (jSONArrayA != null) {
            aVar.e = C1947xc.b(jSONArrayA);
        }
        JSONArray jSONArrayG = zm.g();
        if (jSONArrayG != null) {
            aVar.f = C1947xc.a(jSONArrayG);
        }
        return aVar;
    }
}
