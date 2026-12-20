package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1815sa {
    private final C1635ld a;
    private final A b;

    public C1815sa(Context context) {
        this(new C1635ld(context, "com.yandex.android.appmetrica.build_id"), new A(context, "com.yandex.android.appmetrica.is_offline"));
    }

    public String a() {
        return this.a.a();
    }

    public Boolean b() {
        return this.b.a();
    }

    C1815sa(C1635ld c1635ld, A a) {
        this.a = c1635ld;
        this.b = a;
    }
}
