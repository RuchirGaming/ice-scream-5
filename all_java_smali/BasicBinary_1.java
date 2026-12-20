package com.yodo1.nohttp;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.yodo1.nohttp.able.Finishable;
import com.yodo1.nohttp.able.Startable;
import com.yodo1.nohttp.tools.IOUtils;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public abstract class BasicBinary implements Binary, Startable, Finishable {
    private String fileName;
    private OnUploadListener mUploadListener;
    private String mimeType;
    private int what;
    private boolean isStarted = false;
    private boolean isCancel = false;
    private boolean isFinish = false;

    private class UploadPoster implements Runnable {
        static final int ON_CANCEL = 1;
        static final int ON_ERROR = 4;
        static final int ON_FINISH = 3;
        static final int ON_PROGRESS = 2;
        static final int ON_START = 0;
        private int command;
        private Exception exception;
        private final OnUploadListener mOnUploadListener;
        private int progress;
        private final int what;

        public UploadPoster(int i, OnUploadListener onUploadListener) {
            this.what = i;
            this.mOnUploadListener = onUploadListener;
        }

        public void cancel() {
            this.command = 1;
        }

        public void error(Exception exc) {
            this.command = 4;
            this.exception = exc;
        }

        public void finish() {
            this.command = 3;
        }

        public void progress(int i) {
            this.command = 2;
            this.progress = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            OnUploadListener onUploadListener = this.mOnUploadListener;
            if (onUploadListener != null) {
                int i = this.command;
                if (i == 0) {
                    onUploadListener.onStart(this.what);
                    return;
                }
                if (i == 3) {
                    onUploadListener.onFinish(this.what);
                    return;
                }
                if (i == 2) {
                    onUploadListener.onProgress(this.what, this.progress);
                } else if (i == 1) {
                    onUploadListener.onCancel(this.what);
                } else if (i == 4) {
                    onUploadListener.onError(this.what, this.exception);
                }
            }
        }

        public void start() {
            this.command = 0;
        }
    }

    public BasicBinary(String str, String str2) {
        this.fileName = str;
        this.mimeType = str2;
    }

    @Override // com.yodo1.nohttp.able.Cancelable
    public void cancel() {
        if (this.isCancel) {
            return;
        }
        this.isCancel = true;
        postCancel();
    }

    @Override // com.yodo1.nohttp.able.Finishable
    @Deprecated
    public void finish() {
        this.isFinish = true;
    }

    public abstract long getBinaryLength();

    @Override // com.yodo1.nohttp.Binary
    public String getFileName() {
        if (TextUtils.isEmpty(this.fileName)) {
            this.fileName = Long.toString(System.currentTimeMillis());
        }
        return this.fileName;
    }

    protected abstract InputStream getInputStream();

    @Override // com.yodo1.nohttp.Binary
    public final long getLength() {
        if (isCancelled()) {
            return 0L;
        }
        return getBinaryLength();
    }

    @Override // com.yodo1.nohttp.Binary
    public String getMimeType() {
        String fileName = getFileName();
        if (TextUtils.isEmpty(this.mimeType) && !TextUtils.isEmpty(fileName)) {
            this.mimeType = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(fileName));
        }
        if (TextUtils.isEmpty(this.mimeType)) {
            this.mimeType = Headers.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM;
        }
        return this.mimeType;
    }

    @Override // com.yodo1.nohttp.able.Cancelable
    @Deprecated
    public boolean isCanceled() {
        return isCancelled();
    }

    @Override // com.yodo1.nohttp.able.Cancelable
    public boolean isCancelled() {
        return this.isCancel;
    }

    @Override // com.yodo1.nohttp.able.Finishable
    @Deprecated
    public boolean isFinished() {
        return this.isFinish;
    }

    @Override // com.yodo1.nohttp.able.Startable
    @Deprecated
    public boolean isStarted() {
        return this.isStarted;
    }

    @Override // com.yodo1.nohttp.Binary
    public void onWriteBinary(OutputStream outputStream) {
        int i;
        if (!isCancelled()) {
            BufferedInputStream bufferedInputStream = null;
            try {
                try {
                    InputStream inputStream = getInputStream();
                    if (inputStream == null) {
                        IOUtils.closeQuietly(inputStream);
                        postFinish();
                        return;
                    }
                    bufferedInputStream = IOUtils.toBufferedInputStream(inputStream);
                    start();
                    postStart();
                    long length = getLength();
                    byte[] bArr = new byte[4096];
                    long j = 0;
                    int i2 = 0;
                    while (!isCancelled() && (i = bufferedInputStream.read(bArr)) != -1) {
                        outputStream.write(bArr, 0, i);
                        if (length != 0 && this.mUploadListener != null) {
                            j += (long) i;
                            int i3 = (int) ((100 * j) / length);
                            if (i3 % 3 == 0 || i3 % 5 == 0 || i3 % 7 == 0) {
                                if (i2 != i3) {
                                    postProgress(i3);
                                    i2 = i3;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    Logger.e((Throwable) e);
                    postError(e);
                }
                IOUtils.closeQuietly(bufferedInputStream);
                postFinish();
            } catch (Throwable th) {
                IOUtils.closeQuietly(bufferedInputStream);
                postFinish();
                throw th;
            }
        }
        finish();
    }

    protected void postCancel() {
        UploadPoster uploadPoster = new UploadPoster(this.what, this.mUploadListener);
        uploadPoster.cancel();
        HandlerDelivery.getInstance().post(uploadPoster);
    }

    protected void postError(Exception exc) {
        UploadPoster uploadPoster = new UploadPoster(this.what, this.mUploadListener);
        uploadPoster.error(exc);
        HandlerDelivery.getInstance().post(uploadPoster);
    }

    protected void postFinish() {
        UploadPoster uploadPoster = new UploadPoster(this.what, this.mUploadListener);
        uploadPoster.finish();
        HandlerDelivery.getInstance().post(uploadPoster);
    }

    protected void postProgress(int i) {
        UploadPoster uploadPoster = new UploadPoster(this.what, this.mUploadListener);
        uploadPoster.progress(i);
        HandlerDelivery.getInstance().post(uploadPoster);
    }

    protected void postStart() {
        UploadPoster uploadPoster = new UploadPoster(this.what, this.mUploadListener);
        uploadPoster.start();
        HandlerDelivery.getInstance().post(uploadPoster);
    }

    public void setUploadListener(int i, OnUploadListener onUploadListener) {
        this.what = i;
        this.mUploadListener = onUploadListener;
    }

    @Override // com.yodo1.nohttp.able.Startable
    @Deprecated
    public void start() {
        this.isStarted = true;
    }
}
