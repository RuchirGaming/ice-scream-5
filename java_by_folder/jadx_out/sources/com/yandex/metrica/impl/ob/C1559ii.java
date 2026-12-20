package com.yandex.metrica.impl.ob;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ii, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1559ii {
    public final C1720oi a;
    public final List<C1720oi> b;
    public final String c;

    public C1559ii(C1720oi c1720oi, List<C1720oi> list, String str) {
        this.a = c1720oi;
        this.b = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.c = str;
    }

    public C1559ii(String str) {
        this(null, null, str);
    }
}
