package com.bytedance.sdk.adnet.d;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class d {
    private a a;
    private b b;

    /* JADX INFO: compiled from: Logger.java */
    public enum a {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    /* JADX INFO: compiled from: Logger.java */
    public interface b {
        void a(String str, String str2);

        void b(String str, String str2);
    }

    private d() {
        this.a = a.OFF;
        this.b = new com.bytedance.sdk.adnet.d.b();
    }

    /* JADX INFO: compiled from: Logger.java */
    private static class c {
        private static final d a = new d();
    }

    public static void a(a aVar) {
        synchronized (d.class) {
            c.a.a = aVar;
        }
    }

    public static void a(String str, String str2) {
        if (c.a.a.compareTo(a.ERROR) <= 0) {
            c.a.b.a(str, str2);
        }
    }

    public static void b(String str, String str2) {
        if (c.a.a.compareTo(a.DEBUG) <= 0) {
            c.a.b.b(str, str2);
        }
    }
}
