package com.fyber.inneractive.sdk.c;

import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class b {
    public final Set<a> a;

    public interface a {
        com.fyber.inneractive.sdk.e.b a();

        boolean a(InneractiveAdSpot inneractiveAdSpot);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.c.b$b, reason: collision with other inner class name */
    public static class C0086b {
        public static b a = new b(0);
    }

    /* synthetic */ b(byte b) {
        this();
    }

    private b() {
        this.a = new HashSet();
    }

    public final com.fyber.inneractive.sdk.e.b a(InneractiveAdSpot inneractiveAdSpot) {
        for (a aVar : this.a) {
            if (aVar.a(inneractiveAdSpot)) {
                return aVar.a();
            }
        }
        return null;
    }

    public final void a(a aVar) {
        this.a.add(aVar);
    }
}
