package com.yandex.mobile.ads.impl;

import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.impl.cookie.DateUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class asa implements arj {
    protected static final boolean a = arr.b;
    protected final ase b;
    protected final asb c;

    public asa(ase aseVar) {
        this(aseVar, new asb());
    }

    private asa(ase aseVar, asb asbVar) {
        this.b = aseVar;
        this.c = asbVar;
    }

    @Override // com.yandex.mobile.ads.impl.arj
    public final arl a(arm<?> armVar) throws arz {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Map mapEmptyMap = Collections.emptyMap();
            HttpResponse httpResponse = null;
            try {
                try {
                    HashMap map = new HashMap();
                    arf.a aVarH = armVar.h();
                    if (aVarH != null) {
                        if (aVarH.b != null) {
                            map.put("If-None-Match", aVarH.b);
                        }
                        if (aVarH.d > 0) {
                            map.put("If-Modified-Since", DateUtils.formatDate(new Date(aVarH.d)));
                        }
                    }
                    HttpResponse httpResponseA = this.b.a(armVar, map);
                    try {
                        StatusLine statusLine = httpResponseA.getStatusLine();
                        int statusCode = statusLine.getStatusCode();
                        Map<String, String> mapA = a(httpResponseA.getAllHeaders());
                        if (statusCode == 304) {
                            arf.a aVarH2 = armVar.h();
                            if (aVarH2 == null) {
                                return new arl(304, null, mapA, true, SystemClock.elapsedRealtime() - jElapsedRealtime);
                            }
                            aVarH2.g.putAll(mapA);
                            return new arl(304, aVarH2.a, aVarH2.g, true, SystemClock.elapsedRealtime() - jElapsedRealtime);
                        }
                        byte[] bArrA = httpResponseA.getEntity() != null ? a(httpResponseA.getEntity()) : new byte[0];
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (a || jElapsedRealtime2 > 3000) {
                            Object[] objArr = new Object[5];
                            objArr[0] = armVar;
                            objArr[1] = Long.valueOf(jElapsedRealtime2);
                            objArr[2] = bArrA != null ? Integer.valueOf(bArrA.length) : "null";
                            objArr[3] = Integer.valueOf(statusLine.getStatusCode());
                            objArr[4] = Integer.valueOf(armVar.q().b());
                            arr.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
                        }
                        if (statusCode < 200 || statusCode >= 300) {
                            throw new IOException();
                        }
                        return new arl(statusCode, bArrA, mapA, false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                    } catch (IOException e) {
                        e = e;
                        httpResponse = httpResponseA;
                        if (httpResponse != null) {
                            int statusCode2 = httpResponse.getStatusLine().getStatusCode();
                            arr.c("Unexpected response code %d for %s", Integer.valueOf(statusCode2), armVar.b());
                            if (httpResponse != 0) {
                                arl arlVar = new arl(statusCode2, 0, mapEmptyMap, false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                                if (statusCode2 == 401 || statusCode2 == 403) {
                                    a("auth", armVar, new ars(arlVar));
                                } else {
                                    if (statusCode2 >= 400 && statusCode2 < 500) {
                                        throw new art(arlVar);
                                    }
                                    if (statusCode2 >= 500 && statusCode2 <= 599) {
                                        if (armVar.n()) {
                                            a("server", armVar, new arx(arlVar));
                                        } else {
                                            throw new arx(arlVar);
                                        }
                                    } else {
                                        throw new arx(arlVar);
                                    }
                                }
                            } else {
                                a("network", armVar, new aru());
                            }
                        } else {
                            throw new arv(e);
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (MalformedURLException e3) {
                throw new RuntimeException("Bad URL " + armVar.b(), e3);
            } catch (SocketTimeoutException unused) {
                a("socket", armVar, new ary());
            } catch (ConnectTimeoutException unused2) {
                a("connection", armVar, new ary());
            }
        }
    }

    private static void a(String str, arm<?> armVar, arz arzVar) throws arz {
        arq arqVarQ = armVar.q();
        int iP = armVar.p();
        try {
            arqVarQ.a(arzVar);
            String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iP));
        } catch (arz e) {
            String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(iP));
            throw e;
        }
    }

    private byte[] a(HttpEntity httpEntity) throws arx, IOException {
        asj asjVar = new asj(this.c, (int) httpEntity.getContentLength());
        try {
            InputStream content = httpEntity.getContent();
            if (content == null) {
                throw new arx();
            }
            byte[] bArrA = this.c.a(1024);
            while (true) {
                int i = content.read(bArrA);
                if (i == -1) {
                    break;
                }
                asjVar.write(bArrA, 0, i);
            }
            byte[] byteArray = asjVar.toByteArray();
            try {
                httpEntity.consumeContent();
            } catch (IOException unused) {
                arr.a("Error occured when calling consumingContent", new Object[0]);
            }
            this.c.a(bArrA);
            asjVar.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                httpEntity.consumeContent();
            } catch (IOException unused2) {
                arr.a("Error occured when calling consumingContent", new Object[0]);
            }
            this.c.a((byte[]) null);
            asjVar.close();
            throw th;
        }
    }

    private static Map<String, String> a(Header[] headerArr) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (int i = 0; i < headerArr.length; i++) {
            treeMap.put(headerArr[i].getName(), headerArr[i].getValue());
        }
        return treeMap;
    }
}
