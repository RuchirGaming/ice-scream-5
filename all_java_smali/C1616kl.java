package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1616kl {
    private static volatile C1616kl a;
    private final Map<String, Ki> b;
    private final Map<String, Ni> c;
    private final Map<String, Mi> d;
    private final Ii e;
    private final Context f;
    private Ki g;
    private Mi h;
    private Mi i;
    private Ni j;
    private Ni k;
    private Ni l;
    private Ni m;
    private Ni n;
    private Ni o;
    private Pi p;
    private Oi q;
    private Qi r;

    public C1616kl(Context context) {
        this(context, _i.a());
    }

    public static C1616kl a(Context context) {
        if (a == null) {
            synchronized (C1616kl.class) {
                if (a == null) {
                    a = new C1616kl(context.getApplicationContext());
                }
            }
        }
        return a;
    }

    private Ni m() {
        if (this.n == null) {
            this.n = new C1643ll("preferences", new Yi(this.f, a("metrica_client_data.db"), "metrica_client_data.db"));
        }
        return this.n;
    }

    private Ni n() {
        if (this.j == null) {
            this.j = new C1643ll(l(), "preferences");
        }
        return this.j;
    }

    private Mi o() {
        if (this.h == null) {
            this.h = new C1562il(new Zi(l()), "binary_data");
        }
        return this.h;
    }

    private Ni p() {
        if (this.l == null) {
            this.l = new C1643ll(l(), "startup");
        }
        return this.l;
    }

    public synchronized Ni b(Le le) {
        Ni c1643ll;
        String string = le.toString();
        c1643ll = this.c.get(string);
        if (c1643ll == null) {
            c1643ll = new C1643ll(c(le), "preferences");
            this.c.put(string, c1643ll);
        }
        return c1643ll;
    }

    public synchronized Ki c(Le le) {
        Ki kiA;
        String strD = d(le);
        kiA = this.b.get(strD);
        if (kiA == null) {
            kiA = a(strD, this.e.b());
            this.b.put(strD, kiA);
        }
        return kiA;
    }

    public synchronized Pi d() {
        if (this.p == null) {
            this.p = new Pi(l());
        }
        return this.p;
    }

    public synchronized Qi e() {
        if (this.r == null) {
            this.r = new Qi(l(), "permissions");
        }
        return this.r;
    }

    public synchronized Ni f() {
        if (this.k == null) {
            this.k = new C1670ml(this.f, Ri.SERVICE, n());
        }
        return this.k;
    }

    public synchronized Ni g() {
        return n();
    }

    public synchronized Mi h() {
        if (this.i == null) {
            this.i = new C1589jl(this.f, Ri.SERVICE, o());
        }
        return this.i;
    }

    public synchronized Mi i() {
        return o();
    }

    public synchronized Ni j() {
        if (this.m == null) {
            this.m = new C1670ml(this.f, Ri.SERVICE, p());
        }
        return this.m;
    }

    public synchronized Ni k() {
        return p();
    }

    public synchronized Ki l() {
        if (this.g == null) {
            this.g = a("metrica_data.db", this.e.c());
        }
        return this.g;
    }

    public C1616kl(Context context, Ii ii) {
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.f = context;
        this.e = ii;
    }

    private static String d(Le le) {
        return "db_metrica_" + le;
    }

    public synchronized Oi c() {
        if (this.q == null) {
            this.q = new Oi(l());
        }
        return this.q;
    }

    public synchronized Ni b() {
        return m();
    }

    private String b(String str) {
        try {
            File noBackupFilesDir = this.f.getNoBackupFilesDir();
            File file = new File(noBackupFilesDir, str);
            if (!file.exists() && a(noBackupFilesDir, str)) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("-journal");
                a(noBackupFilesDir, sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("-shm");
                a(noBackupFilesDir, sb2.toString());
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append("-wal");
                a(noBackupFilesDir, sb3.toString());
            }
            return file.getAbsolutePath();
        } catch (Throwable unused) {
            return str;
        }
    }

    public synchronized Mi a(Le le) {
        Mi c1562il;
        String string = le.toString();
        c1562il = this.d.get(string);
        if (c1562il == null) {
            c1562il = new C1562il(new Zi(c(le)), "binary_data");
            this.d.put(string, c1562il);
        }
        return c1562il;
    }

    public synchronized Ni a() {
        if (this.o == null) {
            this.o = new C1670ml(this.f, Ri.CLIENT, m());
        }
        return this.o;
    }

    Ki a(String str, Ti ti) {
        return new Ki(this.f, a(str), ti);
    }

    private String a(String str) {
        return C1818sd.a(21) ? b(str) : str;
    }

    private boolean a(File file, String str) {
        File databasePath = this.f.getDatabasePath(str);
        if (databasePath == null || !databasePath.exists()) {
            return false;
        }
        return databasePath.renameTo(new File(file, str));
    }
}
