package com.unity3d.services.core.cache;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.unity3d.services.core.api.Request;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.request.IWebRequestProgressListener;
import com.unity3d.services.core.request.NetworkIOException;
import com.unity3d.services.core.request.WebRequest;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class CacheThreadHandler extends Handler {
    private WebRequest _currentRequest = null;
    private boolean _canceled = false;
    private boolean _active = false;

    CacheThreadHandler() {
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws Throwable {
        HashMap<String, List<String>> map;
        Bundle data = message.getData();
        String string = data.getString("source");
        data.remove("source");
        String string2 = data.getString("target");
        data.remove("target");
        int i = data.getInt("connectTimeout");
        data.remove("connectTimeout");
        int i2 = data.getInt("readTimeout");
        data.remove("readTimeout");
        int i3 = data.getInt("progressInterval");
        data.remove("progressInterval");
        boolean z = data.getBoolean("append", false);
        data.remove("append");
        if (data.size() > 0) {
            DeviceLog.debug("There are headers left in data, reading them");
            HashMap<String, List<String>> map2 = new HashMap<>();
            for (String str : data.keySet()) {
                map2.put(str, Arrays.asList(data.getStringArray(str)));
            }
            map = map2;
        } else {
            map = null;
        }
        File file = new File(string2);
        if ((z && !file.exists()) || (!z && file.exists())) {
            this._active = false;
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.CACHE, CacheEvent.DOWNLOAD_ERROR, CacheError.FILE_STATE_WRONG, string, string2, Boolean.valueOf(z), Boolean.valueOf(file.exists()));
        } else {
            if (message.what != 1) {
                return;
            }
            downloadFile(string, string2, i, i2, i3, map, z);
        }
    }

    public void setCancelStatus(boolean z) {
        WebRequest webRequest;
        this._canceled = z;
        if (!z || (webRequest = this._currentRequest) == null) {
            return;
        }
        this._active = false;
        webRequest.cancel();
    }

    public boolean isActive() {
        return this._active;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0382 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [com.unity3d.services.core.request.WebRequest] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r1v69 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r1v73 */
    /* JADX WARN: Type inference failed for: r1v74 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v76 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v79 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference failed for: r1v86 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v68 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v81 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v42, types: [long] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r6v57 */
    /* JADX WARN: Type inference failed for: r6v58 */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v61 */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r6v63 */
    /* JADX WARN: Type inference failed for: r6v64 */
    /* JADX WARN: Type inference failed for: r6v65 */
    /* JADX WARN: Type inference failed for: r6v66 */
    /* JADX WARN: Type inference failed for: r6v67 */
    /* JADX WARN: Type inference failed for: r6v68 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    private void downloadFile(String str, String str2, int i, int i2, final int i3, HashMap<String, List<String>> map, boolean z) throws Throwable {
        ?? r4;
        ?? length;
        char c;
        char c2;
        WebRequest webRequest;
        int i4;
        ?? r6;
        WebRequest webRequest2;
        int i5;
        ?? r7;
        WebRequest webRequest3;
        int i6;
        ?? r8;
        WebRequest webRequest4;
        int i7;
        ?? r9;
        WebRequest webRequest5;
        int i8;
        ?? r10;
        WebRequest webRequest6;
        int i9;
        ?? r11;
        Throwable th;
        ?? r12;
        int i10;
        ?? r1;
        FileOutputStream fileOutputStream;
        Object obj;
        char c3;
        boolean z2;
        WebRequest webRequest7;
        int i11;
        boolean z3;
        WebRequest webRequest8;
        int i12;
        boolean z4;
        WebRequest webRequest9;
        int i13;
        boolean z5;
        WebRequest webRequest10;
        int i14;
        boolean z6;
        WebRequest webRequest11;
        int i15;
        boolean z7;
        WebRequest webRequest12;
        int i16;
        boolean z8;
        ?? r2 = z;
        if (this._canceled || str == null || str2 == null) {
            return;
        }
        final File file = new File(str2);
        if (r2 != 0) {
            ?? sb = new StringBuilder();
            sb.append("Unity Ads cache: resuming download ");
            sb.append(str);
            sb.append(" to ");
            sb.append(str2);
            sb.append(" at ");
            length = file.length();
            sb.append(length);
            sb.append(" bytes");
            DeviceLog.debug(sb.toString());
            r4 = "Unity Ads cache: resuming download ";
        } else {
            DeviceLog.debug("Unity Ads cache: start downloading " + str + " to " + str2);
            r4 = "Unity Ads cache: start downloading ";
        }
        if (!Device.isActiveNetworkConnected()) {
            DeviceLog.debug("Unity Ads cache: download cancelled, no internet connection available");
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.CACHE, CacheEvent.DOWNLOAD_ERROR, CacheError.NO_INTERNET, str);
            return;
        }
        this._active = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                FileOutputStream fileOutputStream3 = new FileOutputStream(file, (boolean) r2);
                try {
                    WebRequest webRequest13 = getWebRequest(str, i, i2, map);
                    this._currentRequest = webRequest13;
                    webRequest13.setProgressListener(new IWebRequestProgressListener() { // from class: com.unity3d.services.core.cache.CacheThreadHandler.1
                        private long lastProgressEventTime = System.currentTimeMillis();

                        @Override // com.unity3d.services.core.request.IWebRequestProgressListener
                        public void onRequestStart(String str3, long j, int i17, Map<String, List<String>> map2) {
                            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.CACHE, CacheEvent.DOWNLOAD_STARTED, str3, Long.valueOf(file.length()), Long.valueOf(j + file.length()), Integer.valueOf(i17), Request.getResponseHeadersMap(map2));
                        }

                        @Override // com.unity3d.services.core.request.IWebRequestProgressListener
                        public void onRequestProgress(String str3, long j, long j2) {
                            if (i3 <= 0 || System.currentTimeMillis() - this.lastProgressEventTime <= i3) {
                                return;
                            }
                            this.lastProgressEventTime = System.currentTimeMillis();
                            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.CACHE, CacheEvent.DOWNLOAD_PROGRESS, str3, Long.valueOf(j), Long.valueOf(j2));
                        }
                    });
                    long jMakeStreamRequest = this._currentRequest.makeStreamRequest(fileOutputStream3);
                    this._active = false;
                    fileOutputStream = fileOutputStream3;
                    c = 1;
                    c2 = 2;
                    try {
                        postProcessDownload(jElapsedRealtime, str, file, jMakeStreamRequest, this._currentRequest.getContentLength(), this._currentRequest.isCanceled(), this._currentRequest.getResponseCode(), this._currentRequest.getResponseHeaders());
                        this._currentRequest = null;
                        try {
                            fileOutputStream.close();
                        } catch (Exception e) {
                            DeviceLog.exception("Error closing stream", e);
                            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.CACHE, CacheEvent.DOWNLOAD_ERROR, CacheError.FILE_IO_ERROR, str, e.getMessage());
                        }
                    } catch (NetworkIOException e2) {
                        e = e2;
                        webRequest12 = null;
                        i16 = 3;
                        z8 = false;
                        fileOutputStream2 = fileOutputStream;
                        webRequest6 = webRequest12;
                        i9 = i16;
                        r11 = z8;
                        DeviceLog.exception("Network error", e);
                        this._active = r11;
                        WebViewApp currentApp = WebViewApp.getCurrentApp();
                        WebViewEventCategory webViewEventCategory = WebViewEventCategory.CACHE;
                        CacheEvent cacheEvent = CacheEvent.DOWNLOAD_ERROR;
                        Object[] objArr = new Object[i9];
                        objArr[r11] = CacheError.NETWORK_ERROR;
                        objArr[c] = str;
                        objArr[c2] = e.getMessage();
                        currentApp.sendEvent(webViewEventCategory, cacheEvent, objArr);
                        this._currentRequest = webRequest6;
                        r2 = webRequest6;
                        r4 = i9;
                        length = r11;
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                                r2 = webRequest6;
                                r4 = i9;
                                length = r11;
                            } catch (Exception e3) {
                                DeviceLog.exception("Error closing stream", e3);
                                WebViewApp currentApp2 = WebViewApp.getCurrentApp();
                                WebViewEventCategory webViewEventCategory2 = WebViewEventCategory.CACHE;
                                CacheEvent cacheEvent2 = CacheEvent.DOWNLOAD_ERROR;
                                Object[] objArr2 = new Object[i9];
                                objArr2[r11] = CacheError.FILE_IO_ERROR;
                                objArr2[c] = str;
                                String message = e3.getMessage();
                                objArr2[c2] = message;
                                currentApp2.sendEvent(webViewEventCategory2, cacheEvent2, objArr2);
                                r2 = message;
                                r4 = objArr2;
                                length = r11;
                            }
                        }
                    } catch (FileNotFoundException e4) {
                        e = e4;
                        webRequest11 = null;
                        i15 = 3;
                        z7 = false;
                        fileOutputStream2 = fileOutputStream;
                        webRequest5 = webRequest11;
                        i8 = i15;
                        r10 = z7;
                        DeviceLog.exception("Couldn't create target file", e);
                        this._active = r10;
                        WebViewApp currentApp3 = WebViewApp.getCurrentApp();
                        WebViewEventCategory webViewEventCategory3 = WebViewEventCategory.CACHE;
                        CacheEvent cacheEvent3 = CacheEvent.DOWNLOAD_ERROR;
                        Object[] objArr3 = new Object[i8];
                        objArr3[r10] = CacheError.FILE_IO_ERROR;
                        objArr3[c] = str;
                        objArr3[c2] = e.getMessage();
                        currentApp3.sendEvent(webViewEventCategory3, cacheEvent3, objArr3);
                        this._currentRequest = webRequest5;
                        r2 = webRequest5;
                        r4 = i8;
                        length = r10;
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                                r2 = webRequest5;
                                r4 = i8;
                                length = r10;
                            } catch (Exception e5) {
                                DeviceLog.exception("Error closing stream", e5);
                                WebViewApp currentApp4 = WebViewApp.getCurrentApp();
                                WebViewEventCategory webViewEventCategory4 = WebViewEventCategory.CACHE;
                                CacheEvent cacheEvent4 = CacheEvent.DOWNLOAD_ERROR;
                                Object[] objArr4 = new Object[i8];
                                objArr4[r10] = CacheError.FILE_IO_ERROR;
                                objArr4[c] = str;
                                String message2 = e5.getMessage();
                                objArr4[c2] = message2;
                                currentApp4.sendEvent(webViewEventCategory4, cacheEvent4, objArr4);
                                r2 = message2;
                                r4 = objArr4;
                                length = r10;
                            }
                        }
                    } catch (MalformedURLException e6) {
                        e = e6;
                        webRequest9 = null;
                        i13 = 3;
                        z5 = false;
                        fileOutputStream2 = fileOutputStream;
                        webRequest3 = webRequest9;
                        i6 = i13;
                        r8 = z5;
                        DeviceLog.exception("Malformed URL", e);
                        this._active = r8;
                        WebViewApp currentApp5 = WebViewApp.getCurrentApp();
                        WebViewEventCategory webViewEventCategory5 = WebViewEventCategory.CACHE;
                        CacheEvent cacheEvent5 = CacheEvent.DOWNLOAD_ERROR;
                        Object[] objArr5 = new Object[i6];
                        objArr5[r8] = CacheError.MALFORMED_URL;
                        objArr5[c] = str;
                        objArr5[c2] = e.getMessage();
                        currentApp5.sendEvent(webViewEventCategory5, cacheEvent5, objArr5);
                        this._currentRequest = webRequest3;
                        r2 = webRequest3;
                        r4 = i6;
                        length = r8;
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                                r2 = webRequest3;
                                r4 = i6;
                                length = r8;
                            } catch (Exception e7) {
                                DeviceLog.exception("Error closing stream", e7);
                                WebViewApp currentApp6 = WebViewApp.getCurrentApp();
                                WebViewEventCategory webViewEventCategory6 = WebViewEventCategory.CACHE;
                                CacheEvent cacheEvent6 = CacheEvent.DOWNLOAD_ERROR;
                                Object[] objArr6 = new Object[i6];
                                objArr6[r8] = CacheError.FILE_IO_ERROR;
                                objArr6[c] = str;
                                String message3 = e7.getMessage();
                                objArr6[c2] = message3;
                                currentApp6.sendEvent(webViewEventCategory6, cacheEvent6, objArr6);
                                r2 = message3;
                                r4 = objArr6;
                                length = r8;
                            }
                        }
                    } catch (IOException e8) {
                        e = e8;
                        webRequest8 = null;
                        i12 = 3;
                        z4 = false;
                        fileOutputStream2 = fileOutputStream;
                        webRequest2 = webRequest8;
                        i5 = i12;
                        r7 = z4;
                        DeviceLog.exception("Couldn't request stream", e);
                        this._active = r7;
                        WebViewApp currentApp7 = WebViewApp.getCurrentApp();
                        WebViewEventCategory webViewEventCategory7 = WebViewEventCategory.CACHE;
                        CacheEvent cacheEvent7 = CacheEvent.DOWNLOAD_ERROR;
                        Object[] objArr7 = new Object[i5];
                        objArr7[r7] = CacheError.FILE_IO_ERROR;
                        objArr7[c] = str;
                        objArr7[c2] = e.getMessage();
                        currentApp7.sendEvent(webViewEventCategory7, cacheEvent7, objArr7);
                        this._currentRequest = webRequest2;
                        r2 = webRequest2;
                        r4 = i5;
                        length = r7;
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                                r2 = webRequest2;
                                r4 = i5;
                                length = r7;
                            } catch (Exception e9) {
                                DeviceLog.exception("Error closing stream", e9);
                                WebViewApp currentApp8 = WebViewApp.getCurrentApp();
                                WebViewEventCategory webViewEventCategory8 = WebViewEventCategory.CACHE;
                                CacheEvent cacheEvent8 = CacheEvent.DOWNLOAD_ERROR;
                                Object[] objArr8 = new Object[i5];
                                objArr8[r7] = CacheError.FILE_IO_ERROR;
                                objArr8[c] = str;
                                String message4 = e9.getMessage();
                                objArr8[c2] = message4;
                                currentApp8.sendEvent(webViewEventCategory8, cacheEvent8, objArr8);
                                r2 = message4;
                                r4 = objArr8;
                                length = r7;
                            }
                        }
                    } catch (IllegalStateException e10) {
                        e = e10;
                        webRequest10 = null;
                        i14 = 3;
                        z6 = false;
                        fileOutputStream2 = fileOutputStream;
                        webRequest4 = webRequest10;
                        i7 = i14;
                        r9 = z6;
                        DeviceLog.exception("Illegal state", e);
                        this._active = r9;
                        WebViewApp currentApp9 = WebViewApp.getCurrentApp();
                        WebViewEventCategory webViewEventCategory9 = WebViewEventCategory.CACHE;
                        CacheEvent cacheEvent9 = CacheEvent.DOWNLOAD_ERROR;
                        Object[] objArr9 = new Object[i7];
                        objArr9[r9] = CacheError.ILLEGAL_STATE;
                        objArr9[c] = str;
                        objArr9[c2] = e.getMessage();
                        currentApp9.sendEvent(webViewEventCategory9, cacheEvent9, objArr9);
                        this._currentRequest = webRequest4;
                        r2 = webRequest4;
                        r4 = i7;
                        length = r9;
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                                r2 = webRequest4;
                                r4 = i7;
                                length = r9;
                            } catch (Exception e11) {
                                DeviceLog.exception("Error closing stream", e11);
                                WebViewApp currentApp10 = WebViewApp.getCurrentApp();
                                WebViewEventCategory webViewEventCategory10 = WebViewEventCategory.CACHE;
                                CacheEvent cacheEvent10 = CacheEvent.DOWNLOAD_ERROR;
                                Object[] objArr10 = new Object[i7];
                                objArr10[r9] = CacheError.FILE_IO_ERROR;
                                objArr10[c] = str;
                                String message5 = e11.getMessage();
                                objArr10[c2] = message5;
                                currentApp10.sendEvent(webViewEventCategory10, cacheEvent10, objArr10);
                                r2 = message5;
                                r4 = objArr10;
                                length = r9;
                            }
                        }
                    } catch (Exception e12) {
                        e = e12;
                        webRequest7 = null;
                        i11 = 3;
                        z3 = false;
                        fileOutputStream2 = fileOutputStream;
                        webRequest = webRequest7;
                        i4 = i11;
                        r6 = z3;
                        DeviceLog.exception("Unknown error", e);
                        this._active = r6;
                        WebViewApp currentApp11 = WebViewApp.getCurrentApp();
                        WebViewEventCategory webViewEventCategory11 = WebViewEventCategory.CACHE;
                        CacheEvent cacheEvent11 = CacheEvent.DOWNLOAD_ERROR;
                        Object[] objArr11 = new Object[i4];
                        objArr11[r6] = CacheError.UNKNOWN_ERROR;
                        objArr11[c] = str;
                        objArr11[c2] = e.getMessage();
                        currentApp11.sendEvent(webViewEventCategory11, cacheEvent11, objArr11);
                        this._currentRequest = webRequest;
                        r2 = webRequest;
                        r4 = i4;
                        length = r6;
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                                r2 = webRequest;
                                r4 = i4;
                                length = r6;
                            } catch (Exception e13) {
                                DeviceLog.exception("Error closing stream", e13);
                                WebViewApp currentApp12 = WebViewApp.getCurrentApp();
                                WebViewEventCategory webViewEventCategory12 = WebViewEventCategory.CACHE;
                                CacheEvent cacheEvent12 = CacheEvent.DOWNLOAD_ERROR;
                                Object[] objArr12 = new Object[i4];
                                objArr12[r6] = CacheError.FILE_IO_ERROR;
                                objArr12[c] = str;
                                String message6 = e13.getMessage();
                                objArr12[c2] = message6;
                                currentApp12.sendEvent(webViewEventCategory12, cacheEvent12, objArr12);
                                r2 = message6;
                                r4 = objArr12;
                                length = r6;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj = null;
                        c3 = 3;
                        z2 = false;
                        th = th;
                        fileOutputStream2 = fileOutputStream;
                        r1 = obj;
                        i10 = c3;
                        r12 = z2;
                        this._currentRequest = r1;
                        if (fileOutputStream2 == null) {
                            throw th;
                        }
                        try {
                            fileOutputStream2.close();
                            throw th;
                        } catch (Exception e14) {
                            DeviceLog.exception("Error closing stream", e14);
                            WebViewApp currentApp13 = WebViewApp.getCurrentApp();
                            WebViewEventCategory webViewEventCategory13 = WebViewEventCategory.CACHE;
                            CacheEvent cacheEvent13 = CacheEvent.DOWNLOAD_ERROR;
                            Object[] objArr13 = new Object[i10];
                            objArr13[r12] = CacheError.FILE_IO_ERROR;
                            objArr13[c] = str;
                            objArr13[c2] = e14.getMessage();
                            currentApp13.sendEvent(webViewEventCategory13, cacheEvent13, objArr13);
                            throw th;
                        }
                    }
                } catch (NetworkIOException e15) {
                    e = e15;
                    fileOutputStream = fileOutputStream3;
                    webRequest12 = null;
                    i16 = 3;
                    z8 = false;
                    c = 1;
                    c2 = 2;
                } catch (FileNotFoundException e16) {
                    e = e16;
                    fileOutputStream = fileOutputStream3;
                    webRequest11 = null;
                    i15 = 3;
                    z7 = false;
                    c = 1;
                    c2 = 2;
                } catch (IllegalStateException e17) {
                    e = e17;
                    fileOutputStream = fileOutputStream3;
                    webRequest10 = null;
                    i14 = 3;
                    z6 = false;
                    c = 1;
                    c2 = 2;
                } catch (MalformedURLException e18) {
                    e = e18;
                    fileOutputStream = fileOutputStream3;
                    webRequest9 = null;
                    i13 = 3;
                    z5 = false;
                    c = 1;
                    c2 = 2;
                } catch (IOException e19) {
                    e = e19;
                    fileOutputStream = fileOutputStream3;
                    webRequest8 = null;
                    i12 = 3;
                    z4 = false;
                    c = 1;
                    c2 = 2;
                } catch (Exception e20) {
                    e = e20;
                    fileOutputStream = fileOutputStream3;
                    webRequest7 = null;
                    i11 = 3;
                    z3 = false;
                    c = 1;
                    c2 = 2;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = fileOutputStream3;
                    obj = null;
                    c3 = 3;
                    z2 = false;
                    c = 1;
                    c2 = 2;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                r1 = r2;
                i10 = r4;
                r12 = length;
                this._currentRequest = r1;
                if (fileOutputStream2 == null) {
                    throw th;
                }
                fileOutputStream2.close();
                throw th;
            }
        } catch (NetworkIOException e21) {
            e = e21;
            webRequest6 = null;
            i9 = 3;
            r11 = 0;
            c = 1;
            c2 = 2;
        } catch (FileNotFoundException e22) {
            e = e22;
            webRequest5 = null;
            i8 = 3;
            r10 = 0;
            c = 1;
            c2 = 2;
        } catch (IllegalStateException e23) {
            e = e23;
            webRequest4 = null;
            i7 = 3;
            r9 = 0;
            c = 1;
            c2 = 2;
        } catch (MalformedURLException e24) {
            e = e24;
            webRequest3 = null;
            i6 = 3;
            r8 = 0;
            c = 1;
            c2 = 2;
        } catch (IOException e25) {
            e = e25;
            webRequest2 = null;
            i5 = 3;
            r7 = 0;
            c = 1;
            c2 = 2;
        } catch (Exception e26) {
            e = e26;
            webRequest = null;
            i4 = 3;
            r6 = 0;
            c = 1;
            c2 = 2;
        } catch (Throwable th5) {
            th = th5;
            r2 = 0;
            r4 = 3;
            length = 0;
            c = 1;
            c2 = 2;
            th = th;
            r1 = r2;
            i10 = r4;
            r12 = length;
            this._currentRequest = r1;
            if (fileOutputStream2 == null) {
                throw th;
            }
            fileOutputStream2.close();
            throw th;
        }
    }

    private void postProcessDownload(long j, String str, File file, long j2, long j3, boolean z, int i, Map<String, List<String>> map) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        if (!file.setReadable(true, false)) {
            DeviceLog.debug("Unity Ads cache: could not set file readable!");
        }
        if (!z) {
            DeviceLog.debug("Unity Ads cache: File " + file.getName() + " of " + j2 + " bytes downloaded in " + jElapsedRealtime + "ms");
            WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.CACHE, CacheEvent.DOWNLOAD_END, str, Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(jElapsedRealtime), Integer.valueOf(i), Request.getResponseHeadersMap(map));
            return;
        }
        DeviceLog.debug("Unity Ads cache: downloading of " + str + " stopped");
        WebViewApp.getCurrentApp().sendEvent(WebViewEventCategory.CACHE, CacheEvent.DOWNLOAD_STOPPED, str, Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(jElapsedRealtime), Integer.valueOf(i), Request.getResponseHeadersMap(map));
    }

    private WebRequest getWebRequest(String str, int i, int i2, HashMap<String, List<String>> map) throws MalformedURLException {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        return new WebRequest(str, "GET", map2, i, i2);
    }
}
