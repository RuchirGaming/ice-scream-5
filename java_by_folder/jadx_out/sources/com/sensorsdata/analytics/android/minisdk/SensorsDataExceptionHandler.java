package com.sensorsdata.analytics.android.minisdk;

import android.os.Process;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class SensorsDataExceptionHandler implements Thread.UncaughtExceptionHandler {
    private static final int SLEEP_TIMEOUT_MS = 3000;
    private static final String TAG = "Yodo1SensorsDataAPI.Exception";
    private static SensorsDataExceptionHandler sInstance;
    private final Thread.UncaughtExceptionHandler mDefaultExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();

    SensorsDataExceptionHandler() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static void init() {
        if (sInstance == null) {
            synchronized (SensorsDataExceptionHandler.class) {
                if (sInstance == null) {
                    sInstance = new SensorsDataExceptionHandler();
                }
            }
        }
    }

    private void killProcessAndExit() {
        try {
            Thread.sleep(3000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Process.killProcess(Process.myPid());
        System.exit(10);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, final Throwable th) {
        Yodo1SensorsDataAPI.allInstances(new Yodo1SensorsDataAPI.InstanceProcessor() { // from class: com.sensorsdata.analytics.android.minisdk.SensorsDataExceptionHandler.1
            @Override // com.sensorsdata.analytics.android.minisdk.Yodo1SensorsDataAPI.InstanceProcessor
            public void process(Yodo1SensorsDataAPI yodo1SensorsDataAPI) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        StringWriter stringWriter = new StringWriter();
                        PrintWriter printWriter = new PrintWriter(stringWriter);
                        th.printStackTrace(printWriter);
                        Throwable cause = th;
                        while (true) {
                            cause = cause.getCause();
                            if (cause == null) {
                                break;
                            } else {
                                cause.printStackTrace(printWriter);
                            }
                        }
                        printWriter.close();
                        jSONObject.put("app_crashed_reason", stringWriter.toString());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    yodo1SensorsDataAPI.track("AppCrashed", jSONObject);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
        Yodo1SensorsDataAPI.allInstances(new Yodo1SensorsDataAPI.InstanceProcessor() { // from class: com.sensorsdata.analytics.android.minisdk.SensorsDataExceptionHandler.2
            @Override // com.sensorsdata.analytics.android.minisdk.Yodo1SensorsDataAPI.InstanceProcessor
            public void process(Yodo1SensorsDataAPI yodo1SensorsDataAPI) {
                yodo1SensorsDataAPI.flush();
            }
        });
        if (this.mDefaultExceptionHandler == null) {
            killProcessAndExit();
            return;
        }
        try {
            Thread.sleep(3000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.mDefaultExceptionHandler.uncaughtException(thread, th);
    }
}
