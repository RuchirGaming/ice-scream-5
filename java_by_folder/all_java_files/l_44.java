package com.fyber.inneractive.sdk.config;

import android.content.Context;
import java.io.Serializable;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class l implements p.a {
    Context a;
    private b b;

    /* JADX INFO: Access modifiers changed from: private */
    static class a {
        static l a = new l(0);
    }

    /* synthetic */ l(byte b2) {
        this();
    }

    private static class b implements Serializable {
        static final long serialVersionUID = 2;
        String a;
        boolean b;
        boolean c;

        private b() {
        }

        /* synthetic */ b(byte b) {
            this();
        }
    }

    private l() {
        this.b = new b((byte) 0);
    }

    @Override // com.fyber.inneractive.sdk.config.p.a
    public final synchronized void a(String str, boolean z, boolean z2) {
        this.b.a = str;
        this.b.b = z;
        this.b.c = z2;
    }

    public static String a() {
        if (a.a.b != null) {
            return a.a.b.a;
        }
        return null;
    }

    public static boolean b() {
        if (a.a.b != null) {
            return a.a.b.c;
        }
        return false;
    }

    public static boolean c() {
        if (a.a.b != null) {
            return a.a.b.b;
        }
        return false;
    }
}
