package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: UnifiedIDNetworkInterface.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class it {
    static iv b;
    private static final Object c = new Object();
    static Set<InMobiUnifiedIdInterface> a = new LinkedHashSet();

    private it() {
    }

    public static void a() {
        synchronized (c) {
            if (c()) {
                b.b();
            }
        }
        e();
    }

    private static void e() {
        id.a();
        fo.c cVarF = id.f();
        synchronized (c) {
            String str = cVarF.url;
            id.a();
            iv ivVar = new iv("POST", str, id.d(), gu.f(), cVarF.maxRetries, cVarF.retryInterval, cVarF.timeout);
            b = ivVar;
            gd gdVar = new gd(new iu(ivVar, a), b, JSONObject.class);
            gr.a().a("UnifiedIdNetworkCallRequested", new HashMap());
            gdVar.a();
        }
    }

    public static void a(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        if (inMobiUnifiedIdInterface != null) {
            a.add(inMobiUnifiedIdInterface);
        }
        if (c()) {
            return;
        }
        e();
    }

    public static void b() {
        synchronized (c) {
            if (b != null) {
                b.b();
                b = null;
            }
            a.clear();
        }
    }

    public static boolean c() {
        boolean z;
        synchronized (c) {
            z = (b == null || b.a.get()) ? false : true;
        }
        return z;
    }

    protected static void d() {
        synchronized (c) {
            b = null;
        }
    }
}
