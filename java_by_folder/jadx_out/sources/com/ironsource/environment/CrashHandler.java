package com.ironsource.environment;

import android.os.Build;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {
    private Thread.UncaughtExceptionHandler mBaseHandler;

    CrashHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.mBaseHandler = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (Build.VERSION.SDK_INT >= 19) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            StringBuilder sb = new StringBuilder();
            sb.append(th.toString());
            sb.append(System.lineSeparator());
            boolean z = false;
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb.append(stackTraceElement.toString());
                sb.append(";" + System.lineSeparator());
                if (stackTraceElement.toString().contains(CrashReporter.getInstance().getKeyword())) {
                    z = true;
                }
            }
            Throwable cause = th.getCause();
            if (cause != null) {
                sb.append("--CAUSE");
                sb.append(System.lineSeparator());
                sb.append(cause.toString());
                sb.append(System.lineSeparator());
                for (StackTraceElement stackTraceElement2 : cause.getStackTrace()) {
                    sb.append(stackTraceElement2.toString());
                    sb.append(";" + System.lineSeparator());
                    if (stackTraceElement2.toString().contains(CrashReporter.getInstance().getKeyword())) {
                        z = true;
                    }
                }
            }
            if (z) {
                new ExceptionLog(sb.toString(), "" + System.currentTimeMillis()).Save();
            }
            this.mBaseHandler.uncaughtException(thread, th);
        }
    }
}
