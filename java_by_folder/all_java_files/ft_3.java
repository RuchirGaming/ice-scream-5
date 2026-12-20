package com.inmobi.media;

import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.exceptions.InvalidPlacementIdException;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: InMobiCrashHandler.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ft implements Thread.UncaughtExceptionHandler {
    private static final String b = ft.class.getSimpleName();
    private Thread.UncaughtExceptionHandler a;

    public ft(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = uncaughtExceptionHandler;
    }

    private static boolean a(Class<?> cls, StackTraceElement stackTraceElement) {
        if (stackTraceElement.getClassName().equals(cls.getName())) {
            for (Method method : PublisherCallbacks.class.getDeclaredMethods()) {
                if (stackTraceElement.getMethodName().equals(method.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a9 A[EDGE_INSN: B:36:0x00a9->B:37:0x00aa BREAK  A[LOOP:0: B:10:0x0014->B:33:0x00a3]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac A[Catch: Exception -> 0x00a7, TRY_LEAVE, TryCatch #0 {Exception -> 0x00a7, blocks: (B:4:0x0004, B:6:0x0008, B:9:0x000e, B:11:0x0016, B:13:0x0024, B:15:0x002c, B:17:0x0034, B:19:0x003c, B:21:0x0048, B:23:0x0058, B:25:0x0079, B:28:0x008a, B:30:0x0096, B:33:0x00a3, B:38:0x00ac), top: B:44:0x0004 }] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        boolean z = true;
        if (th != null) {
            try {
                if (!(th instanceof SdkNotInitializedException) && !(th instanceof InvalidPlacementIdException)) {
                    StackTraceElement[] stackTrace = th.getStackTrace();
                    int length = stackTrace.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            StackTraceElement stackTraceElement = stackTrace[i];
                            if (!a(InMobiInterstitial.a.class.getSuperclass(), stackTraceElement) && !a(InMobiInterstitial.a.class, stackTraceElement) && !a(InMobiNative.NativeCallbacks.class, stackTraceElement) && !a(InMobiBanner.a.class, stackTraceElement) && !a(InMobiBanner.a.class.getSuperclass(), stackTraceElement) && ((!stackTraceElement.getClassName().equals(InMobiSdk.class.getName()) || !stackTraceElement.getMethodName().equals(InMobiSdk.class.getDeclaredMethod("fireListener", SdkInitializationListener.class, String.class).getName())) && !stackTraceElement.getClassName().contains(ft.class.getName()))) {
                                if (stackTraceElement.getClassName().contains("com.inmobi.") || stackTraceElement.getClassName().contains("com.aerserv.")) {
                                    break;
                                    break;
                                }
                                i++;
                            } else {
                                break;
                            }
                        }
                        z = false;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
                if (z) {
                    fq.a().a(new fs(thread, th));
                }
            } catch (Exception e) {
                try {
                    fq.a().a(new fs(thread, e));
                    fq.a().a(new fs(thread, th));
                } catch (Exception unused) {
                }
            }
        } else {
            z = false;
            if (z) {
                fq.a().a(new fs(thread, th));
            }
        }
        this.a.uncaughtException(thread, th);
    }
}
