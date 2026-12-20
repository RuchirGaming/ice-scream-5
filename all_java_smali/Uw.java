package com.yandex.metrica.impl.ob;

import android.view.View;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Uw {
    private Cw a;

    Uw() {
    }

    void a(Ew ew, View view, InterfaceC1863tw interfaceC1863tw) {
        Cw cwA = ew.a(null, view, 0);
        this.a = cwA;
        if (cwA != null) {
            a(ew, cwA, view, 1, interfaceC1863tw);
        }
    }

    JSONObject a(Zw zw, C1627kw c1627kw, int i) {
        Cw cw = this.a;
        JSONObject jSONObject = cw != null ? cw.a(zw, c1627kw, i, 0).c : null;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    private void a(Ew ew, Cw cw, View view, int i, InterfaceC1863tw interfaceC1863tw) {
        List<View> listA = ew.a(view, i);
        if (listA.size() == 0) {
            interfaceC1863tw.a(cw.a());
            return;
        }
        for (View view2 : listA) {
            Cw cwA = ew.a(cw.a(), view2, i);
            if (cwA != null) {
                cw.a(cwA);
                a(ew, cwA, view2, i + 1, interfaceC1863tw);
            }
        }
    }
}
