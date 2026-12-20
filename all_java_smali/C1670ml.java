package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ml, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1670ml implements Ni {
    private final Context a;
    private final Ri b;
    private final Ni c;

    public C1670ml(Context context, Ri ri, Ni ni) {
        this.a = context;
        this.b = ri;
        this.c = ni;
    }

    private void a() {
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public Ni a(String str, String str2) {
        a();
        this.c.a(str, str2);
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public void commit() {
        this.c.commit();
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public boolean getBoolean(String str, boolean z) {
        a();
        return this.c.getBoolean(str, z);
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public int getInt(String str, int i) {
        a();
        return this.c.getInt(str, i);
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public long getLong(String str, long j) {
        a();
        return this.c.getLong(str, j);
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public String getString(String str, String str2) {
        a();
        return this.c.getString(str, str2);
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public Ni remove(String str) {
        a();
        this.c.remove(str);
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public Ni a(String str, long j) {
        a();
        this.c.a(str, j);
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public Ni a(String str, int i) {
        a();
        this.c.a(str, i);
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public Ni a(String str, boolean z) {
        a();
        this.c.a(str, z);
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.Ni
    public boolean a(String str) {
        return this.c.a(str);
    }
}
