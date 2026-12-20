package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.Utils;
import com.applovin.impl.sdk.utils.p;
import com.applovin.impl.sdk.utils.q;
import com.applovin.sdk.AppLovinErrorCodes;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.mediationsdk.utils.ServerResponseWrapper;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b {
    private static final List<String> a = Arrays.asList("5.0/i", "4.0/ad", "1.0/mediate");
    private final k b;
    private final r c;
    private C0039b d;

    public static class a {
        private long a;
        private long b;

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j) {
            this.a = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(long j) {
            this.b = j;
        }

        public long a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.network.b$b, reason: collision with other inner class name */
    public static class C0039b {
        private final long a = System.currentTimeMillis();
        private final String b;
        private final long c;
        private final long d;

        C0039b(String str, long j, long j2) {
            this.b = str;
            this.c = j;
            this.d = j2;
        }

        public long a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }

        public long c() {
            return this.c;
        }

        public long d() {
            return this.d;
        }

        public String toString() {
            return "RequestMeasurement{timestampMillis=" + this.a + ", urlHostAndPathString='" + this.b + "', responseSize=" + this.c + ", connectionTimeMillis=" + this.d + '}';
        }
    }

    public interface c<T> {
        void a(int i, String str);

        void a(T t, int i);
    }

    public b(k kVar) {
        this.b = kVar;
        this.c = kVar.z();
    }

    private int a(Throwable th) {
        if (th instanceof UnknownHostException) {
            return -1009;
        }
        if (th instanceof SocketTimeoutException) {
            return -1001;
        }
        if (th instanceof IOException) {
            return -100;
        }
        return th instanceof JSONException ? -104 : -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T a(String str, T t) throws JSONException, SAXException, ClassCastException {
        if (t == null) {
            return str;
        }
        if (str != 0 && str.length() >= 3) {
            if (t instanceof JSONObject) {
                return (T) new JSONObject(str);
            }
            if (t instanceof p) {
                return (T) q.a(str, this.b);
            }
            if (t instanceof String) {
                return str;
            }
            this.c.e("ConnectionManager", "Failed to process response of type '" + t.getClass().getName() + "'");
        }
        return t;
    }

    private String a(String str) {
        return "#" + str.hashCode() + " \"" + StringUtils.getHostAndPath(str) + "\"";
    }

    private HttpURLConnection a(String str, String str2, Map<String, String> map, int i) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setConnectTimeout(i < 0 ? ((Integer) this.b.a(com.applovin.impl.sdk.c.b.cQ)).intValue() : i);
        if (i < 0) {
            i = ((Integer) this.b.a(com.applovin.impl.sdk.c.b.cR)).intValue();
        }
        httpURLConnection.setReadTimeout(i);
        httpURLConnection.setDefaultUseCaches(false);
        httpURLConnection.setAllowUserInteraction(false);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setDoInput(true);
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        return httpURLConnection;
    }

    private void a(int i, String str) {
        if (((Boolean) this.b.a(com.applovin.impl.sdk.c.b.ae)).booleanValue()) {
            try {
                e.a(i, str, this.b.J());
            } catch (Throwable th) {
                this.b.z().b("ConnectionManager", "Failed to track response code for " + a(str), th);
            }
        }
    }

    private void a(String str, String str2, int i, long j) {
        this.c.c("ConnectionManager", "Successful " + str + " returned " + i + " in " + ((System.currentTimeMillis() - j) / 1000.0f) + " s over " + com.applovin.impl.sdk.utils.g.f(this.b) + " to " + a(str2));
    }

    private void a(String str, String str2, int i, long j, Throwable th) {
        this.c.b("ConnectionManager", "Failed " + str + " returned " + i + " in " + ((System.currentTimeMillis() - j) / 1000.0f) + " s over " + com.applovin.impl.sdk.utils.g.f(this.b) + " to " + a(str2), th);
    }

    public C0039b a() {
        return this.d;
    }

    /* JADX INFO: Removed unreachable split cross block B:192:0x03e1 */
    /* JADX WARN: Code duplicated, block: B:100:0x02bf A[Catch: all -> 0x0299, MalformedURLException -> 0x033d, TryCatch #5 {MalformedURLException -> 0x033d, blocks: (B:88:0x027e, B:90:0x0289, B:92:0x0290, B:96:0x02a1, B:98:0x02a7, B:100:0x02bf, B:102:0x02cb), top: B:185:0x027e }] */
    /* JADX WARN: Code duplicated, block: B:102:0x02cb A[Catch: all -> 0x0299, MalformedURLException -> 0x033d, TRY_LEAVE, TryCatch #5 {MalformedURLException -> 0x033d, blocks: (B:88:0x027e, B:90:0x0289, B:92:0x0290, B:96:0x02a1, B:98:0x02a7, B:100:0x02bf, B:102:0x02cb), top: B:185:0x027e }] */
    /* JADX WARN: Code duplicated, block: B:113:0x032b A[Catch: MalformedURLException -> 0x035a, all -> 0x03ce, TryCatch #7 {all -> 0x03ce, blocks: (B:112:0x02ff, B:146:0x03c3, B:113:0x032b, B:118:0x0343), top: B:188:0x0247 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:150:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:183:0x0406 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0290 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0202 A[Catch: all -> 0x0225, TRY_LEAVE, TryCatch #2 {all -> 0x0225, blocks: (B:47:0x0145, B:49:0x0159, B:51:0x016f, B:55:0x017a, B:62:0x01b7, B:65:0x01ec, B:66:0x0202, B:60:0x019c, B:50:0x0167, B:73:0x0235, B:57:0x018e), top: B:180:0x0141, inners: #18 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0289 A[Catch: all -> 0x0337, MalformedURLException -> 0x033d, TRY_LEAVE, TryCatch #5 {MalformedURLException -> 0x033d, blocks: (B:88:0x027e, B:90:0x0289, B:92:0x0290, B:96:0x02a1, B:98:0x02a7, B:100:0x02bf, B:102:0x02cb), top: B:185:0x027e }] */
    /* JADX WARN: Code duplicated, block: B:98:0x02a7 A[Catch: all -> 0x0299, MalformedURLException -> 0x033d, TRY_ENTER, TryCatch #5 {MalformedURLException -> 0x033d, blocks: (B:88:0x027e, B:90:0x0289, B:92:0x0290, B:96:0x02a1, B:98:0x02a7, B:100:0x02bf, B:102:0x02cb), top: B:185:0x027e }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v13 */
    /* JADX WARN: Type inference failed for: r25v14 */
    /* JADX WARN: Type inference failed for: r25v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r25v16 */
    /* JADX WARN: Type inference failed for: r25v17 */
    /* JADX WARN: Type inference failed for: r25v18 */
    /* JADX WARN: Type inference failed for: r25v19 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r25v21 */
    /* JADX WARN: Type inference failed for: r25v22 */
    /* JADX WARN: Type inference failed for: r25v23 */
    /* JADX WARN: Type inference failed for: r25v24 */
    /* JADX WARN: Type inference failed for: r25v25 */
    /* JADX WARN: Type inference failed for: r25v26 */
    /* JADX WARN: Type inference failed for: r25v27 */
    /* JADX WARN: Type inference failed for: r25v28 */
    /* JADX WARN: Type inference failed for: r25v29 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.applovin.impl.sdk.network.b] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.applovin.impl.sdk.network.b$c] */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.applovin.impl.sdk.network.b$c] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [com.applovin.impl.sdk.network.b$c] */
    /* JADX WARN: Type inference failed for: r9v13, types: [com.applovin.impl.sdk.network.b$c] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.applovin.impl.sdk.network.b$c] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public <T> void a(com.applovin.impl.sdk.network.c<T> cVar, a aVar, c<T> cVar2) {
        HttpURLConnection httpURLConnection;
        Object obj;
        ?? A;
        ?? r25;
        ?? r10;
        ?? r9;
        HttpURLConnection httpURLConnection2;
        ?? r26;
        ?? r27;
        ?? r5;
        Object obj2;
        String strA;
        int i;
        ?? r11;
        String strA2;
        String string;
        byte[] bArrGzip;
        ?? r12 = cVar2;
        if (cVar == null) {
            throw new IllegalArgumentException("No request specified");
        }
        String strA3 = cVar.a();
        ?? B = cVar.b();
        if (strA3 == null) {
            throw new IllegalArgumentException("No endpoint specified");
        }
        if (B == 0) {
            throw new IllegalArgumentException("No method specified");
        }
        if (r12 == 0) {
            throw new IllegalArgumentException("No callback specified");
        }
        if (!strA3.toLowerCase().startsWith("http")) {
            String str = "Requested postback submission to non HTTP endpoint " + strA3 + "; skipping...";
            r.i("ConnectionManager", str);
            r12.a(AppLovinErrorCodes.INVALID_URL, str);
            return;
        }
        if (((Boolean) this.b.a(com.applovin.impl.sdk.c.b.cS)).booleanValue() && !strA3.contains("https://")) {
            this.b.z().d("ConnectionManager", "Plaintext HTTP operation requested; upgrading to HTTPS due to universal SSL setting...");
            strA3 = strA3.replace("http://", "https://");
        }
        HashMap map = new HashMap(2);
        boolean zN = cVar.n();
        long serverAdjustedUnixTimestampMillis = Utils.getServerAdjustedUnixTimestampMillis(this.b);
        if ((cVar.c() != null && !cVar.c().isEmpty()) || cVar.i() >= 0) {
            Map<String, String> mapC = cVar.c();
            Boolean bool = (Boolean) this.b.a(com.applovin.impl.sdk.c.b.dh);
            if (mapC != null && cVar.i() >= 0 && cVar.i() > 0) {
                mapC.put("current_retry_attempt", String.valueOf(cVar.i()));
            }
            boolean zBooleanValue = bool.booleanValue();
            if (zN) {
                String strEncodeUrlMap = Utils.encodeUrlMap(mapC, zBooleanValue);
                String strA4 = com.applovin.impl.sdk.utils.k.a(strEncodeUrlMap, this.b.x(), serverAdjustedUnixTimestampMillis);
                if (StringUtils.isValidString(strEncodeUrlMap) && strA4 == null) {
                    map.put("query", strEncodeUrlMap);
                }
                strA3 = StringUtils.appendQueryParameter(strA3, TtmlNode.TAG_P, strA4);
            } else {
                strA3 = StringUtils.appendQueryParameters(strA3, mapC, zBooleanValue);
            }
        }
        String str2 = strA3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Boolean boolEndsWith = StringUtils.endsWith(StringUtils.getHostAndPath(str2), a);
            r rVar = this.c;
            ?? sb = new StringBuilder();
            sb.append("Sending ");
            sb.append(B);
            sb.append(" request to id=#");
            sb.append(str2.hashCode());
            sb.append(" \"");
            sb.append(boolEndsWith.booleanValue() ? str2 : StringUtils.getHostAndPath(str2));
            sb.append("\"...");
            rVar.c("ConnectionManager", sb.toString());
            HttpURLConnection httpURLConnectionA = a(str2, B, cVar.d(), cVar.j());
            try {
                try {
                    if (cVar.e() != null) {
                        if (zN) {
                            string = com.applovin.impl.sdk.utils.k.a(cVar.e().toString(), this.b.x(), serverAdjustedUnixTimestampMillis);
                            if (string == null) {
                                map.put(TtmlNode.TAG_BODY, cVar.e().toString());
                            }
                        } else {
                            string = cVar.e().toString();
                        }
                        String str3 = string;
                        if (!cVar.o() || str3 == null || str3.length() <= ((Integer) this.b.a(com.applovin.impl.sdk.c.b.eq)).intValue()) {
                            bArrGzip = null;
                            this.c.b("ConnectionManager", "Request to " + a(str2) + " is " + str3);
                            httpURLConnectionA.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                            httpURLConnectionA.setDoOutput(true);
                            if (cVar.o() || bArrGzip == null) {
                                httpURLConnectionA.setFixedLengthStreamingMode(str3.getBytes(Charset.forName(C.UTF8_NAME)).length);
                                PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(httpURLConnectionA.getOutputStream(), "UTF8"));
                                printWriter.print(str3);
                                printWriter.close();
                            } else {
                                httpURLConnectionA.setRequestProperty("Content-Encoding", "gzip");
                                httpURLConnectionA.setFixedLengthStreamingMode(bArrGzip.length);
                                OutputStream outputStream = httpURLConnectionA.getOutputStream();
                                outputStream.write(bArrGzip);
                                outputStream.close();
                            }
                        } else {
                            try {
                                bArrGzip = Utils.gzip(str3.getBytes(Charset.forName(C.UTF8_NAME)));
                            } catch (Throwable th) {
                                this.c.b("ConnectionManager", "Failed to gzip POST body for request " + a(str2), th);
                                bArrGzip = null;
                            }
                            this.c.b("ConnectionManager", "Request to " + a(str2) + " is " + str3);
                            httpURLConnectionA.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                            httpURLConnectionA.setDoOutput(true);
                            if (cVar.o()) {
                                httpURLConnectionA.setFixedLengthStreamingMode(str3.getBytes(Charset.forName(C.UTF8_NAME)).length);
                                PrintWriter printWriter2 = new PrintWriter(new OutputStreamWriter(httpURLConnectionA.getOutputStream(), "UTF8"));
                                printWriter2.print(str3);
                                printWriter2.close();
                            } else {
                                httpURLConnectionA.setFixedLengthStreamingMode(str3.getBytes(Charset.forName(C.UTF8_NAME)).length);
                                PrintWriter printWriter3 = new PrintWriter(new OutputStreamWriter(httpURLConnectionA.getOutputStream(), "UTF8"));
                                printWriter3.print(str3);
                                printWriter3.close();
                            }
                        }
                        if (A == 0) {
                            try {
                                A = a(th);
                            } finally {
                                Utils.close(r10, this.b);
                                Utils.disconnect(httpURLConnection, this.b);
                            }
                        }
                        ?? r13 = A;
                        a(r13 == true ? 1 : 0, str2);
                        a(r25, str2, r13 == true ? 1 : 0, jCurrentTimeMillis, th);
                        r9.a(r13 == true ? 1 : 0, th.getMessage());
                        return;
                    }
                    ?? r14 = "request";
                    if (!map.isEmpty()) {
                        map.put("request", StringUtils.getHostAndPath(str2));
                        this.b.u().trackEvent("ref", map);
                    }
                    try {
                        try {
                            int responseCode = httpURLConnectionA.getResponseCode();
                            if (responseCode > 0) {
                                try {
                                    InputStream inputStream = httpURLConnectionA.getInputStream();
                                    try {
                                        try {
                                            a(responseCode, str2);
                                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                            try {
                                                if (responseCode < 200 || responseCode >= 400) {
                                                    httpURLConnection2 = httpURLConnectionA;
                                                    int i2 = responseCode;
                                                    ?? r28 = B;
                                                    B = inputStream;
                                                    a(r28, str2, i2, jCurrentTimeMillis, null);
                                                    r12.a(i2, null);
                                                    r12 = r12;
                                                    r14 = i2;
                                                    r27 = r28;
                                                } else {
                                                    if (aVar != null) {
                                                        try {
                                                            aVar.a(jCurrentTimeMillis2);
                                                            r27 = B;
                                                            B = inputStream;
                                                            httpURLConnection2 = httpURLConnectionA;
                                                            try {
                                                                try {
                                                                    a(B, str2, responseCode, jCurrentTimeMillis);
                                                                    strA = com.applovin.impl.sdk.utils.g.a((InputStream) B, this.b);
                                                                    if (strA != null) {
                                                                        this.c.a("ConnectionManager", strA);
                                                                        if (aVar != null) {
                                                                            try {
                                                                                aVar.b(strA.length());
                                                                            } catch (Throwable th2) {
                                                                                th = th2;
                                                                                A = responseCode;
                                                                                httpURLConnection = httpURLConnection2;
                                                                                r9 = cVar2;
                                                                                r10 = B;
                                                                                r25 = r27;
                                                                            }
                                                                        }
                                                                        if (cVar.p()) {
                                                                            this.d = new C0039b(cVar.a(), strA.length(), jCurrentTimeMillis2);
                                                                        }
                                                                        if (zN) {
                                                                            strA2 = com.applovin.impl.sdk.utils.k.a(strA, this.b.x());
                                                                            if (strA2 == null) {
                                                                                HashMap map2 = new HashMap(2);
                                                                                map2.put("request", StringUtils.getHostAndPath(str2));
                                                                                map2.put(ServerResponseWrapper.RESPONSE_FIELD, strA);
                                                                                this.b.u().trackEvent("rdf", map2);
                                                                            }
                                                                            strA = strA2;
                                                                        }
                                                                        try {
                                                                            i = responseCode;
                                                                            r11 = cVar2;
                                                                            try {
                                                                                r11.a(a(strA, cVar.g()), i);
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                String str4 = "Unable to parse response from " + a(str2);
                                                                                this.c.b("ConnectionManager", str4, th);
                                                                                this.b.R().a(com.applovin.impl.sdk.d.f.i);
                                                                                r11.a(AppLovinErrorCodes.INVALID_RESPONSE, str4);
                                                                                r12 = r11;
                                                                                B = B;
                                                                                r14 = i;
                                                                                r27 = r27;
                                                                            }
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            i = responseCode;
                                                                            r11 = cVar2;
                                                                        }
                                                                    } else {
                                                                        int i3 = responseCode;
                                                                        c<T> cVar3 = cVar2;
                                                                        cVar3.a(cVar.g(), i3);
                                                                        r12 = cVar3;
                                                                        B = B;
                                                                        r14 = i3;
                                                                        r27 = r27;
                                                                    }
                                                                } catch (MalformedURLException e) {
                                                                    e = e;
                                                                    r14 = responseCode;
                                                                    r12 = cVar2;
                                                                    r26 = r27;
                                                                    try {
                                                                        a(-901, str2);
                                                                        if (cVar.g() != null) {
                                                                            a(r26, str2, r14 == true ? 1 : 0, jCurrentTimeMillis, e);
                                                                            r12.a(-901, e.getMessage());
                                                                            r12 = r12;
                                                                            B = B;
                                                                            r14 = r14;
                                                                            r27 = r26;
                                                                        } else {
                                                                            a(r26, str2, r14 == true ? 1 : 0, jCurrentTimeMillis);
                                                                            r12.a(cVar.g(), -901);
                                                                        }
                                                                        r5 = B;
                                                                        Utils.close(r5, this.b);
                                                                        Utils.disconnect(httpURLConnection2, this.b);
                                                                    } catch (Throwable th5) {
                                                                        th = th5;
                                                                        httpURLConnection = httpURLConnection2;
                                                                        A = r14;
                                                                        r9 = r12;
                                                                        r10 = B;
                                                                        r25 = r26;
                                                                    }
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                r14 = responseCode;
                                                                r12 = cVar2;
                                                                A = r14;
                                                                httpURLConnection = httpURLConnection2;
                                                                r9 = r12;
                                                                r10 = B;
                                                                r25 = r27;
                                                            }
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            httpURLConnection = httpURLConnectionA;
                                                            r25 = B;
                                                            r10 = inputStream;
                                                            A = responseCode;
                                                            r9 = r12;
                                                        }
                                                    } else {
                                                        r27 = B;
                                                        B = inputStream;
                                                        httpURLConnection2 = httpURLConnectionA;
                                                        a(B, str2, responseCode, jCurrentTimeMillis);
                                                        strA = com.applovin.impl.sdk.utils.g.a((InputStream) B, this.b);
                                                        if (strA != null) {
                                                            this.c.a("ConnectionManager", strA);
                                                            if (aVar != null) {
                                                                aVar.b(strA.length());
                                                            }
                                                            if (cVar.p()) {
                                                                this.d = new C0039b(cVar.a(), strA.length(), jCurrentTimeMillis2);
                                                            }
                                                            if (zN) {
                                                                strA2 = com.applovin.impl.sdk.utils.k.a(strA, this.b.x());
                                                                if (strA2 == null) {
                                                                    HashMap map3 = new HashMap(2);
                                                                    map3.put("request", StringUtils.getHostAndPath(str2));
                                                                    map3.put(ServerResponseWrapper.RESPONSE_FIELD, strA);
                                                                    this.b.u().trackEvent("rdf", map3);
                                                                }
                                                                strA = strA2;
                                                            }
                                                            i = responseCode;
                                                            r11 = cVar2;
                                                            r11.a(a(strA, cVar.g()), i);
                                                        } else {
                                                            int i4 = responseCode;
                                                            c<T> cVar4 = cVar2;
                                                            cVar4.a(cVar.g(), i4);
                                                            r12 = cVar4;
                                                            B = B;
                                                            r14 = i4;
                                                            r27 = r27;
                                                        }
                                                    }
                                                    r5 = B;
                                                }
                                            } catch (MalformedURLException e2) {
                                                e = e2;
                                            }
                                        } catch (MalformedURLException e3) {
                                            e = e3;
                                            httpURLConnection2 = httpURLConnectionA;
                                            r14 = responseCode;
                                            r26 = B;
                                            B = inputStream;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        httpURLConnection2 = httpURLConnectionA;
                                        r14 = responseCode;
                                        r27 = B;
                                        B = inputStream;
                                    }
                                } catch (MalformedURLException e4) {
                                    e = e4;
                                    httpURLConnection2 = httpURLConnectionA;
                                    r14 = responseCode;
                                    r27 = B;
                                    obj2 = null;
                                    B = obj2;
                                    r26 = r27;
                                    a(-901, str2);
                                    if (cVar.g() != null) {
                                        a(r26, str2, r14 == true ? 1 : 0, jCurrentTimeMillis, e);
                                        r12.a(-901, e.getMessage());
                                        r12 = r12;
                                        B = B;
                                        r14 = r14;
                                        r27 = r26;
                                    } else {
                                        a(r26, str2, r14 == true ? 1 : 0, jCurrentTimeMillis);
                                        r12.a(cVar.g(), -901);
                                    }
                                    r5 = B;
                                    Utils.close(r5, this.b);
                                    Utils.disconnect(httpURLConnection2, this.b);
                                } catch (Throwable th9) {
                                    th = th9;
                                    httpURLConnection2 = httpURLConnectionA;
                                    r14 = responseCode;
                                    r27 = B;
                                    obj2 = null;
                                    B = obj2;
                                    A = r14;
                                    httpURLConnection = httpURLConnection2;
                                    r9 = r12;
                                    r10 = B;
                                    r25 = r27;
                                    if (A == 0) {
                                        A = a(th);
                                    }
                                    ?? r15 = A;
                                    a(r15 == true ? 1 : 0, str2);
                                    a(r25, str2, r15 == true ? 1 : 0, jCurrentTimeMillis, th);
                                    r9.a(r15 == true ? 1 : 0, th.getMessage());
                                    return;
                                }
                                r5 = B;
                            } else {
                                httpURLConnection2 = httpURLConnectionA;
                                r14 = responseCode;
                                r27 = B;
                                obj2 = null;
                                try {
                                    a(r27, str2, r14, jCurrentTimeMillis, null);
                                    r12.a(r14, null);
                                    r5 = 0;
                                } catch (MalformedURLException e5) {
                                    e = e5;
                                    B = obj2;
                                    r26 = r27;
                                    a(-901, str2);
                                    if (cVar.g() != null) {
                                        a(r26, str2, r14 == true ? 1 : 0, jCurrentTimeMillis, e);
                                        r12.a(-901, e.getMessage());
                                        r12 = r12;
                                        B = B;
                                        r14 = r14;
                                        r27 = r26;
                                    } else {
                                        a(r26, str2, r14 == true ? 1 : 0, jCurrentTimeMillis);
                                        r12.a(cVar.g(), -901);
                                    }
                                    r5 = B;
                                } catch (Throwable th10) {
                                    th = th10;
                                    B = obj2;
                                    A = r14;
                                    httpURLConnection = httpURLConnection2;
                                    r9 = r12;
                                    r10 = B;
                                    r25 = r27;
                                    if (A == 0) {
                                        A = a(th);
                                    }
                                    ?? r16 = A;
                                    a(r16 == true ? 1 : 0, str2);
                                    a(r25, str2, r16 == true ? 1 : 0, jCurrentTimeMillis, th);
                                    r9.a(r16 == true ? 1 : 0, th.getMessage());
                                    return;
                                }
                            }
                        } catch (Throwable th11) {
                            th = th11;
                        }
                    } catch (MalformedURLException e6) {
                        e = e6;
                        httpURLConnection2 = httpURLConnectionA;
                        r26 = B;
                        B = 0;
                        r14 = 0;
                    } catch (Throwable th12) {
                        th = th12;
                        obj = null;
                        httpURLConnection = httpURLConnectionA;
                        A = 0;
                        r9 = r12;
                        r10 = obj;
                        r25 = B;
                    }
                    Utils.close(r5, this.b);
                    Utils.disconnect(httpURLConnection2, this.b);
                } catch (Throwable th13) {
                    th = th13;
                    httpURLConnection = httpURLConnectionA;
                    r25 = B;
                    A = 0;
                    r10 = 0;
                    r9 = r12;
                }
            } catch (Throwable th14) {
                th = th14;
                r25 = B;
                r10 = 0;
                A = 0;
                httpURLConnection = httpURLConnectionA;
                r9 = r12;
            }
        } catch (Throwable th15) {
            th = th15;
            httpURLConnection = null;
            obj = null;
        }
    }
}
