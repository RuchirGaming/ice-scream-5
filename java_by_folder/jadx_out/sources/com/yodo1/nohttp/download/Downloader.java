package com.yodo1.nohttp.download;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.yodo1.nohttp.Connection;
import com.yodo1.nohttp.Headers;
import com.yodo1.nohttp.HttpConnection;
import com.yodo1.nohttp.NetworkExecutor;
import com.yodo1.nohttp.error.NetworkError;
import com.yodo1.nohttp.error.StorageReadWriteError;
import com.yodo1.nohttp.tools.HeaderUtils;
import com.yodo1.nohttp.tools.IOUtils;
import com.yodo1.nohttp.tools.NetUtils;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class Downloader {
    private HttpConnection mHttpConnection;

    public Downloader(NetworkExecutor networkExecutor) {
        this.mHttpConnection = new HttpConnection(networkExecutor);
    }

    private Connection getConnectionRetry(DownloadRequest downloadRequest) throws Exception {
        Connection connection = this.mHttpConnection.getConnection(downloadRequest);
        Exception excException = connection.exception();
        if (excException != null) {
            throw excException;
        }
        if (connection.responseHeaders().getResponseCode() != 416) {
            return connection;
        }
        downloadRequest.removeHeader(HttpHeaders.RANGE);
        return this.mHttpConnection.getConnection(downloadRequest);
    }

    private String getRealFileName(DownloadRequest downloadRequest, Headers headers) throws UnsupportedEncodingException {
        String contentDisposition = headers.getContentDisposition();
        String headValue = null;
        if (!TextUtils.isEmpty(contentDisposition)) {
            headValue = HeaderUtils.parseHeadValue(contentDisposition, "filename", null);
            if (!TextUtils.isEmpty(headValue)) {
                try {
                    headValue = URLDecoder.decode(headValue, downloadRequest.getParamsEncoding());
                } catch (UnsupportedEncodingException unused) {
                }
                if (headValue.startsWith("\"") && headValue.endsWith("\"")) {
                    headValue = headValue.substring(1, headValue.length() - 1);
                }
            }
        }
        if (!TextUtils.isEmpty(headValue)) {
            return headValue;
        }
        String strUrl = downloadRequest.url();
        String path = URI.create(strUrl).getPath();
        if (TextUtils.isEmpty(path)) {
            return Integer.toString(strUrl.hashCode());
        }
        String[] strArrSplit = path.split("/");
        return strArrSplit[strArrSplit.length - 1];
    }

    private void validateDevice(String str) throws NetworkError, StorageReadWriteError {
        if (!NetUtils.isNetworkAvailable()) {
            throw new NetworkError("Network is not available, please check network and permission: INTERNET, ACCESS_WIFI_STATE, ACCESS_NETWORK_STATE.");
        }
        if (IOUtils.createFolder(str)) {
            return;
        }
        throw new StorageReadWriteError("SD card isn't available, please check SD card and permission: WRITE_EXTERNAL_STORAGE.\nYou must pay attention to Android6.0 RunTime Permissions: https://github.com/yanzhenjie/AndPermission.\nFailed to create folder: " + str);
    }

    private void validateParam(DownloadRequest downloadRequest, DownloadListener downloadListener) {
        if (downloadRequest == null) {
            throw new IllegalArgumentException("DownloadRequest == null.");
        }
        if (downloadListener == null) {
            throw new IllegalArgumentException("DownloadListener == null.");
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 15961. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public void download(int r43, com.yodo1.nohttp.download.DownloadRequest r44, com.yodo1.nohttp.download.DownloadListener r45) {
        /*
            Method dump skipped, instruction units count: 1596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yodo1.nohttp.download.Downloader.download(int, com.yodo1.nohttp.download.DownloadRequest, com.yodo1.nohttp.download.DownloadListener):void");
    }
}
