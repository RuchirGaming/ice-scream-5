package com.vungle.warren.log;

import android.util.Log;
import com.vungle.warren.utility.FileUtility;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.LineNumberReader;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class LogPersister {
    private static final String SDK_CRASH_LOG_FILE_PATTERN = "crash_";
    private static final String SDK_LOGS_DIR = "sdk_logs";
    private static final String SDK_LOG_FILE_CRASH = "_crash";
    private static final String SDK_LOG_FILE_PATTERN = "log_";
    private static final String SDK_LOG_FILE_PENDING = "_pending";
    private static final String TAG = LogPersister.class.getSimpleName();
    private int entryCount;
    private LogManager.SdkLoggingEventListener listener;
    private File logDir;
    private File logFile;
    private int maximumEntries = 100;

    LogPersister(File file) {
        if (file != null) {
            File orCreateLogDir = getOrCreateLogDir(file);
            this.logDir = orCreateLogDir;
            if (orCreateLogDir != null) {
                this.logFile = getOrCreateLogFile(orCreateLogDir);
            }
        }
    }

    void setSdkLoggingEventListener(LogManager.SdkLoggingEventListener sdkLoggingEventListener) {
        this.listener = sdkLoggingEventListener;
    }

    void setMaximumEntries(int i) {
        if (i <= 0) {
            i = 100;
        }
        this.maximumEntries = i;
    }

    void saveLogData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) throws Throwable {
        boolean z;
        if (this.logDir == null) {
            Log.w(TAG, "No log cache dir found.");
            return;
        }
        File file = this.logFile;
        if (file == null || !file.exists()) {
            Log.d(TAG, "current log file maybe deleted, create new one.");
            File orCreateLogFile = getOrCreateLogFile(this.logDir);
            this.logFile = orCreateLogFile;
            if (orCreateLogFile == null || !orCreateLogFile.exists()) {
                Log.w(TAG, "Can't create log file, maybe no space left.");
                return;
            }
        }
        LogEntry logEntry = new LogEntry(str, str2, str3, str4, str5, str6, TimeZone.getDefault().getID(), getDateText(System.currentTimeMillis()), str7, str8, str9);
        FileWriter fileWriter = null;
        try {
            try {
                FileWriter fileWriter2 = new FileWriter(this.logFile, true);
                try {
                    if (this.entryCount > 0) {
                        fileWriter2.append((CharSequence) "\n");
                    }
                    fileWriter2.append((CharSequence) logEntry.toJsonString());
                    fileWriter2.flush();
                    FileUtility.closeQuietly(fileWriter2);
                    z = true;
                } catch (IOException unused) {
                    fileWriter = fileWriter2;
                    Log.e(TAG, "Failed to write sdk logs.");
                    z = false;
                    FileUtility.closeQuietly(fileWriter);
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    FileUtility.closeQuietly(fileWriter);
                    throw th;
                }
            } catch (IOException unused2) {
            }
            if (z) {
                int i = this.entryCount + 1;
                this.entryCount = i;
                if (i >= this.maximumEntries) {
                    if (renameFile(this.logFile, this.logFile.getName() + SDK_LOG_FILE_PENDING)) {
                        this.logFile = getOrCreateLogFile(this.logDir);
                    }
                    LogManager.SdkLoggingEventListener sdkLoggingEventListener = this.listener;
                    if (sdkLoggingEventListener != null) {
                        sdkLoggingEventListener.sendPendingLogs();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    File[] getPendingFiles() {
        File file = this.logDir;
        if (file == null) {
            Log.w(TAG, "No log cache dir found.");
            return null;
        }
        return file.listFiles(new FilenameFilter() { // from class: com.vungle.warren.log.LogPersister.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str) {
                return str.endsWith(LogPersister.SDK_LOG_FILE_PENDING);
            }
        });
    }

    private File getOrCreateLogDir(File file) {
        File fileCreateFileOrDirectory = createFileOrDirectory(file, SDK_LOGS_DIR, true);
        if (fileCreateFileOrDirectory != null && fileCreateFileOrDirectory.exists()) {
            return fileCreateFileOrDirectory;
        }
        Log.e(TAG, "Failed to create vungle logs dir");
        return null;
    }

    File getOrCreateLogFile(File file) throws Throwable {
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.vungle.warren.log.LogPersister.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str) {
                return !str.endsWith(LogPersister.SDK_LOG_FILE_PENDING);
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            this.entryCount = 0;
            return createFileOrDirectory(file, SDK_LOG_FILE_PATTERN + System.currentTimeMillis() + UUID.randomUUID().toString(), false);
        }
        Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.vungle.warren.log.LogPersister.3
            @Override // java.util.Comparator
            public int compare(File file2, File file3) {
                return file3.getName().compareTo(file2.getName());
            }
        });
        File file2 = fileArrListFiles[0];
        int fileLineCount = getFileLineCount(file2.getAbsolutePath());
        if (fileLineCount <= 0 || fileLineCount < this.maximumEntries) {
            this.entryCount = fileLineCount;
            return file2;
        }
        File orCreateLogFile = null;
        try {
            if (renameFile(this.logFile, this.logFile.getName() + SDK_LOG_FILE_PENDING)) {
                orCreateLogFile = getOrCreateLogFile(file);
            }
        } catch (Exception unused) {
        }
        if (orCreateLogFile != null) {
            return orCreateLogFile;
        }
        this.entryCount = fileLineCount;
        return file2;
    }

    private File createFileOrDirectory(File file, String str, boolean z) {
        boolean zCreateNewFile;
        File file2 = new File(file, str);
        if (file2.exists()) {
            zCreateNewFile = true;
        } else if (!z) {
            try {
                zCreateNewFile = file2.createNewFile();
            } catch (IOException e) {
                Log.e(TAG, "", e);
                zCreateNewFile = false;
            }
        } else {
            zCreateNewFile = file2.mkdir();
        }
        if (zCreateNewFile) {
            return file2;
        }
        return null;
    }

    private boolean renameFile(File file, String str) {
        if (!file.exists() || !file.isFile()) {
            return false;
        }
        File file2 = new File(this.logDir, str);
        if (file2.exists()) {
            return false;
        }
        return file.renameTo(file2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    static int getFileLineCount(String str) throws Throwable {
        LineNumberReader lineNumberReader = null;
        try {
            try {
                LineNumberReader lineNumberReader2 = new LineNumberReader(new FileReader((String) str));
                do {
                    try {
                    } catch (Exception unused) {
                        lineNumberReader = lineNumberReader2;
                        str = -1;
                        str = -1;
                        if (lineNumberReader != null) {
                            lineNumberReader.close();
                        }
                        return str;
                    } catch (Throwable th) {
                        th = th;
                        lineNumberReader = lineNumberReader2;
                        if (lineNumberReader != null) {
                            try {
                                lineNumberReader.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                } while (lineNumberReader2.readLine() != null);
                int lineNumber = lineNumberReader2.getLineNumber();
                lineNumberReader2.close();
                str = lineNumber;
            } catch (Exception unused3) {
            }
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
        return str;
    }

    private static String getDateText(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(j));
    }

    File[] getCrashReportFiles(int i) {
        File file = this.logDir;
        if (file == null) {
            Log.w(TAG, "No log cache dir found.");
            return null;
        }
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.vungle.warren.log.LogPersister.4
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str) {
                return str.endsWith(LogPersister.SDK_LOG_FILE_CRASH);
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return null;
        }
        Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.vungle.warren.log.LogPersister.5
            @Override // java.util.Comparator
            public int compare(File file2, File file3) {
                return file3.getName().compareTo(file2.getName());
            }
        });
        return (File[]) Arrays.copyOfRange(fileArrListFiles, 0, Math.min(fileArrListFiles.length, i));
    }

    public void saveCrashLogData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) throws Throwable {
        if (this.logDir == null) {
            Log.w(TAG, "No log cache dir found.");
            return;
        }
        LogEntry logEntry = new LogEntry(str, str2, str3, str4, str5, str6, TimeZone.getDefault().getID(), getDateText(System.currentTimeMillis()), str7, str8, str9);
        boolean z = false;
        File fileCreateFileOrDirectory = createFileOrDirectory(this.logDir, SDK_CRASH_LOG_FILE_PATTERN + System.currentTimeMillis(), false);
        if (fileCreateFileOrDirectory == null) {
            return;
        }
        FileWriter fileWriter = null;
        try {
            try {
                FileWriter fileWriter2 = new FileWriter(fileCreateFileOrDirectory, true);
                try {
                    fileWriter2.append((CharSequence) logEntry.toJsonString());
                    fileWriter2.flush();
                    FileUtility.closeQuietly(fileWriter2);
                    z = true;
                } catch (IOException unused) {
                    fileWriter = fileWriter2;
                    Log.e(TAG, "Failed to write crash log.");
                    FileUtility.closeQuietly(fileWriter);
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    FileUtility.closeQuietly(fileWriter);
                    throw th;
                }
            } catch (IOException unused2) {
            }
            if (z) {
                renameFile(fileCreateFileOrDirectory, fileCreateFileOrDirectory.getName() + SDK_LOG_FILE_CRASH);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
