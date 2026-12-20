package com.inmobi.media;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TJAdUnitConstants;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetworkConnection.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class gf {
    protected static final String a = gf.class.getSimpleName();
    protected gh b;
    protected HttpURLConnection c;

    public gf(gh ghVar) {
        this.b = ghVar;
    }

    public gi a() throws Throwable {
        gi giVar;
        this.b.a();
        if (!this.b.t) {
            gi giVar2 = new gi();
            giVar2.a = new gg(-8, "Network Request dropped as current request is not GDPR compliant.");
            return giVar2;
        }
        if (!hb.a()) {
            gi giVar3 = new gi();
            giVar3.a = new gg(0, "Network not reachable currently. Please try again.");
            return giVar3;
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.b.f()).openConnection();
            a(httpURLConnection);
            this.c = httpURLConnection;
            if (!this.b.o) {
                this.c.setInstanceFollowRedirects(false);
            }
            if ("POST".equals(this.b.k)) {
                String strG = this.b.g();
                String str = this.b.l;
                this.c.setRequestProperty("Content-Length", Integer.toString(strG.length()));
                this.c.setRequestProperty("Content-Type", str);
                BufferedWriter bufferedWriter = null;
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(this.c.getOutputStream()));
                    try {
                        bufferedWriter2.write(strG);
                        hb.a(bufferedWriter2);
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        hb.a(bufferedWriter);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            return b();
        } catch (IOException e) {
            giVar = new gi();
            giVar.a = new gg(-2, e.getLocalizedMessage());
            return giVar;
        } catch (Exception e2) {
            giVar = new gi();
            giVar.a = new gg(-1, e2.getLocalizedMessage());
            return giVar;
        }
    }

    private void a(HttpURLConnection httpURLConnection) throws ProtocolException {
        httpURLConnection.setConnectTimeout(this.b.m);
        httpURLConnection.setReadTimeout(this.b.n);
        httpURLConnection.setUseCaches(false);
        Map<String, String> mapE = this.b.e();
        if (mapE != null) {
            for (String str : mapE.keySet()) {
                httpURLConnection.setRequestProperty(str, mapE.get(str));
            }
        }
        String str2 = this.b.k;
        httpURLConnection.setRequestMethod(str2);
        if ("GET".equals(str2)) {
            return;
        }
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    protected gi b() {
        gi giVar = new gi();
        try {
            int responseCode = this.c.getResponseCode();
            int i = 0;
            if (responseCode == 200) {
                a(giVar, false);
            } else {
                if (400 > responseCode || 500 <= responseCode) {
                    if (200 >= responseCode || 300 <= responseCode) {
                        if (responseCode != 0) {
                            switch (responseCode) {
                                case -10:
                                    i = -10;
                                    break;
                                case -9:
                                    break;
                                case -8:
                                    i = -8;
                                    break;
                                case -7:
                                    i = -7;
                                    break;
                                case -6:
                                    i = -6;
                                    break;
                                case -5:
                                    i = -5;
                                    break;
                                case -4:
                                    i = -4;
                                    break;
                                case -3:
                                    i = -3;
                                    break;
                                case -2:
                                    i = -2;
                                    break;
                                default:
                                    switch (responseCode) {
                                        case IronSourceConstants.OFFERWALL_AVAILABLE /* 302 */:
                                            i = IronSourceConstants.OFFERWALL_AVAILABLE;
                                            break;
                                        case 303:
                                            i = 303;
                                            break;
                                        case 304:
                                            i = 304;
                                            break;
                                        default:
                                            switch (responseCode) {
                                                case TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL /* 500 */:
                                                    i = TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL;
                                                    break;
                                                case IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE /* 501 */:
                                                    i = IronSourceError.ERROR_CODE_NO_CONFIGURATION_AVAILABLE;
                                                    break;
                                                case IronSourceError.ERROR_CODE_USING_CACHED_CONFIGURATION /* 502 */:
                                                    i = IronSourceError.ERROR_CODE_USING_CACHED_CONFIGURATION;
                                                    break;
                                                case 503:
                                                    i = 503;
                                                    break;
                                                case 504:
                                                    i = 504;
                                                    break;
                                                case IronSourceError.ERROR_CODE_KEY_NOT_SET /* 505 */:
                                                    i = IronSourceError.ERROR_CODE_KEY_NOT_SET;
                                                    break;
                                                default:
                                                    i = -1;
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                        }
                    }
                    i = -9;
                } else {
                    i = -7;
                }
                if (i == -7) {
                    a(giVar, true);
                    giVar.a = new gg(i, a(giVar.b()));
                } else {
                    giVar.a = new gg(i, "HTTP:".concat(String.valueOf(responseCode)));
                    giVar.c = this.c.getHeaderFields();
                }
            }
        } catch (IOException unused) {
            giVar.a = new gg(-2, "NETWORK_IO_ERROR");
        } catch (Exception unused2) {
            giVar.a = new gg(-1, "UNKNOWN_ERROR");
        } catch (OutOfMemoryError unused3) {
            giVar.a = new gg(-3, "OUT_OF_MEMORY_ERROR");
        } catch (SocketTimeoutException unused4) {
            giVar.a = new gg(504, "HTTP_GATEWAY_TIMEOUT");
        } finally {
            try {
                hb.a(this.c);
                this.c.disconnect();
            } catch (Exception unused5) {
                giVar.a = new gg(-1, "UNKNOWN_ERROR");
            }
        }
        return giVar;
    }

    private void a(gi giVar, boolean z) throws IOException {
        if (!this.b.d() || this.c.getContentLength() <= this.b.r) {
            byte[] bArrA = hb.a(z ? this.c.getErrorStream() : this.c.getInputStream());
            if (bArrA.length != 0) {
                if (this.b.p && (bArrA = this.b.a(bArrA)) == null) {
                    giVar.a = new gg(-4, "Unable to decrypt the server response.");
                }
                if (bArrA != null && this.b.s && (bArrA = hb.a(bArrA)) == null) {
                    giVar.a = new gg(-6, "Failed to uncompress gzip response");
                }
                if (bArrA != null) {
                    giVar.b(bArrA);
                }
            }
            giVar.c = this.c.getHeaderFields();
            return;
        }
        giVar.a = new gg(-5, "Response size greater than specified max response size");
    }

    private static String a(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errorMessage")) {
                return jSONObject.getString("errorMessage");
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }
}
