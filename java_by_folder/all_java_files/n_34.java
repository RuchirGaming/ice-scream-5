package com.fyber.inneractive.sdk.player.c.j;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.ironsource.sdk.constants.Constants;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class n implements r {
    private static final Pattern b = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    private static final AtomicReference<byte[]> c = new AtomicReference<>();
    private final boolean d;
    private final int e;
    private final int f;
    private final String g;
    private final com.fyber.inneractive.sdk.player.c.k.m<String> h;
    private final r.f i;
    private final r.f j;
    private final u<? super n> k;
    private i l;
    private HttpURLConnection m;
    private InputStream n;
    private boolean o;
    private long p;
    private long q;
    private long r;
    private long s;

    public n(String str, u<? super n> uVar, int i, int i2, boolean z, r.f fVar) {
        if (!TextUtils.isEmpty(str)) {
            this.g = str;
            this.h = null;
            this.k = uVar;
            this.j = new r.f();
            this.e = i;
            this.f = i2;
            this.d = z;
            this.i = fVar;
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final Uri a() {
        HttpURLConnection httpURLConnection = this.m;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final long a(i iVar) throws r.c {
        HttpURLConnection httpURLConnectionA;
        HttpURLConnection httpURLConnectionA2;
        this.l = iVar;
        long j = 0;
        this.s = 0L;
        this.r = 0L;
        try {
            URL url = new URL(iVar.a.toString());
            byte[] bArr = iVar.b;
            long j2 = iVar.d;
            long j3 = iVar.e;
            boolean zA = iVar.a(1);
            if (this.d) {
                int i = 0;
                URL url2 = url;
                byte[] bArr2 = bArr;
                while (true) {
                    int i2 = i + 1;
                    if (i <= 20) {
                        URL url3 = url2;
                        long j4 = j3;
                        long j5 = j2;
                        httpURLConnectionA = a(url2, bArr2, j2, j3, zA, false);
                        int responseCode = httpURLConnectionA.getResponseCode();
                        if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && (bArr2 != null || (responseCode != 307 && responseCode != 308))) {
                            break;
                        }
                        bArr2 = null;
                        String headerField = httpURLConnectionA.getHeaderField("Location");
                        httpURLConnectionA.disconnect();
                        if (headerField == null) {
                            throw new ProtocolException("Null location redirect");
                        }
                        url2 = new URL(url3, headerField);
                        String protocol = url2.getProtocol();
                        if (!"https".equals(protocol) && !"http".equals(protocol)) {
                            throw new ProtocolException("Unsupported protocol redirect: " + protocol);
                        }
                        i = i2;
                        j3 = j4;
                        j2 = j5;
                    } else {
                        throw new NoRouteToHostException("Too many redirects: " + i2);
                    }
                }
                httpURLConnectionA2 = httpURLConnectionA;
            } else {
                httpURLConnectionA2 = a(url, bArr, j2, j3, zA, true);
            }
            this.m = httpURLConnectionA2;
            try {
                int responseCode2 = httpURLConnectionA2.getResponseCode();
                if (responseCode2 < 200 || responseCode2 > 299) {
                    Map<String, List<String>> headerFields = this.m.getHeaderFields();
                    c();
                    r.e eVar = new r.e(responseCode2, headerFields, iVar);
                    if (responseCode2 == 416) {
                        eVar.initCause(new h());
                        throw eVar;
                    }
                    throw eVar;
                }
                String contentType = this.m.getContentType();
                com.fyber.inneractive.sdk.player.c.k.m<String> mVar = this.h;
                if (mVar != null && !mVar.a(contentType)) {
                    c();
                    throw new r.d(contentType, iVar);
                }
                if (responseCode2 == 200 && iVar.d != 0) {
                    j = iVar.d;
                }
                this.p = j;
                if (iVar.a(1)) {
                    this.q = iVar.e;
                } else {
                    if (iVar.e != -1) {
                        this.q = iVar.e;
                    } else {
                        long jA = a(this.m);
                        this.q = jA != -1 ? jA - this.p : -1L;
                    }
                }
                try {
                    this.n = this.m.getInputStream();
                    this.o = true;
                    u<? super n> uVar = this.k;
                    if (uVar != null) {
                        uVar.a();
                    }
                    return this.q;
                } catch (IOException e) {
                    c();
                    throw new r.c(e, iVar, 1);
                }
            } catch (IOException e2) {
                c();
                throw new r.c("Unable to connect to " + iVar.a.toString(), e2, iVar);
            }
        } catch (IOException e3) {
            throw new r.c("Unable to connect to " + iVar.a.toString(), e3, iVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003a A[Catch: Exception -> 0x006b, all -> 0x008e, TryCatch #0 {Exception -> 0x006b, blocks: (B:14:0x0024, B:16:0x002c, B:21:0x003a, B:23:0x004a, B:25:0x0052), top: B:45:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0052 A[Catch: Exception -> 0x006b, all -> 0x008e, TRY_LEAVE, TryCatch #0 {Exception -> 0x006b, blocks: (B:14:0x0024, B:16:0x002c, B:21:0x003a, B:23:0x004a, B:25:0x0052), top: B:45:0x0024 }] */
    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final void b() throws r.c {
        String name;
        try {
            if (this.n != null) {
                HttpURLConnection httpURLConnection = this.m;
                long j = this.q == -1 ? this.q : this.q - this.s;
                if (com.fyber.inneractive.sdk.player.c.k.t.a == 19 || com.fyber.inneractive.sdk.player.c.k.t.a == 20) {
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        if (j == -1) {
                            if (inputStream.read() != -1) {
                                name = inputStream.getClass().getName();
                                if (!name.equals("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream") || name.equals("com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream")) {
                                    Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                                    declaredMethod.setAccessible(true);
                                    declaredMethod.invoke(inputStream, new Object[0]);
                                }
                            }
                        } else if (j > PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                            name = inputStream.getClass().getName();
                            if (!name.equals("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream")) {
                                Method declaredMethod2 = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                                declaredMethod2.setAccessible(true);
                                declaredMethod2.invoke(inputStream, new Object[0]);
                            } else {
                                Method declaredMethod3 = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                                declaredMethod3.setAccessible(true);
                                declaredMethod3.invoke(inputStream, new Object[0]);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                try {
                    this.n.close();
                } catch (IOException e) {
                    throw new r.c(e, this.l, 3);
                }
            }
            this.n = null;
            c();
            if (this.o) {
                this.o = false;
                u<? super n> uVar = this.k;
                if (uVar != null) {
                    uVar.b();
                }
            }
        } catch (Throwable th) {
            this.n = null;
            c();
            if (this.o) {
                this.o = false;
                u<? super n> uVar2 = this.k;
                if (uVar2 != null) {
                    uVar2.b();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d8  */
    private HttpURLConnection a(URL url, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.e);
        httpURLConnection.setReadTimeout(this.f);
        r.f fVar = this.i;
        if (fVar != null) {
            for (Map.Entry<String, String> entry : fVar.a().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.j.a().entrySet()) {
            httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
        }
        if (j != 0 || j2 != -1) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty(HttpHeaders.RANGE, str);
        }
        httpURLConnection.setRequestProperty("User-Agent", this.g);
        if (!z) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        }
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        if (bArr != null) {
            httpURLConnection.setRequestMethod("POST");
            if (bArr.length != 0) {
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpURLConnection.connect();
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.close();
            } else {
                httpURLConnection.connect();
            }
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    private static long a(HttpURLConnection httpURLConnection) {
        long j;
        String headerField = httpURLConnection.getHeaderField("Content-Length");
        if (TextUtils.isEmpty(headerField)) {
            j = -1;
        } else {
            try {
                j = Long.parseLong(headerField);
            } catch (NumberFormatException unused) {
                Log.e("DefaultHttpDataSource", "Unexpected Content-Length [" + headerField + Constants.RequestParameters.RIGHT_BRACKETS);
                j = -1;
            }
        }
        String headerField2 = httpURLConnection.getHeaderField("Content-Range");
        if (TextUtils.isEmpty(headerField2)) {
            return j;
        }
        Matcher matcher = b.matcher(headerField2);
        if (!matcher.find()) {
            return j;
        }
        try {
            long j2 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
            if (j < 0) {
                return j2;
            }
            if (j == j2) {
                return j;
            }
            Log.w("DefaultHttpDataSource", "Inconsistent headers [" + headerField + "] [" + headerField2 + Constants.RequestParameters.RIGHT_BRACKETS);
            return Math.max(j, j2);
        } catch (NumberFormatException unused2) {
            Log.e("DefaultHttpDataSource", "Unexpected Content-Range [" + headerField2 + Constants.RequestParameters.RIGHT_BRACKETS);
            return j;
        }
    }

    private void c() {
        HttpURLConnection httpURLConnection = this.m;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.m = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final int a(byte[] bArr, int i, int i2) throws r.c {
        try {
            if (this.r != this.p) {
                byte[] andSet = c.getAndSet(null);
                if (andSet == null) {
                    andSet = new byte[4096];
                }
                while (this.r != this.p) {
                    int i3 = this.n.read(andSet, 0, (int) Math.min(this.p - this.r, andSet.length));
                    if (Thread.interrupted()) {
                        throw new InterruptedIOException();
                    }
                    if (i3 == -1) {
                        throw new EOFException();
                    }
                    this.r += (long) i3;
                    if (this.k != null) {
                        this.k.a(i3);
                    }
                }
                c.set(andSet);
            }
            if (i2 == 0) {
                return 0;
            }
            if (this.q != -1) {
                long j = this.q - this.s;
                if (j == 0) {
                    return -1;
                }
                i2 = (int) Math.min(i2, j);
            }
            int i4 = this.n.read(bArr, i, i2);
            if (i4 == -1) {
                if (this.q == -1) {
                    return -1;
                }
                throw new EOFException();
            }
            this.s += (long) i4;
            if (this.k != null) {
                this.k.a(i4);
            }
            return i4;
        } catch (IOException e) {
            throw new r.c(e, this.l, 2);
        }
    }
}
