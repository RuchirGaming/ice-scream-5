package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.CounterConfiguration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1394cd {
    private final C1421dd a;
    private final Context b;
    private final Map<String, C1367bd> c = new HashMap();

    public C1394cd(Context context, C1421dd c1421dd) {
        this.b = context;
        this.a = c1421dd;
    }

    public synchronized C1367bd a(String str, CounterConfiguration.a aVar) {
        C1367bd c1367bd;
        c1367bd = this.c.get(str);
        if (c1367bd == null) {
            c1367bd = new C1367bd(str, this.b, aVar, this.a);
            this.c.put(str, c1367bd);
        }
        return c1367bd;
    }
}
