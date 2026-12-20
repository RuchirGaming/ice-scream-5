package com.yandex.metrica.impl.ob;

import android.app.Activity;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1521gx {
    private final InterfaceC1941ww a;
    private final InterfaceC1889uw b;
    private final InterfaceC1915vw c;
    private final InterfaceC1837sw d;
    private final String e;

    public C1521gx(InterfaceC1941ww interfaceC1941ww, InterfaceC1889uw interfaceC1889uw, InterfaceC1915vw interfaceC1915vw, InterfaceC1837sw interfaceC1837sw, String str) {
        this.a = interfaceC1941ww;
        this.b = interfaceC1889uw;
        this.c = interfaceC1915vw;
        this.d = interfaceC1837sw;
        this.e = str;
    }

    public JSONObject a(Activity activity, Uw uw, Zw zw, C1627kw c1627kw, long j) {
        JSONObject jSONObjectA = this.a.a(activity, j);
        try {
            this.c.a(jSONObjectA, new JSONObject(), this.e);
            this.c.a(jSONObjectA, this.b.a(uw, zw, c1627kw, (jSONObjectA.toString().getBytes().length + (this.d.a(new JSONObject()).toString().getBytes().length - 2)) - 2), this.e);
        } catch (Throwable unused) {
        }
        return jSONObjectA;
    }
}
