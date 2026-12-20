package com.ironsource.sdk.precache;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.sdk.data.SSAFile;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class DownloadManager {
    public static final String FILE_ALREADY_EXIST = "file_already_exist";
    protected static final String FILE_NOT_FOUND_EXCEPTION = "file not found exception";
    static final int MESSAGE_EMPTY_URL = 1007;
    static final int MESSAGE_FILE_DOWNLOAD_FAIL = 1017;
    static final int MESSAGE_FILE_DOWNLOAD_SUCCESS = 1016;
    static final int MESSAGE_FILE_NOT_FOUND_EXCEPTION = 1018;
    static final int MESSAGE_GENERAL_HTTP_ERROR_CODE = 1011;
    static final int MESSAGE_HTTP_EMPTY_RESPONSE = 1006;
    static final int MESSAGE_HTTP_NOT_FOUND = 1005;
    static final int MESSAGE_IO_EXCEPTION = 1009;
    static final int MESSAGE_MALFORMED_URL_EXCEPTION = 1004;
    static final int MESSAGE_NUM_OF_BANNERS_TO_CACHE = 1013;
    static final int MESSAGE_OUT_OF_MEMORY_EXCEPTION = 1019;
    static final int MESSAGE_SOCKET_TIMEOUT_EXCEPTION = 1008;
    static final int MESSAGE_TMP_FILE_RENAME_FAILED = 1020;
    static final int MESSAGE_URI_SYNTAX_EXCEPTION = 1010;
    public static final String NO_DISK_SPACE = "no_disk_space";
    public static final String NO_NETWORK_CONNECTION = "no_network_connection";
    public static final int OPERATION_TIMEOUT = 5000;
    protected static final String OUT_OF_MEMORY_EXCEPTION = "out of memory exception";
    public static final String STORAGE_UNAVAILABLE = "sotrage_unavailable";
    private static final String TAG = "DownloadManager";
    private static final String TEMP_DIR_FOR_FILES = "temp";
    private static final String TEMP_PREFIX_FOR_FILES = "tmp_";
    private static final String UNABLE_TO_CREATE_FOLDER = "unable_to_create_folder";
    private static DownloadManager mDownloadManager;
    private final String mCacheRootDirectory;
    private DownloadHandler mDownloadHandler = getDownloadHandler();
    private Thread mMobileControllerThread;

    private DownloadManager(String str) {
        this.mCacheRootDirectory = str;
        IronSourceStorageUtils.deleteFolder(this.mCacheRootDirectory, TEMP_DIR_FOR_FILES);
        IronSourceStorageUtils.makeDir(this.mCacheRootDirectory, TEMP_DIR_FOR_FILES);
    }

    public static synchronized DownloadManager getInstance(String str) {
        if (mDownloadManager == null) {
            mDownloadManager = new DownloadManager(str);
        }
        return mDownloadManager;
    }

    static byte[] getBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr, 0, 8192);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    DownloadHandler getDownloadHandler() {
        return new DownloadHandler();
    }

    public void setOnPreCacheCompletion(OnPreCacheCompletion onPreCacheCompletion) {
        this.mDownloadHandler.setOnPreCacheCompletion(onPreCacheCompletion);
    }

    public synchronized void release() {
        mDownloadManager = null;
        if (this.mDownloadHandler != null) {
            this.mDownloadHandler.release();
            this.mDownloadHandler = null;
        }
    }

    public void downloadFile(SSAFile sSAFile) {
        new Thread(new SingleFileWorkerThread(sSAFile, this.mDownloadHandler, this.mCacheRootDirectory, getTempFilesDirectory(), SDKUtils.getFileName(sSAFile.getFile()))).start();
    }

    public void downloadMobileControllerFile(SSAFile sSAFile, String str) {
        Thread thread = new Thread(new SingleFileWorkerThread(sSAFile, this.mDownloadHandler, this.mCacheRootDirectory, getTempFilesDirectory(), str));
        this.mMobileControllerThread = thread;
        thread.start();
    }

    public boolean isMobileControllerThreadLive() {
        Thread thread = this.mMobileControllerThread;
        return thread != null && thread.isAlive();
    }

    String getTempFilesDirectory() {
        return this.mCacheRootDirectory + File.separator + TEMP_DIR_FOR_FILES;
    }

    static class SingleFileWorkerThread implements Runnable {
        private String mCacheRootDirectory;
        Handler mDownloadHandler;
        private String mFile;
        private String mFileName;
        private String mPath;
        private final String mTempFilesDirectory;
        private final long DEFAULT_CONNECTION_RETRIES = 3;
        private long mConnectionRetries = 3;

        SingleFileWorkerThread(SSAFile sSAFile, Handler handler, String str, String str2, String str3) {
            this.mFile = sSAFile.getFile();
            this.mPath = sSAFile.getPath();
            this.mFileName = str3;
            this.mCacheRootDirectory = str;
            this.mDownloadHandler = handler;
            this.mTempFilesDirectory = str2;
        }

        FileWorkerThread getFileWorkerThread(String str, String str2, String str3, long j, String str4) {
            return new FileWorkerThread(str, str2, str3, j, str4);
        }

        Message getMessage() {
            return new Message();
        }

        String makeDir(String str, String str2) {
            return IronSourceStorageUtils.makeDir(str, str2);
        }

        @Override // java.lang.Runnable
        public void run() {
            SSAFile sSAFile = new SSAFile(this.mFileName, this.mPath);
            Message message = getMessage();
            message.obj = sSAFile;
            String strMakeDir = makeDir(this.mCacheRootDirectory, this.mPath);
            if (strMakeDir == null) {
                message.what = 1017;
                sSAFile.setErrMsg(DownloadManager.UNABLE_TO_CREATE_FOLDER);
                this.mDownloadHandler.sendMessage(message);
            } else {
                int i = getFileWorkerThread(this.mFile, strMakeDir, sSAFile.getFile(), this.mConnectionRetries, this.mTempFilesDirectory).call().responseCode;
                message.what = 1016;
                if (i != 200) {
                    message.what = 1017;
                    sSAFile.setErrMsg(Utils.convertErrorCodeToMessage(i));
                }
                this.mDownloadHandler.sendMessage(message);
            }
        }
    }

    static class FileWorkerThread implements Callable<Result> {
        private long mConnectionRetries;
        private String mDirectory;
        private String mFileName;
        private String mFileUrl;
        private String mTmpFilesDirectory;

        public FileWorkerThread(String str, String str2, String str3, long j, String str4) {
            this.mFileUrl = str;
            this.mDirectory = str2;
            this.mFileName = str3;
            this.mConnectionRetries = j;
            this.mTmpFilesDirectory = str4;
        }

        int saveFile(byte[] bArr, String str) throws Exception {
            return IronSourceStorageUtils.saveFile(bArr, str);
        }

        boolean renameFile(String str, String str2) throws Exception {
            return IronSourceStorageUtils.renameFile(str, str2);
        }

        byte[] getBytes(InputStream inputStream) throws IOException {
            return DownloadManager.getBytes(inputStream);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Result call() {
            int i;
            if (this.mConnectionRetries == 0) {
                this.mConnectionRetries = 1L;
            }
            Result resultDownloadContent = null;
            for (int i2 = 0; i2 < this.mConnectionRetries && ((i = (resultDownloadContent = downloadContent(this.mFileUrl, i2)).responseCode) == 1008 || i == 1009); i2++) {
            }
            if (resultDownloadContent != null && resultDownloadContent.body != null) {
                String str = this.mDirectory + File.separator + this.mFileName;
                String str2 = this.mTmpFilesDirectory + File.separator + DownloadManager.TEMP_PREFIX_FOR_FILES + this.mFileName;
                try {
                    if (saveFile(resultDownloadContent.body, str2) == 0) {
                        resultDownloadContent.responseCode = 1006;
                    } else if (!renameFile(str2, str)) {
                        resultDownloadContent.responseCode = 1020;
                    }
                } catch (FileNotFoundException unused) {
                    resultDownloadContent.responseCode = 1018;
                } catch (Error e) {
                    if (!TextUtils.isEmpty(e.getMessage())) {
                        Logger.i(DownloadManager.TAG, e.getMessage());
                    }
                    resultDownloadContent.responseCode = 1019;
                } catch (Exception e2) {
                    if (!TextUtils.isEmpty(e2.getMessage())) {
                        Logger.i(DownloadManager.TAG, e2.getMessage());
                    }
                    resultDownloadContent.responseCode = 1009;
                }
            }
            return resultDownloadContent;
        }

        /* JADX WARN: Code duplicated, block: B:105:0x0138 A[PHI: r4 r9
          0x0138: PHI (r4v13 java.net.HttpURLConnection) = 
          (r4v6 java.net.HttpURLConnection)
          (r4v7 java.net.HttpURLConnection)
          (r4v8 java.net.HttpURLConnection)
          (r4v9 java.net.HttpURLConnection)
          (r4v14 java.net.HttpURLConnection)
         binds: [B:58:0x00e1, B:95:0x0126, B:86:0x0116, B:104:0x0136, B:77:0x0106] A[DONT_GENERATE, DONT_INLINE]
          0x0138: PHI (r9v16 int) = (r9v6 int), (r9v8 int), (r9v9 int), (r9v10 int), (r9v18 int) binds: [B:58:0x00e1, B:95:0x0126, B:86:0x0116, B:104:0x0136, B:77:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:121:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:67:0x00f1  */
        Result downloadContent(String str, int i) throws Throwable {
            HttpURLConnection httpURLConnection;
            HttpURLConnection httpURLConnection2;
            InputStream inputStream;
            int i2;
            Result result = new Result();
            if (TextUtils.isEmpty(str)) {
                result.url = str;
                result.responseCode = 1007;
                return result;
            }
            InputStream inputStream2 = null;
            inputStream = null;
            inputStream = null;
            inputStream = null;
            inputStream = null;
            inputStream = null;
            inputStream = null;
            inputStream = null;
            inputStream2 = null;
            inputStream = null;
            HttpURLConnection httpURLConnection3 = null;
            inputStream = null;
            inputStream = null;
            inputStream = null;
            InputStream inputStream3 = null;
            int i3 = 0;
            try {
                try {
                    URL url = new URL(str);
                    url.toURI();
                    httpURLConnection2 = (HttpURLConnection) url.openConnection();
                    try {
                        httpURLConnection2.setRequestMethod("GET");
                        httpURLConnection2.setConnectTimeout(5000);
                        httpURLConnection2.setReadTimeout(5000);
                        httpURLConnection2.connect();
                        int responseCode = httpURLConnection2.getResponseCode();
                        if (responseCode < 200 || responseCode >= 400) {
                            responseCode = 1011;
                        } else {
                            inputStream3 = httpURLConnection2.getInputStream();
                            result.body = getBytes(inputStream3);
                        }
                        if (responseCode != 200) {
                            Logger.i(DownloadManager.TAG, " RESPONSE CODE: " + responseCode + " URL: " + str + " ATTEMPT: " + i);
                        }
                        if (inputStream3 != null) {
                            try {
                                inputStream3.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        result.url = str;
                        result.responseCode = responseCode;
                    } catch (FileNotFoundException unused) {
                        i2 = 1018;
                        if (inputStream3 != null) {
                            try {
                                inputStream3.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        result.url = str;
                        result.responseCode = i2;
                    } catch (Error e3) {
                        e = e3;
                        inputStream = inputStream3;
                        httpURLConnection3 = httpURLConnection2;
                        try {
                            if (!TextUtils.isEmpty(e.getMessage())) {
                                Logger.i(DownloadManager.TAG, e.getMessage());
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            if (httpURLConnection3 != null) {
                                httpURLConnection3.disconnect();
                            }
                            result.url = str;
                            result.responseCode = 1019;
                        } catch (Throwable th) {
                            th = th;
                            httpURLConnection = httpURLConnection3;
                            inputStream2 = inputStream;
                            i3 = 1019;
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            result.url = str;
                            result.responseCode = i3;
                            throw th;
                        }
                    } catch (MalformedURLException unused2) {
                        i2 = 1004;
                        if (inputStream3 != null) {
                            try {
                                inputStream3.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        result.url = str;
                        result.responseCode = i2;
                    } catch (SocketTimeoutException unused3) {
                        i2 = 1008;
                        if (inputStream3 != null) {
                            try {
                                inputStream3.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        result.url = str;
                        result.responseCode = i2;
                    } catch (URISyntaxException unused4) {
                        i2 = 1010;
                        if (inputStream3 != null) {
                            try {
                                inputStream3.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        result.url = str;
                        result.responseCode = i2;
                    } catch (Exception e9) {
                        e = e9;
                        if (!TextUtils.isEmpty(e.getMessage())) {
                            Logger.i(DownloadManager.TAG, e.getMessage());
                        }
                        i2 = 1009;
                        if (inputStream3 != null) {
                            try {
                                inputStream3.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        result.url = str;
                        result.responseCode = i2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    result.url = str;
                    result.responseCode = i3;
                    throw th;
                }
            } catch (FileNotFoundException unused5) {
                httpURLConnection2 = null;
            } catch (Error e11) {
                e = e11;
                inputStream = null;
            } catch (MalformedURLException unused6) {
                httpURLConnection2 = null;
            } catch (SocketTimeoutException unused7) {
                httpURLConnection2 = null;
            } catch (URISyntaxException unused8) {
                httpURLConnection2 = null;
            } catch (Exception e12) {
                e = e12;
                httpURLConnection2 = null;
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection = null;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                result.url = str;
                result.responseCode = i3;
                throw th;
            }
            return result;
        }
    }

    static class Result {
        byte[] body;
        int responseCode;
        public String url;

        Result() {
        }
    }
}
