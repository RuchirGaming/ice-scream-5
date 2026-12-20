package com.bytedance.sdk.adnet.b;

import android.text.TextUtils;
import com.bytedance.sdk.adnet.core.Header;
import com.bytedance.sdk.adnet.core.HttpResponse;
import com.bytedance.sdk.adnet.core.Request;
import com.bytedance.sdk.adnet.core.m;
import com.bytedance.sdk.adnet.core.o;
import com.bytedance.sdk.adnet.err.VAdError;
import com.google.common.net.HttpHeaders;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: FileRequest.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class c extends Request<File> {
    private File c;
    private File d;
    private final Object e;
    private m.a<File> f;

    /* JADX INFO: compiled from: FileRequest.java */
    public interface a extends m.a<File> {
        void a(long j, long j2);
    }

    public c(String str, String str2, m.a<File> aVar) {
        super(str2, aVar);
        this.e = new Object();
        this.f = aVar;
        this.c = new File(str);
        this.d = new File(str + ".tmp");
        try {
            if (this.c != null && this.c.getParentFile() != null && !this.c.getParentFile().exists()) {
                this.c.getParentFile().mkdirs();
            }
        } catch (Throwable unused) {
        }
        setRetryPolicy(new com.bytedance.sdk.adnet.core.e(25000, 1, 1.0f));
        setShouldCache(false);
    }

    public File f() {
        return this.c;
    }

    public File g() {
        return this.d;
    }

    @Override // com.bytedance.sdk.adnet.core.Request
    public void cancel() {
        super.cancel();
        synchronized (this.e) {
            this.f = null;
        }
    }

    @Override // com.bytedance.sdk.adnet.core.Request
    public Map<String, String> getHeaders() throws com.bytedance.sdk.adnet.err.a {
        HashMap map = new HashMap();
        map.put(HttpHeaders.RANGE, "bytes=" + this.d.length() + "-");
        map.put("Accept-Encoding", "identity");
        return map;
    }

    @Override // com.bytedance.sdk.adnet.core.Request
    protected m<File> a(com.bytedance.sdk.adnet.core.i iVar) {
        if (!isCanceled()) {
            if (this.d.canRead() && this.d.length() > 0) {
                if (this.d.renameTo(this.c)) {
                    return m.a((Object) null, com.bytedance.sdk.adnet.d.c.a(iVar));
                }
                h();
                return m.a(new VAdError("Can't rename the download temporary file!", 609));
            }
            h();
            return m.a(new VAdError("Download temporary file was invalid!", 610));
        }
        h();
        return m.a(new VAdError("Request was Canceled!", 611));
    }

    private void h() {
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
        try {
            this.d.delete();
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public byte[] a(HttpResponse httpResponse) throws IOException, com.bytedance.sdk.adnet.err.f {
        RandomAccessFile randomAccessFile;
        int i;
        InputStream content;
        int i2;
        int i3;
        long contentLength = httpResponse.getContentLength();
        if (contentLength <= 0) {
            o.b("Response doesn't present Content-Length!", new Object[0]);
        }
        long length = g().length();
        boolean zC = c(httpResponse);
        if (zC) {
            contentLength += length;
            String strA = a(httpResponse, "Content-Range");
            if (!TextUtils.isEmpty(strA)) {
                String str = "bytes " + length + "-" + (contentLength - 1);
                if (TextUtils.indexOf(strA, str) == -1) {
                    throw new IllegalStateException("The Content-Range Header is invalid Assume[" + str + "] vs Real[" + strA + "], please remove the temporary file [" + g() + "].");
                }
            }
        }
        if (contentLength > 0 && f().length() == contentLength) {
            f().renameTo(g());
            a(contentLength, contentLength);
            return null;
        }
        if (f() != null && f().exists()) {
            f().delete();
        }
        try {
            randomAccessFile = new RandomAccessFile(g(), "rw");
            try {
                if (zC) {
                    randomAccessFile.seek(length);
                } else {
                    randomAccessFile.setLength(0L);
                    length = 0;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            randomAccessFile = null;
        }
        try {
            content = httpResponse.getContent();
            try {
                if (b(httpResponse) && !(content instanceof GZIPInputStream)) {
                    content = new GZIPInputStream(content);
                }
                byte[] bArr = new byte[1024];
                a(length, contentLength);
                do {
                    int i4 = content.read(bArr);
                    if (i4 == -1) {
                        break;
                    }
                    randomAccessFile.write(bArr, 0, i4);
                    length += (long) i4;
                    a(length, contentLength);
                } while (!isCanceled());
                if (content != null) {
                    try {
                        content.close();
                    } catch (Throwable unused3) {
                        i3 = 0;
                        o.a("Error occured when calling InputStream.close", new Object[0]);
                    }
                }
                i3 = 0;
                if (content != null) {
                    try {
                        content.close();
                    } catch (Throwable unused4) {
                        o.a("Error occured when calling consumingContent", new Object[i3]);
                    }
                }
                try {
                    randomAccessFile.close();
                } catch (Throwable unused5) {
                    o.a("Error occured when calling tmpFile.close", new Object[i3]);
                }
            } catch (Throwable unused6) {
                i = 0;
                try {
                    o.a("Error occured when FileRequest.parseHttpResponse", new Object[i]);
                    h();
                    if (content != null) {
                        try {
                            content.close();
                        } catch (Throwable unused7) {
                            o.a("Error occured when calling InputStream.close", new Object[i]);
                        }
                    }
                    if (content != null) {
                        try {
                            content.close();
                        } catch (Throwable unused8) {
                            o.a("Error occured when calling consumingContent", new Object[i]);
                        }
                    }
                    try {
                        randomAccessFile.close();
                    } catch (Throwable unused9) {
                        o.a("Error occured when calling tmpFile.close", new Object[i]);
                    }
                } catch (Throwable th) {
                    if (content != null) {
                        try {
                            content.close();
                        } catch (Throwable unused10) {
                            i2 = 0;
                            o.a("Error occured when calling InputStream.close", new Object[0]);
                            if (content != null) {
                                try {
                                    content.close();
                                } catch (Throwable unused11) {
                                    o.a("Error occured when calling consumingContent", new Object[i2]);
                                }
                            }
                            randomAccessFile.close();
                            throw th;
                        }
                    }
                    i2 = 0;
                    if (content != null) {
                        content.close();
                    }
                    try {
                        randomAccessFile.close();
                        throw th;
                    } catch (Throwable unused12) {
                        o.a("Error occured when calling tmpFile.close", new Object[i2]);
                        throw th;
                    }
                }
            }
        } catch (Throwable unused13) {
            i = 0;
            content = null;
        }
        return null;
    }

    private boolean b(HttpResponse httpResponse) {
        return TextUtils.equals(a(httpResponse, "Content-Encoding"), "gzip");
    }

    private boolean c(HttpResponse httpResponse) {
        if (TextUtils.equals(a(httpResponse, HttpHeaders.ACCEPT_RANGES), "bytes")) {
            return true;
        }
        String strA = a(httpResponse, "Content-Range");
        return strA != null && strA.startsWith("bytes");
    }

    private String a(HttpResponse httpResponse, String str) {
        if (httpResponse == null || httpResponse.getHeaders() == null || httpResponse.getHeaders().isEmpty()) {
            return null;
        }
        for (Header header : httpResponse.getHeaders()) {
            if (header != null && TextUtils.equals(header.getName(), str)) {
                return header.getValue();
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.adnet.core.Request
    protected void a(m<File> mVar) {
        m.a<File> aVar;
        synchronized (this.e) {
            aVar = this.f;
        }
        if (aVar != null) {
            aVar.a(m.a(this.c, mVar.b));
        }
    }

    @Override // com.bytedance.sdk.adnet.core.Request
    protected void a(long j, long j2) {
        m.a<File> aVar;
        synchronized (this.e) {
            aVar = this.f;
        }
        if (aVar instanceof a) {
            ((a) aVar).a(j, j2);
        }
    }

    @Override // com.bytedance.sdk.adnet.core.Request
    public Request.b getPriority() {
        return Request.b.LOW;
    }
}
