package com.fyber.inneractive.sdk.util;

import android.content.Context;
import com.fyber.inneractive.sdk.logger.FMPLogger;
import com.ironsource.sdk.constants.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class IAlog {
    public static int a = 4;
    public static int b = 1;
    private static final com.fyber.inneractive.sdk.logger.a c = new com.fyber.inneractive.sdk.logger.a();
    private static List<FMPLogger> d = new ArrayList<FMPLogger>() { // from class: com.fyber.inneractive.sdk.util.IAlog.1
        {
            add(IAlog.c);
        }
    };

    public static void a(Context context) {
        d.retainAll(Collections.singleton(c));
        String strB = com.fyber.inneractive.sdk.config.f.b();
        if (strB != null) {
            for (String str : strB.split(",")) {
                try {
                    FMPLogger fMPLogger = (FMPLogger) Class.forName(str).newInstance();
                    fMPLogger.initialize(context);
                    d.add(fMPLogger);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void a(String str, Object... objArr) {
        Iterator<FMPLogger> it = d.iterator();
        while (it.hasNext()) {
            it.next().verbose(str, objArr);
        }
    }

    public static void b(String str, Object... objArr) {
        Iterator<FMPLogger> it = d.iterator();
        while (it.hasNext()) {
            it.next().debug(str, objArr);
        }
    }

    public static void c(String str, Object... objArr) {
        Iterator<FMPLogger> it = d.iterator();
        while (it.hasNext()) {
            it.next().info(str, objArr);
        }
    }

    public static void d(String str, Object... objArr) {
        Iterator<FMPLogger> it = d.iterator();
        while (it.hasNext()) {
            it.next().warning(str, objArr);
        }
    }

    public static void e(String str, Object... objArr) {
        Iterator<FMPLogger> it = d.iterator();
        while (it.hasNext()) {
            it.next().error(str, null, objArr);
        }
    }

    public static void a(String str, Throwable th, Object... objArr) {
        Iterator<FMPLogger> it = d.iterator();
        while (it.hasNext()) {
            it.next().error(str, th, objArr);
        }
    }

    public static void a(int i, String str, Object... objArr) {
        Iterator<FMPLogger> it = d.iterator();
        while (it.hasNext()) {
            it.next().log(i, null, str, objArr);
        }
    }

    public static String a(Object obj) {
        return "(" + Thread.currentThread().getName() + "): " + obj.getClass().getSimpleName() + Constants.RequestParameters.LEFT_BRACKETS + Integer.toHexString(System.identityHashCode(obj)) + "] ";
    }

    public static String a(Class<?> cls) {
        return "(" + Thread.currentThread().getName() + "): " + cls.getSimpleName() + Constants.RequestParameters.LEFT_BRACKETS + Integer.toHexString(System.identityHashCode(cls)) + "] ";
    }

    public static class a {
        long a = System.currentTimeMillis();
        String b;
        String c;

        public a(String str, String str2) {
            this.c = str;
            this.b = str2;
        }

        public final void a() {
            IAlog.a(this.c + "timelog: " + this.b + " took " + (System.currentTimeMillis() - this.a) + " msec", new Object[0]);
        }
    }
}
