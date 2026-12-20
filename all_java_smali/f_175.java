package com.fyber.inneractive.sdk.h;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class f implements e {
    private HttpURLConnection a;
    private URL b;

    private g b() throws b, al {
        try {
            g gVar = new g(a(this.a), this.a.getResponseCode(), this.a.getHeaderFields(), this.a == null ? null : this.a.getHeaderField("Last-Modified"));
            if (gVar.a / 100 != 5) {
                return gVar;
            }
            throw new b(String.format("server returned error %d", Integer.valueOf(gVar.a)));
        } catch (b e) {
            IAlog.a("failed executing network request", e, new Object[0]);
            throw new b(e);
        } catch (Exception e2) {
            IAlog.a("failed reading network response", e2, new Object[0]);
            throw new al(e2);
        }
    }

    @Override // com.fyber.inneractive.sdk.h.e
    public final void a() {
        if (this.a != null) {
            IAlog.b("HttpExecutorImpl: disconnect: %s", this.b.toString());
            try {
                this.a.disconnect();
            } catch (Exception unused) {
                IAlog.b("HttpExecutorImpl: exception during disconnect: %s", this.b.toString());
            }
        }
        this.a = null;
    }

    private static InputStream a(URLConnection uRLConnection) {
        InputStream bufferedInputStream;
        try {
            InputStream inputStream = uRLConnection.getInputStream();
            if (TextUtils.equals("gzip", uRLConnection.getContentEncoding())) {
                IAlog.b("HttpExecutorImpl: getInputStream found gzip encoding", new Object[0]);
                bufferedInputStream = new GZIPInputStream(inputStream);
            } else {
                IAlog.b("HttpExecutorImpl: getInputStream no gzip encoding", new Object[0]);
                bufferedInputStream = new BufferedInputStream(inputStream);
            }
            return bufferedInputStream;
        } catch (Exception unused) {
            return null;
        }
    }

    private <T> void a(y<T> yVar) {
        Map<String, String> mapD = yVar.d();
        if (mapD != null) {
            for (String str : mapD.keySet()) {
                a(str, mapD.get(str));
            }
        }
    }

    private void a(String str, String str2) {
        if (this.a == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        IAlog.a(IAlog.b, "%s %s : %s", "REQUEST_HEADER", str, str2);
        this.a.addRequestProperty(str, str2);
    }

    @Override // com.fyber.inneractive.sdk.h.e
    public final g a(y yVar, String str, String str2) throws Exception {
        try {
            URL url = new URL(yVar.k());
            this.b = url;
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            this.a = httpURLConnection;
            ak akVarQ = yVar.q();
            httpURLConnection.setConnectTimeout(akVarQ.a);
            httpURLConnection.setReadTimeout(akVarQ.b);
            a("User-Agent", str);
            a("If-Modified-Since", str2);
            a("Accept-Encoding", "gzip");
            a(yVar);
            if (yVar.c() != u.POST && yVar.c() != u.PUT) {
                this.a.connect();
            } else {
                this.a.setRequestMethod(yVar.c().e);
                this.a.setDoInput(true);
                this.a.setDoOutput(true);
                byte[] bArrE = yVar.e();
                this.a.setRequestProperty("Content-Length", String.valueOf(bArrE != null ? bArrE.length : 0));
                this.a.setRequestProperty("Content-Type", yVar.f());
                this.a.connect();
                OutputStream outputStream = this.a.getOutputStream();
                outputStream.write(bArrE);
                try {
                    outputStream.close();
                } catch (Throwable unused) {
                }
            }
            return b();
        } catch (MalformedURLException e) {
            IAlog.a("failed creating request URL", e, new Object[0]);
            throw e;
        } catch (Exception e2) {
            IAlog.a("failed executing network request", e2, new Object[0]);
            throw new b(e2);
        }
    }
}
