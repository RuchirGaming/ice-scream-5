package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1589jl implements Mi {
    private final Context a;
    private final Ri b;
    private final Mi c;

    C1589jl(Context context, Ri ri, Mi mi) {
        this.a = context;
        this.b = ri;
        this.c = mi;
    }

    private void a() {
    }

    @Override // com.yandex.metrica.impl.ob.Mi
    public void a(String str, byte[] bArr) {
        a();
        this.c.a(str, bArr);
    }

    @Override // com.yandex.metrica.impl.ob.Mi
    public void remove(String str) {
        a();
        this.c.remove(str);
    }

    @Override // com.yandex.metrica.impl.ob.Mi
    public byte[] a(String str) {
        a();
        return this.c.a(str);
    }
}
