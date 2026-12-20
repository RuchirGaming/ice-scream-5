package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public class Fo extends Bo {
    private static final Io g = new Io("PREF_KEY_OFFSET");
    private Io h;

    public Fo(Context context, String str) {
        super(context, str);
        this.h = new Io(g.b(), null);
    }

    public long a(int i) {
        return this.d.getLong(this.h.a(), i);
    }

    @Override // com.yandex.metrica.impl.ob.Bo
    protected String c() {
        return "_servertimeoffset";
    }

    public void e() {
        a(this.h.a()).a();
    }
}
