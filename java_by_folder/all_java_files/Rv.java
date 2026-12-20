package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Rv {
    private final Nv a;
    private final Lv b;

    Rv(Context context) {
        this(new Nv(context), new Lv());
    }

    Kw a(Activity activity, Xw xw) {
        if (xw == null) {
            return Kw.NULL_UI_ACCESS_CONFIG;
        }
        if (!xw.a) {
            return Kw.UI_PARING_FEATURE_DISABLED;
        }
        C1812rx c1812rx = xw.e;
        if (c1812rx == null) {
            return Kw.NULL_UI_PARSING_CONFIG;
        }
        if (this.a.a(activity, c1812rx)) {
            return Kw.FORBIDDEN_FOR_APP;
        }
        return this.b.a(activity, xw.e) ? Kw.FORBIDDEN_FOR_ACTIVITY : Kw.OK;
    }

    Rv(Nv nv, Lv lv) {
        this.a = nv;
        this.b = lv;
    }
}
