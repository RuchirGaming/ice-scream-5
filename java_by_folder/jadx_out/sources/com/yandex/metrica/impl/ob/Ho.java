package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public class Ho extends Bo {
    private Io g;

    public Ho(Context context) {
        this(context, null);
    }

    @Override // com.yandex.metrica.impl.ob.Bo
    protected String c() {
        return "_serviceproviderspreferences";
    }

    public boolean e() {
        return this.d.getBoolean(this.g.a(), false);
    }

    public void f() {
        a(this.g.a()).a();
    }

    public Ho(Context context, String str) {
        super(context, str);
        this.g = new Io("LOCATION_TRACKING_ENABLED");
    }
}
