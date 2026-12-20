package com.vungle.warren.log;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.vungle.warren.Vungle;
import com.vungle.warren.VungleApiClient;
import com.vungle.warren.VungleLogger;
import com.vungle.warren.persistence.CacheManager;
import com.yodo1.nohttp.db.BasicSQLHelper;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class LogManager {
    public static final boolean DEFAULT_CRASH_COLLECT_ENABLED = false;
    public static final int DEFAULT_CRASH_SEND_BATCH_MAX = 5;
    public static final boolean DEFAULT_LOGGING_ENABLED = false;
    static final String LOGGER_PREFS_FILENAME = "vungle_logger_prefs";
    static final String PREFS_CRASH_BATCH_MAX_KEY = "crash_batch_max";
    static final String PREFS_CRASH_COLLECT_FILTER_KEY = "crash_collect_filter";
    static final String PREFS_CRASH_REPORT_ENABLED_KEY = "crash_report_enabled";
    static final String PREFS_LOGGING_ENABLED_KEY = "logging_enabled";
    private static final String TAG = LogManager.class.getSimpleName();
    public static String sDefaultCollectFilter = "com.vungle";
    private String bundleID;
    private Context context;
    private int crashBatchMax;
    private String crashCollectFilter;
    private AtomicBoolean crashReportEnabled;
    private Map<String, String> customDataMap;
    private Executor ioExecutor;
    private boolean isCrashReportInit;
    private JVMCrashCollector jvmCrashCollector;
    private LogPersister logPersister;
    private LogSender logSender;
    private AtomicBoolean loggingEnabled;
    private SdkLoggingEventListener sdkLoggingEventListener;

    interface SdkLoggingEventListener {
        boolean isCrashReportEnabled();

        void saveLog(VungleLogger.LoggerLevel loggerLevel, String str, String str2, String str3, String str4);

        void sendPendingLogs();
    }

    public LogManager(Context context, CacheManager cacheManager, VungleApiClient vungleApiClient, Executor executor) {
        this(context, new LogPersister(cacheManager.getCache()), new LogSender(context, vungleApiClient), executor);
    }

    LogManager(Context context, LogPersister logPersister, LogSender logSender, Executor executor) {
        this.loggingEnabled = new AtomicBoolean(false);
        this.crashReportEnabled = new AtomicBoolean(false);
        this.crashCollectFilter = sDefaultCollectFilter;
        this.crashBatchMax = 5;
        this.isCrashReportInit = false;
        this.customDataMap = new ConcurrentHashMap();
        this.sdkLoggingEventListener = new SdkLoggingEventListener() { // from class: com.vungle.warren.log.LogManager.2
            @Override // com.vungle.warren.log.LogManager.SdkLoggingEventListener
            public void sendPendingLogs() throws Throwable {
                LogManager.this.sendPendingLogs();
            }

            @Override // com.vungle.warren.log.LogManager.SdkLoggingEventListener
            public boolean isCrashReportEnabled() {
                return LogManager.this.isCrashReportEnabled();
            }

            @Override // com.vungle.warren.log.LogManager.SdkLoggingEventListener
            public void saveLog(VungleLogger.LoggerLevel loggerLevel, String str, String str2, String str3, String str4) {
                LogManager.this.saveLog(loggerLevel, str, str2, str3, str4);
            }
        };
        this.context = context;
        this.bundleID = context.getPackageName();
        this.logSender = logSender;
        this.logPersister = logPersister;
        this.ioExecutor = executor;
        logPersister.setSdkLoggingEventListener(this.sdkLoggingEventListener);
        Package r5 = Vungle.class.getPackage();
        if (r5 != null) {
            sDefaultCollectFilter = r5.getName();
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(LOGGER_PREFS_FILENAME, 0);
        if (sharedPreferences != null) {
            this.loggingEnabled.set(sharedPreferences.getBoolean(PREFS_LOGGING_ENABLED_KEY, false));
            this.crashReportEnabled.set(sharedPreferences.getBoolean(PREFS_CRASH_REPORT_ENABLED_KEY, false));
            this.crashCollectFilter = sharedPreferences.getString(PREFS_CRASH_COLLECT_FILTER_KEY, sDefaultCollectFilter);
            this.crashBatchMax = sharedPreferences.getInt(PREFS_CRASH_BATCH_MAX_KEY, 5);
        }
        initJvmCollector();
    }

    public void setMaxEntries(int i) {
        this.logPersister.setMaximumEntries(i);
    }

    public void setLoggingEnabled(boolean z) {
        if (this.loggingEnabled.compareAndSet(!z, z)) {
            SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(LOGGER_PREFS_FILENAME, 0).edit();
            editorEdit.putBoolean(PREFS_LOGGING_ENABLED_KEY, z);
            editorEdit.apply();
        }
    }

    public boolean isLoggingEnabled() {
        return this.loggingEnabled.get();
    }

    public boolean isCrashReportEnabled() {
        return this.crashReportEnabled.get();
    }

    public void addCustomData(String str, String str2) {
        this.customDataMap.put(str, str2);
    }

    public void removeCustomData(String str) {
        this.customDataMap.remove(str);
    }

    public void saveLog(final VungleLogger.LoggerLevel loggerLevel, final String str, final String str2, final String str3, final String str4) {
        this.ioExecutor.execute(new Runnable() { // from class: com.vungle.warren.log.LogManager.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                String headerUa = VungleApiClient.getHeaderUa();
                String json = LogManager.this.customDataMap.isEmpty() ? null : new Gson().toJson(LogManager.this.customDataMap);
                if (loggerLevel == VungleLogger.LoggerLevel.CRASH && LogManager.this.isCrashReportEnabled()) {
                    LogManager.this.logPersister.saveCrashLogData(str2, loggerLevel.toString(), str, "", headerUa, LogManager.this.bundleID, json, str3, str4);
                } else if (LogManager.this.isLoggingEnabled()) {
                    LogManager.this.logPersister.saveLogData(str2, loggerLevel.toString(), str, "", headerUa, LogManager.this.bundleID, json, str3, str4);
                }
            }
        });
    }

    public void sendSdkLogs() throws Throwable {
        sendCrashLogs();
        sendPendingLogs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPendingLogs() throws Throwable {
        if (!isLoggingEnabled()) {
            Log.d(TAG, "Logging disabled, no need to send log files.");
            return;
        }
        File[] pendingFiles = this.logPersister.getPendingFiles();
        if (pendingFiles == null || pendingFiles.length == 0) {
            Log.d(TAG, "No need to send empty files.");
        } else {
            this.logSender.sendLogs(pendingFiles);
        }
    }

    public synchronized void updateCrashReportConfig(boolean z, String str, int i) {
        boolean z2 = true;
        boolean z3 = this.crashReportEnabled.get() != z;
        boolean z4 = (TextUtils.isEmpty(str) || str.equals(this.crashCollectFilter)) ? false : true;
        int iMax = Math.max(i, 0);
        if (this.crashBatchMax == iMax) {
            z2 = false;
        }
        if (z3 || z4 || z2) {
            SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(LOGGER_PREFS_FILENAME, 0).edit();
            if (z3) {
                this.crashReportEnabled.set(z);
                editorEdit.putBoolean(PREFS_CRASH_REPORT_ENABLED_KEY, z);
            }
            if (z4) {
                if (BasicSQLHelper.ALL.equals(str)) {
                    this.crashCollectFilter = "";
                } else {
                    this.crashCollectFilter = str;
                }
                editorEdit.putString(PREFS_CRASH_COLLECT_FILTER_KEY, this.crashCollectFilter);
            }
            if (z2) {
                this.crashBatchMax = iMax;
                editorEdit.putInt(PREFS_CRASH_BATCH_MAX_KEY, iMax);
            }
            editorEdit.apply();
            if (this.jvmCrashCollector != null) {
                this.jvmCrashCollector.updateConfig(this.crashCollectFilter);
            }
            if (z) {
                initJvmCollector();
            }
        }
    }

    private void sendCrashLogs() throws Throwable {
        if (!isCrashReportEnabled()) {
            Log.d(TAG, "Crash report disabled, no need to send crash log files.");
            return;
        }
        File[] crashReportFiles = this.logPersister.getCrashReportFiles(this.crashBatchMax);
        if (crashReportFiles == null || crashReportFiles.length == 0) {
            Log.d(TAG, "No need to send empty crash log files.");
        } else {
            this.logSender.sendLogs(crashReportFiles);
        }
    }

    synchronized void initJvmCollector() {
        if (!this.isCrashReportInit) {
            if (!isCrashReportEnabled()) {
                Log.d(TAG, "crash report is disabled.");
                return;
            }
            if (this.jvmCrashCollector == null) {
                this.jvmCrashCollector = new JVMCrashCollector(this.sdkLoggingEventListener);
            }
            this.jvmCrashCollector.updateConfig(this.crashCollectFilter);
            this.isCrashReportInit = true;
        }
    }
}
