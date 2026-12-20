package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1378bo implements InterfaceC1458eo {
    private static final EnumSet<C1843tc.a> a = EnumSet.of(C1843tc.a.OFFLINE);
    private Hx b = new Ex();
    private final Context c;

    public C1378bo(Context context) {
        this.c = context;
    }

    public boolean a() {
        return !a.contains(this.b.a(this.c));
    }
}
