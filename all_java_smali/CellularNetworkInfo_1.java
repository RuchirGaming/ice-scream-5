package com.yandex.metrica.impl.interact;

import android.content.Context;
import com.yandex.metrica.impl.ob.Hv;
import com.yandex.metrica.impl.ob.Kv;
import com.yandex.metrica.impl.ob.L;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class CellularNetworkInfo {
    private String a = "";

    public CellularNetworkInfo(Context context) {
        new Hv(context, L.d().b().b()).a((Kv) new a(this));
    }

    public String getCelluralInfo() {
        return this.a;
    }
}
