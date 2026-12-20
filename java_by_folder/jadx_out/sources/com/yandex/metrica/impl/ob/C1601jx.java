package com.yandex.metrica.impl.ob;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1601jx implements InterfaceC1967xw {
    private final InterfaceC1414cx a;
    private final C1574ix b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jx$a */
    static class a {
        a() {
        }

        C1601jx a(InterfaceC1414cx interfaceC1414cx, boolean z) {
            return new C1601jx(interfaceC1414cx, z);
        }
    }

    C1601jx(InterfaceC1414cx interfaceC1414cx, boolean z) {
        this(interfaceC1414cx, new C1574ix(z));
    }

    void a(boolean z) {
        this.b.a(z);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1967xw
    public void onError(String str) {
        this.b.a();
        this.a.onError(str);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1967xw
    public void onResult(JSONObject jSONObject) {
        this.b.a();
        this.a.onResult(jSONObject);
    }

    C1601jx(InterfaceC1414cx interfaceC1414cx, C1574ix c1574ix) {
        this.a = interfaceC1414cx;
        this.b = c1574ix;
        c1574ix.b();
    }
}
