package com.yandex.metrica.impl.ob;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.br, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1381br implements InterfaceC1414cx {
    final /* synthetic */ C1408cr a;

    C1381br(C1408cr c1408cr) {
        this.a = c1408cr;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1414cx
    public void onError(String str) {
        this.a.a.onError(str);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1414cx
    public void onResult(JSONObject jSONObject) {
        this.a.a.onResult(jSONObject);
    }
}
