package com.bytedance.sdk.adnet.core;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: VNetLog.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class o {
    public static boolean a = Log.isLoggable("VNetLog", 2);
    private static String b = "VNetLog";

    public static void a(String str, Object... objArr) {
        if (a) {
            Log.v(b, e(str, objArr));
        }
    }

    public static void b(String str, Object... objArr) {
        Log.d(b, e(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        Log.e(b, e(str, objArr));
    }

    public static void a(Throwable th, String str, Object... objArr) {
        Log.e(b, e(str, objArr), th);
    }

    public static void d(String str, Object... objArr) {
        Log.wtf(b, e(str, objArr));
    }

    private static String e(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        for (int i = 2; i < stackTrace.length; i++) {
            if (!stackTrace[i].getClassName().equals("com.bytedance.sdk.adnet.VNetLog")) {
                String className = stackTrace[i].getClassName();
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                str2 = strSubstring.substring(strSubstring.lastIndexOf(36) + 1) + "." + stackTrace[i].getMethodName();
                return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
            }
        }
        str2 = "<unknown>";
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    /* JADX INFO: compiled from: VNetLog.java */
    static class a {
        public static final boolean a = o.a;
        private final List<C0051a> b = new ArrayList();
        private boolean c = false;

        a() {
        }

        /* JADX INFO: renamed from: com.bytedance.sdk.adnet.core.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VNetLog.java */
        private static class C0051a {
            public final String a;
            public final long b;
            public final long c;

            public C0051a(String str, long j, long j2) {
                this.a = str;
                this.b = j;
                this.c = j2;
            }
        }

        public synchronized void a(String str, long j) {
            if (this.c) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.b.add(new C0051a(str, j, SystemClock.elapsedRealtime()));
        }

        public synchronized void a(String str) {
            this.c = true;
            long jA = a();
            if (jA <= 0) {
                return;
            }
            long j = this.b.get(0).c;
            o.b("(%-4d ms) %s", Long.valueOf(jA), str);
            for (C0051a c0051a : this.b) {
                long j2 = c0051a.c;
                o.b("(+%-4d) [%2d] %s", Long.valueOf(j2 - j), Long.valueOf(c0051a.b), c0051a.a);
                j = j2;
            }
        }

        protected void finalize() throws Throwable {
            if (this.c) {
                return;
            }
            a("Request on the loose");
            o.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }

        private long a() {
            if (this.b.size() == 0) {
                return 0L;
            }
            long j = this.b.get(0).c;
            List<C0051a> list = this.b;
            return list.get(list.size() - 1).c - j;
        }
    }
}
