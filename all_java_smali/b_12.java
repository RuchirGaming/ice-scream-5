package com.pgl.a.a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.yodo1.nohttp.Headers;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class b {
    private Context b;
    private String c;
    private int d;
    private int e;
    private byte[] f;
    private HandlerThread m;
    private Handler n;
    public String a = "";
    private int g = -1;
    private byte[] h = null;
    private int i = 10000;
    private int j = 1;
    private int k = 0;
    private boolean l = false;
    private boolean o = false;
    private HttpURLConnection p = null;

    public b(Context context, String str) {
        str = (str == null || str.length() <= 0) ? "" : str;
        this.b = context;
        this.c = str;
    }

    private void a(int i) throws ProtocolException {
        String str = "GET";
        switch (i) {
            case 1:
                str = "POST";
                break;
            case 3:
                str = "PUT";
                break;
            case 4:
                str = "DELETE";
                break;
            case 5:
                str = VersionInfo.GIT_BRANCH;
                break;
            case 6:
                str = "TRACE";
                break;
        }
        this.p.setRequestMethod(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x008a A[PHI: r0 r2
      0x008a: PHI (r0v5 boolean) = (r0v3 boolean), (r0v0 boolean) binds: [B:28:0x0097, B:23:0x0088] A[DONT_GENERATE, DONT_INLINE]
      0x008a: PHI (r2v3 java.net.HttpURLConnection) = (r2v1 java.net.HttpURLConnection), (r2v16 java.net.HttpURLConnection) binds: [B:28:0x0097, B:23:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    public boolean a() {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        InputStream inputStream;
        boolean z = true;
        try {
            URL url = new URL(this.a);
            if (this.o) {
                HttpsURLConnection.setDefaultSSLSocketFactory(SSLContext.getInstance("TLS").getSocketFactory());
                httpURLConnection2 = (HttpURLConnection) url.openConnection(Proxy.NO_PROXY);
            } else {
                httpURLConnection2 = (HttpURLConnection) url.openConnection();
            }
            this.p = httpURLConnection2;
            this.p.setConnectTimeout(this.i);
            this.p.setReadTimeout(this.i);
            a(this.d);
            b(this.e);
            if (this.f != null && this.f.length > 0) {
                this.p.setDoOutput(true);
                OutputStream outputStream = this.p.getOutputStream();
                outputStream.write(this.f);
                outputStream.flush();
                outputStream.close();
            }
            this.p.connect();
            try {
                this.g = this.p.getResponseCode();
                inputStream = this.p.getInputStream();
                try {
                    this.h = a(inputStream);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Throwable unused) {
                    if (inputStream != null) {
                    }
                    httpURLConnection = this.p;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        this.p = null;
                    }
                    if (z) {
                        a(this.g, this.h);
                    }
                    return z;
                }
            } catch (Throwable unused2) {
                inputStream = null;
            }
            httpURLConnection = this.p;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
                this.p = null;
            }
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                z = false;
                httpURLConnection = this.p;
                if (httpURLConnection != null) {
                }
            } catch (Throwable th2) {
                HttpURLConnection httpURLConnection3 = this.p;
                if (httpURLConnection3 != null) {
                    httpURLConnection3.disconnect();
                    this.p = null;
                }
                throw th2;
            }
        }
        if (z) {
            a(this.g, this.h);
        }
        return z;
    }

    private byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr, 0, 1024);
            if (i <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    private void b(int i) {
        String str;
        HttpURLConnection httpURLConnection;
        StringBuilder sb;
        if (i != 1) {
            str = i != 2 ? "" : Headers.HEAD_VALUE_CONTENT_TYPE_OCTET_STREAM;
        } else {
            str = "application/json; charset=utf-8";
        }
        if (str.length() > 0) {
            this.p.addRequestProperty("Content-Type", str);
        }
        this.p.addRequestProperty("Cookie", "sessionid=" + this.c);
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                httpURLConnection = this.p;
                sb = new StringBuilder();
                sb.append(Locale.getDefault().toString());
                sb.append(",");
                sb.append(language);
                sb.append(";q=0.9");
            } else {
                httpURLConnection = this.p;
                sb = new StringBuilder();
                sb.append(Locale.getDefault().toString());
                sb.append(",");
                sb.append(language);
                sb.append(";q=0.9,en-US;q=0.6,en;q=0.4");
            }
            httpURLConnection.addRequestProperty("Accept-Language", sb.toString());
        } catch (Throwable unused) {
        }
    }

    private void b(int i, int i2, byte[] bArr) {
        this.d = i;
        this.e = i2;
        this.f = bArr;
    }

    static /* synthetic */ int g(b bVar) {
        int i = bVar.k;
        bVar.k = i + 1;
        return i;
    }

    public synchronized void a(int i, int i2, byte[] bArr) {
        if (this.l) {
            return;
        }
        this.j = 2;
        b(i, i2, bArr);
        this.l = true;
        this.k = 0;
        HandlerThread handlerThread = new HandlerThread("request");
        this.m = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.m.getLooper(), new Handler.Callback() { // from class: com.pgl.a.a.b.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (b.this.k >= b.this.j) {
                    b.this.l = false;
                    b.this.k = 0;
                    b.this.m.quit();
                    return false;
                }
                if (!b.this.a()) {
                    b.this.n.sendEmptyMessageDelayed(1, b.this.i * 1);
                    b.g(b.this);
                    return false;
                }
                b.this.l = false;
                b.this.k = 0;
                b.this.m.quit();
                return true;
            }
        });
        this.n = handler;
        handler.sendEmptyMessage(1);
    }

    public abstract boolean a(int i, byte[] bArr);
}
