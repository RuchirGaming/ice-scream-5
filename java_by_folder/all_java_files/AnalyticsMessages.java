package com.sensorsdata.analytics.android.minisdk;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.sensorsdata.analytics.android.minisdk.exceptions.ConnectErrorException;
import com.sensorsdata.analytics.android.minisdk.exceptions.DebugModeException;
import com.sensorsdata.analytics.android.minisdk.exceptions.InvalidDataException;
import com.sensorsdata.analytics.android.minisdk.exceptions.ResponseErrorException;
import com.sensorsdata.analytics.android.minisdk.util.Base64Coder;
import com.sensorsdata.analytics.android.minisdk.util.JSONUtils;
import com.sensorsdata.analytics.android.minisdk.util.SensorsDataUtils;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class AnalyticsMessages {
    private static final int FLUSH_QUEUE = 3;
    private static final String TAG = "SA.AnalyticsMessages";
    private static final Map<Context, AnalyticsMessages> sInstances = new HashMap();
    private final Context mContext;
    private final DbAdapter mDbAdapter;
    private final Worker mWorker = new Worker();

    private class Worker {
        private Handler mHandler;
        private final Object mHandlerLock = new Object();

        private class AnalyticsMessageHandler extends Handler {
            public AnalyticsMessageHandler(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) throws Throwable {
                try {
                    if (message.what == 3) {
                        AnalyticsMessages.this.sendData();
                    } else {
                        SALog.i(AnalyticsMessages.TAG, "Unexpected message received by SensorsData worker: " + message);
                    }
                } catch (RuntimeException e) {
                    SALog.i(AnalyticsMessages.TAG, "Worker threw an unhandled exception", e);
                }
            }
        }

        public Worker() {
            HandlerThread handlerThread = new HandlerThread("com.sensorsdata.analytics.android.sdk.AnalyticsMessages.Worker", 1);
            handlerThread.start();
            this.mHandler = new AnalyticsMessageHandler(handlerThread.getLooper());
        }

        public void runMessage(Message message) {
            synchronized (this.mHandlerLock) {
                if (this.mHandler == null) {
                    SALog.i(AnalyticsMessages.TAG, "Dead worker dropping a message: " + message.what);
                } else {
                    this.mHandler.sendMessage(message);
                }
            }
        }

        public void runMessageOnce(Message message, long j) {
            synchronized (this.mHandlerLock) {
                if (this.mHandler == null) {
                    SALog.i(AnalyticsMessages.TAG, "Dead worker dropping a message: " + message.what);
                } else if (!this.mHandler.hasMessages(message.what)) {
                    this.mHandler.sendMessageDelayed(message, j);
                }
            }
        }
    }

    AnalyticsMessages(Context context, String str) {
        this.mContext = context;
        this.mDbAdapter = new DbAdapter(context, str);
    }

    private String encodeData(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.getBytes().length);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes());
        gZIPOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return new String(Base64Coder.encode(byteArray));
    }

    public static AnalyticsMessages getInstance(Context context, String str) {
        AnalyticsMessages analyticsMessages;
        synchronized (sInstances) {
            Context applicationContext = context.getApplicationContext();
            if (sInstances.containsKey(applicationContext)) {
                analyticsMessages = sInstances.get(applicationContext);
            } else {
                analyticsMessages = new AnalyticsMessages(applicationContext, str);
                sInstances.put(applicationContext, analyticsMessages);
            }
        }
        return analyticsMessages;
    }

    public static byte[] slurp(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr, 0, 8192);
            if (i == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public void enqueueEventMessage(String str, JSONObject jSONObject) {
        try {
            synchronized (this.mDbAdapter) {
                int iAddJSON = this.mDbAdapter.addJSON(jSONObject, DbAdapter.Table.EVENTS);
                if (iAddJSON < 0) {
                    String str2 = "Failed to enqueue the event: " + jSONObject;
                    if (Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode()) {
                        throw new DebugModeException(str2);
                    }
                    SALog.i(TAG, str2);
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 3;
                if (Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode() || iAddJSON == -2 || str.equals("track_signup") || iAddJSON > Yodo1SensorsDataAPI.sharedInstance(this.mContext).getFlushBulkSize()) {
                    this.mWorker.runMessage(messageObtain);
                } else {
                    this.mWorker.runMessageOnce(messageObtain, Yodo1SensorsDataAPI.sharedInstance(this.mContext).getFlushInterval());
                }
            }
        } catch (Exception e) {
            SALog.i(TAG, "enqueueEventMessage error:" + e);
        }
    }

    public void flush() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        this.mWorker.runMessage(messageObtain);
    }

    /* JADX WARN: Code duplicated, block: B:178:0x02ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:199:0x0307 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:221:0x0371 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:245:0x03dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:270:0x0421 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:275:0x0432  */
    /* JADX WARN: Code duplicated, block: B:289:0x0466  */
    /* JADX WARN: Code duplicated, block: B:295:0x03f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x03ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x03fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x03a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x039f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x0335 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x03ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x0343 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x033c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0451 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x02d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x02cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x045f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x02d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x0458 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x0409 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x0409 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x0403 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x0403 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x0404 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x0404 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:? A[SYNTHETIC] */
    public void sendData() throws Throwable {
        String[] strArrGenerateDataString;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        BufferedOutputStream bufferedOutputStream;
        OutputStream outputStream2;
        InputStream errorStream;
        InputStream inputStream;
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        try {
            if (TextUtils.isEmpty(Yodo1SensorsDataAPI.sharedInstance(this.mContext).getServerUrl()) || !SensorsDataUtils.isNetworkAvailable(this.mContext) || !Yodo1SensorsDataAPI.sharedInstance(this.mContext).isShouldFlush(SensorsDataUtils.networkType(this.mContext))) {
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int iCleanupEvents = 100;
        while (iCleanupEvents > 0) {
            synchronized (this.mDbAdapter) {
                strArrGenerateDataString = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode() ? this.mDbAdapter.generateDataString(DbAdapter.Table.EVENTS, 1) : this.mDbAdapter.generateDataString(DbAdapter.Table.EVENTS, 50);
            }
            if (strArrGenerateDataString == null) {
                return;
            }
            String str6 = strArrGenerateDataString[0];
            String str7 = strArrGenerateDataString[1];
            try {
                try {
                    String strEncodeData = encodeData(str7);
                    try {
                        httpURLConnection = (HttpURLConnection) new URL(Yodo1SensorsDataAPI.sharedInstance(this.mContext).getServerUrl()).openConnection();
                        try {
                            try {
                                String userAgent = SensorsDataUtils.getUserAgent(this.mContext);
                                if (TextUtils.isEmpty(userAgent)) {
                                    userAgent = "SensorsAnalytics Android SDK";
                                }
                                httpURLConnection.addRequestProperty("User-Agent", userAgent);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            try {
                                if (Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode() && !Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugWriteData()) {
                                    httpURLConnection.addRequestProperty("Dry-Run", "true");
                                }
                                Uri.Builder builder = new Uri.Builder();
                                builder.appendQueryParameter("data_list", strEncodeData);
                                builder.appendQueryParameter("gzip", "1");
                                if (!TextUtils.isEmpty(strEncodeData)) {
                                    builder.appendQueryParameter("crc", String.valueOf(strEncodeData.hashCode()));
                                }
                                String encodedQuery = builder.build().getEncodedQuery();
                                httpURLConnection.setFixedLengthStreamingMode(encodedQuery.getBytes().length);
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.setRequestMethod("POST");
                                outputStream = httpURLConnection.getOutputStream();
                                try {
                                    try {
                                        bufferedOutputStream = new BufferedOutputStream(outputStream);
                                        try {
                                            bufferedOutputStream.write(encodedQuery.getBytes(C.UTF8_NAME));
                                            bufferedOutputStream.flush();
                                            bufferedOutputStream.close();
                                            try {
                                                outputStream.close();
                                                try {
                                                    int responseCode = httpURLConnection.getResponseCode();
                                                    try {
                                                        errorStream = httpURLConnection.getInputStream();
                                                    } catch (FileNotFoundException unused) {
                                                        errorStream = httpURLConnection.getErrorStream();
                                                    }
                                                    try {
                                                        byte[] bArrSlurp = slurp(errorStream);
                                                        errorStream.close();
                                                        String str8 = new String(bArrSlurp, C.UTF8_NAME);
                                                        if (responseCode == 200) {
                                                            str5 = String.format("valid message: \n%s", JSONUtils.formatJson(str7));
                                                        } else {
                                                            SALog.i(TAG, String.format("invalid message: \n%s", JSONUtils.formatJson(str7)));
                                                            SALog.i(TAG, String.format(Locale.CHINA, "ret_code: %d", Integer.valueOf(responseCode)));
                                                            str5 = String.format(Locale.CHINA, "ret_content: %s", str8);
                                                        }
                                                        SALog.i(TAG, str5);
                                                        if (responseCode < 200 || responseCode >= 300) {
                                                            throw new ResponseErrorException(String.format("flush failure with response '%s'", str8));
                                                        }
                                                        boolean zIsDebugMode = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                        if (!TextUtils.isEmpty(null) && (zIsDebugMode || Yodo1SensorsDataAPI.ENABLE_LOG.booleanValue())) {
                                                            SALog.i(TAG, (String) null);
                                                        }
                                                        iCleanupEvents = this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS);
                                                        SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(iCleanupEvents)));
                                                        if (httpURLConnection != null) {
                                                            httpURLConnection.disconnect();
                                                        }
                                                    } catch (ConnectErrorException e3) {
                                                        e = e3;
                                                        outputStream2 = null;
                                                        bufferedOutputStream = null;
                                                        str4 = "Connection error: " + e.getMessage();
                                                        boolean zIsDebugMode2 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                        if (!TextUtils.isEmpty(str4)) {
                                                            SALog.i(TAG, str4);
                                                        }
                                                        if (bufferedOutputStream != null) {
                                                            try {
                                                                bufferedOutputStream.close();
                                                            } catch (IOException unused2) {
                                                            }
                                                        }
                                                        if (outputStream2 != null) {
                                                            try {
                                                                outputStream2.close();
                                                            } catch (IOException unused3) {
                                                            }
                                                        }
                                                        if (errorStream != null) {
                                                            try {
                                                                errorStream.close();
                                                            } catch (IOException unused4) {
                                                            }
                                                        }
                                                        if (httpURLConnection != null) {
                                                            iCleanupEvents = 0;
                                                            httpURLConnection.disconnect();
                                                        } else {
                                                            iCleanupEvents = 0;
                                                        }
                                                    } catch (InvalidDataException e4) {
                                                        e = e4;
                                                        outputStream2 = null;
                                                        bufferedOutputStream = null;
                                                        str3 = "Invalid data: " + e.getMessage();
                                                        boolean zIsDebugMode3 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                        if (!TextUtils.isEmpty(str3)) {
                                                            SALog.i(TAG, str3);
                                                        }
                                                        iCleanupEvents = this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS);
                                                        SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(iCleanupEvents)));
                                                        if (bufferedOutputStream != null) {
                                                            try {
                                                                bufferedOutputStream.close();
                                                            } catch (IOException unused5) {
                                                            }
                                                        }
                                                        if (outputStream2 != null) {
                                                            try {
                                                                outputStream2.close();
                                                            } catch (IOException unused6) {
                                                            }
                                                        }
                                                        if (errorStream != null) {
                                                            try {
                                                                errorStream.close();
                                                            } catch (IOException unused7) {
                                                            }
                                                        }
                                                        if (httpURLConnection != null) {
                                                        }
                                                    } catch (ResponseErrorException e5) {
                                                        e = e5;
                                                        outputStream2 = null;
                                                        bufferedOutputStream = null;
                                                        try {
                                                            str2 = "ResponseErrorException: " + e.getMessage();
                                                            boolean zIsDebugMode4 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                            if (!TextUtils.isEmpty(str2)) {
                                                                SALog.i(TAG, str2);
                                                            }
                                                            iCleanupEvents = this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS);
                                                            SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(iCleanupEvents)));
                                                            if (bufferedOutputStream != null) {
                                                                try {
                                                                    bufferedOutputStream.close();
                                                                } catch (IOException unused8) {
                                                                }
                                                            }
                                                            if (outputStream2 != null) {
                                                                try {
                                                                    outputStream2.close();
                                                                } catch (IOException unused9) {
                                                                }
                                                            }
                                                            if (errorStream != null) {
                                                                try {
                                                                    errorStream.close();
                                                                } catch (IOException unused10) {
                                                                }
                                                            }
                                                            if (httpURLConnection != null) {
                                                            }
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            z = true;
                                                            InputStream inputStream2 = errorStream;
                                                            outputStream = outputStream2;
                                                            inputStream = inputStream2;
                                                            boolean zIsDebugMode5 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                            if (!TextUtils.isEmpty(null) && (zIsDebugMode5 || Yodo1SensorsDataAPI.ENABLE_LOG.booleanValue())) {
                                                                SALog.i(TAG, (String) null);
                                                            }
                                                            if (z) {
                                                                SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS))));
                                                            }
                                                            if (bufferedOutputStream != null) {
                                                                try {
                                                                    bufferedOutputStream.close();
                                                                } catch (IOException unused11) {
                                                                }
                                                            }
                                                            if (outputStream != null) {
                                                                try {
                                                                    outputStream.close();
                                                                } catch (IOException unused12) {
                                                                }
                                                            }
                                                            if (inputStream != null) {
                                                                try {
                                                                    inputStream.close();
                                                                } catch (IOException unused13) {
                                                                }
                                                            }
                                                            if (httpURLConnection != null) {
                                                                throw th;
                                                            }
                                                            httpURLConnection.disconnect();
                                                            throw th;
                                                        }
                                                    } catch (IOException e6) {
                                                        e = e6;
                                                        outputStream2 = null;
                                                        bufferedOutputStream = null;
                                                        try {
                                                            throw new ConnectErrorException(e);
                                                        } catch (ConnectErrorException e7) {
                                                            e = e7;
                                                            str4 = "Connection error: " + e.getMessage();
                                                            boolean zIsDebugMode6 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                            if (!TextUtils.isEmpty(str4)) {
                                                                SALog.i(TAG, str4);
                                                            }
                                                            if (bufferedOutputStream != null) {
                                                                bufferedOutputStream.close();
                                                            }
                                                            if (outputStream2 != null) {
                                                                outputStream2.close();
                                                            }
                                                            if (errorStream != null) {
                                                                errorStream.close();
                                                            }
                                                            if (httpURLConnection != null) {
                                                                iCleanupEvents = 0;
                                                                httpURLConnection.disconnect();
                                                            } else {
                                                                iCleanupEvents = 0;
                                                            }
                                                        } catch (InvalidDataException e8) {
                                                            e = e8;
                                                            str3 = "Invalid data: " + e.getMessage();
                                                            boolean zIsDebugMode7 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                            if (!TextUtils.isEmpty(str3)) {
                                                                SALog.i(TAG, str3);
                                                            }
                                                            iCleanupEvents = this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS);
                                                            SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(iCleanupEvents)));
                                                            if (bufferedOutputStream != null) {
                                                                bufferedOutputStream.close();
                                                            }
                                                            if (outputStream2 != null) {
                                                                outputStream2.close();
                                                            }
                                                            if (errorStream != null) {
                                                                errorStream.close();
                                                            }
                                                            if (httpURLConnection != null) {
                                                                httpURLConnection.disconnect();
                                                            }
                                                        } catch (ResponseErrorException e9) {
                                                            e = e9;
                                                            str2 = "ResponseErrorException: " + e.getMessage();
                                                            boolean zIsDebugMode8 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                            if (!TextUtils.isEmpty(str2)) {
                                                                SALog.i(TAG, str2);
                                                            }
                                                            iCleanupEvents = this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS);
                                                            SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(iCleanupEvents)));
                                                            if (bufferedOutputStream != null) {
                                                                bufferedOutputStream.close();
                                                            }
                                                            if (outputStream2 != null) {
                                                                outputStream2.close();
                                                            }
                                                            if (errorStream != null) {
                                                                errorStream.close();
                                                            }
                                                            if (httpURLConnection != null) {
                                                                httpURLConnection.disconnect();
                                                            }
                                                        } catch (Exception e10) {
                                                            e = e10;
                                                            try {
                                                                str = "Exception: " + e.getMessage();
                                                                boolean zIsDebugMode9 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                                if (!TextUtils.isEmpty(str)) {
                                                                    SALog.i(TAG, str);
                                                                }
                                                                if (bufferedOutputStream != null) {
                                                                    try {
                                                                        bufferedOutputStream.close();
                                                                    } catch (IOException unused14) {
                                                                    }
                                                                }
                                                                if (outputStream2 != null) {
                                                                    try {
                                                                        outputStream2.close();
                                                                    } catch (IOException unused15) {
                                                                    }
                                                                }
                                                                if (errorStream != null) {
                                                                    try {
                                                                        errorStream.close();
                                                                    } catch (IOException unused16) {
                                                                    }
                                                                }
                                                                if (httpURLConnection != null) {
                                                                    iCleanupEvents = 0;
                                                                    httpURLConnection.disconnect();
                                                                } else {
                                                                    iCleanupEvents = 0;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                z = false;
                                                                InputStream inputStream3 = errorStream;
                                                                outputStream = outputStream2;
                                                                inputStream = inputStream3;
                                                                boolean zIsDebugMode10 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                                if (!TextUtils.isEmpty(null)) {
                                                                    SALog.i(TAG, (String) null);
                                                                }
                                                                if (z) {
                                                                    SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS))));
                                                                }
                                                                if (bufferedOutputStream != null) {
                                                                    bufferedOutputStream.close();
                                                                }
                                                                if (outputStream != null) {
                                                                    outputStream.close();
                                                                }
                                                                if (inputStream != null) {
                                                                    inputStream.close();
                                                                }
                                                                if (httpURLConnection != null) {
                                                                    throw th;
                                                                }
                                                                httpURLConnection.disconnect();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            InputStream inputStream4 = errorStream;
                                                            outputStream = outputStream2;
                                                            inputStream = inputStream4;
                                                            z = true;
                                                            boolean zIsDebugMode11 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                            if (!TextUtils.isEmpty(null)) {
                                                                SALog.i(TAG, (String) null);
                                                            }
                                                            if (z) {
                                                                SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS))));
                                                            }
                                                            if (bufferedOutputStream != null) {
                                                                bufferedOutputStream.close();
                                                            }
                                                            if (outputStream != null) {
                                                                outputStream.close();
                                                            }
                                                            if (inputStream != null) {
                                                                inputStream.close();
                                                            }
                                                            if (httpURLConnection != null) {
                                                                throw th;
                                                            }
                                                            httpURLConnection.disconnect();
                                                            throw th;
                                                        }
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        outputStream2 = null;
                                                        bufferedOutputStream = null;
                                                        str = "Exception: " + e.getMessage();
                                                        boolean zIsDebugMode12 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                        if (!TextUtils.isEmpty(str)) {
                                                            SALog.i(TAG, str);
                                                        }
                                                        if (bufferedOutputStream != null) {
                                                            bufferedOutputStream.close();
                                                        }
                                                        if (outputStream2 != null) {
                                                            outputStream2.close();
                                                        }
                                                        if (errorStream != null) {
                                                            errorStream.close();
                                                        }
                                                        if (httpURLConnection != null) {
                                                            iCleanupEvents = 0;
                                                            httpURLConnection.disconnect();
                                                        } else {
                                                            iCleanupEvents = 0;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        bufferedOutputStream = null;
                                                        inputStream = errorStream;
                                                        outputStream = null;
                                                        z = true;
                                                        boolean zIsDebugMode13 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                        if (!TextUtils.isEmpty(null)) {
                                                            SALog.i(TAG, (String) null);
                                                        }
                                                        if (z) {
                                                            SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS))));
                                                        }
                                                        if (bufferedOutputStream != null) {
                                                            bufferedOutputStream.close();
                                                        }
                                                        if (outputStream != null) {
                                                            outputStream.close();
                                                        }
                                                        if (inputStream != null) {
                                                            inputStream.close();
                                                        }
                                                        if (httpURLConnection != null) {
                                                            throw th;
                                                        }
                                                        httpURLConnection.disconnect();
                                                        throw th;
                                                    }
                                                } catch (ConnectErrorException e12) {
                                                    e = e12;
                                                    outputStream2 = null;
                                                    errorStream = null;
                                                    bufferedOutputStream = null;
                                                } catch (InvalidDataException e13) {
                                                    e = e13;
                                                    outputStream2 = null;
                                                    errorStream = null;
                                                    bufferedOutputStream = null;
                                                } catch (ResponseErrorException e14) {
                                                    e = e14;
                                                    outputStream2 = null;
                                                    errorStream = null;
                                                    bufferedOutputStream = null;
                                                } catch (IOException e15) {
                                                    e = e15;
                                                    outputStream2 = null;
                                                    errorStream = null;
                                                    bufferedOutputStream = null;
                                                } catch (Exception e16) {
                                                    e = e16;
                                                    outputStream2 = null;
                                                    errorStream = null;
                                                    bufferedOutputStream = null;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    inputStream = null;
                                                    outputStream = null;
                                                    bufferedOutputStream = null;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                inputStream = null;
                                                bufferedOutputStream = null;
                                                z = true;
                                                boolean zIsDebugMode14 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                                if (!TextUtils.isEmpty(null)) {
                                                    SALog.i(TAG, (String) null);
                                                }
                                                if (z) {
                                                    SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS))));
                                                }
                                                if (bufferedOutputStream != null) {
                                                    bufferedOutputStream.close();
                                                }
                                                if (outputStream != null) {
                                                    outputStream.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (httpURLConnection != null) {
                                                    throw th;
                                                }
                                                httpURLConnection.disconnect();
                                                throw th;
                                            }
                                        } catch (ConnectErrorException e17) {
                                            e = e17;
                                            outputStream2 = outputStream;
                                            errorStream = null;
                                        } catch (InvalidDataException e18) {
                                            e = e18;
                                            outputStream2 = outputStream;
                                            errorStream = null;
                                        } catch (ResponseErrorException e19) {
                                            e = e19;
                                            outputStream2 = outputStream;
                                            errorStream = null;
                                        } catch (IOException e20) {
                                            e = e20;
                                            outputStream2 = outputStream;
                                            errorStream = null;
                                        } catch (Exception e21) {
                                            e = e21;
                                            outputStream2 = outputStream;
                                            errorStream = null;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            inputStream = null;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                    }
                                } catch (ConnectErrorException e22) {
                                    e = e22;
                                    bufferedOutputStream = null;
                                    outputStream2 = outputStream;
                                    errorStream = null;
                                    str4 = "Connection error: " + e.getMessage();
                                    boolean zIsDebugMode15 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                    if (!TextUtils.isEmpty(str4) && (zIsDebugMode15 || Yodo1SensorsDataAPI.ENABLE_LOG.booleanValue())) {
                                        SALog.i(TAG, str4);
                                    }
                                    if (bufferedOutputStream != null) {
                                        bufferedOutputStream.close();
                                    }
                                    if (outputStream2 != null) {
                                        outputStream2.close();
                                    }
                                    if (errorStream != null) {
                                        errorStream.close();
                                    }
                                    if (httpURLConnection != null) {
                                        iCleanupEvents = 0;
                                        httpURLConnection.disconnect();
                                    } else {
                                        iCleanupEvents = 0;
                                    }
                                } catch (InvalidDataException e23) {
                                    e = e23;
                                    bufferedOutputStream = null;
                                    outputStream2 = outputStream;
                                    errorStream = null;
                                    str3 = "Invalid data: " + e.getMessage();
                                    boolean zIsDebugMode16 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                    if (!TextUtils.isEmpty(str3) && (zIsDebugMode16 || Yodo1SensorsDataAPI.ENABLE_LOG.booleanValue())) {
                                        SALog.i(TAG, str3);
                                    }
                                    iCleanupEvents = this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS);
                                    SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(iCleanupEvents)));
                                    if (bufferedOutputStream != null) {
                                        bufferedOutputStream.close();
                                    }
                                    if (outputStream2 != null) {
                                        outputStream2.close();
                                    }
                                    if (errorStream != null) {
                                        errorStream.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                } catch (ResponseErrorException e24) {
                                    e = e24;
                                    bufferedOutputStream = null;
                                    outputStream2 = outputStream;
                                    errorStream = null;
                                    str2 = "ResponseErrorException: " + e.getMessage();
                                    boolean zIsDebugMode17 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                    if (!TextUtils.isEmpty(str2) && (zIsDebugMode17 || Yodo1SensorsDataAPI.ENABLE_LOG.booleanValue())) {
                                        SALog.i(TAG, str2);
                                    }
                                    iCleanupEvents = this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS);
                                    SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(iCleanupEvents)));
                                    if (bufferedOutputStream != null) {
                                        bufferedOutputStream.close();
                                    }
                                    if (outputStream2 != null) {
                                        outputStream2.close();
                                    }
                                    if (errorStream != null) {
                                        errorStream.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                } catch (IOException e25) {
                                    e = e25;
                                    bufferedOutputStream = null;
                                    outputStream2 = outputStream;
                                    errorStream = null;
                                    throw new ConnectErrorException(e);
                                } catch (Exception e26) {
                                    e = e26;
                                    bufferedOutputStream = null;
                                    outputStream2 = outputStream;
                                    errorStream = null;
                                    str = "Exception: " + e.getMessage();
                                    boolean zIsDebugMode18 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                                    if (!TextUtils.isEmpty(str) && (zIsDebugMode18 || Yodo1SensorsDataAPI.ENABLE_LOG.booleanValue())) {
                                        SALog.i(TAG, str);
                                    }
                                    if (bufferedOutputStream != null) {
                                        bufferedOutputStream.close();
                                    }
                                    if (outputStream2 != null) {
                                        outputStream2.close();
                                    }
                                    if (errorStream != null) {
                                        errorStream.close();
                                    }
                                    if (httpURLConnection != null) {
                                        iCleanupEvents = 0;
                                        httpURLConnection.disconnect();
                                    } else {
                                        iCleanupEvents = 0;
                                    }
                                }
                            } catch (ConnectErrorException e27) {
                                e = e27;
                                outputStream = null;
                            } catch (InvalidDataException e28) {
                                e = e28;
                                outputStream = null;
                            } catch (ResponseErrorException e29) {
                                e = e29;
                                outputStream = null;
                            } catch (IOException e30) {
                                e = e30;
                                outputStream = null;
                            } catch (Exception e31) {
                                e = e31;
                                outputStream = null;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            outputStream = null;
                            inputStream = null;
                            bufferedOutputStream = null;
                            z = true;
                            boolean zIsDebugMode19 = Yodo1SensorsDataAPI.sharedInstance(this.mContext).isDebugMode();
                            if (!TextUtils.isEmpty(null)) {
                                SALog.i(TAG, (String) null);
                            }
                            if (z) {
                                SALog.i(TAG, String.format(Locale.CHINA, "Events flushed. [left = %d]", Integer.valueOf(this.mDbAdapter.cleanupEvents(str6, DbAdapter.Table.EVENTS))));
                            }
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                            }
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (httpURLConnection != null) {
                                throw th;
                            }
                            httpURLConnection.disconnect();
                            throw th;
                        }
                    } catch (IOException e32) {
                        e = e32;
                        httpURLConnection = null;
                        outputStream = null;
                    }
                } catch (IOException e33) {
                    throw new InvalidDataException(e33);
                }
            } catch (ConnectErrorException e34) {
                e = e34;
                httpURLConnection = null;
                outputStream = null;
            } catch (InvalidDataException e35) {
                e = e35;
                httpURLConnection = null;
                outputStream = null;
            } catch (ResponseErrorException e36) {
                e = e36;
                httpURLConnection = null;
                outputStream = null;
            } catch (Exception e37) {
                e = e37;
                httpURLConnection = null;
                outputStream = null;
            } catch (Throwable th10) {
                th = th10;
                httpURLConnection = null;
                outputStream = null;
            }
        }
    }
}
