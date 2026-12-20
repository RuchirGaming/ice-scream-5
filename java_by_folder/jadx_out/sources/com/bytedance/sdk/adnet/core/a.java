package com.bytedance.sdk.adnet.core;

import android.os.SystemClock;
import com.bytedance.sdk.adnet.err.VAdError;
import com.bytedance.sdk.adnet.face.IHttpStack;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: BasicNetwork.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a implements com.bytedance.sdk.adnet.face.b {
    protected static final boolean a = o.a;
    protected final IHttpStack b;
    protected final b c;

    public a(IHttpStack iHttpStack) {
        this(iHttpStack, new b(4096));
    }

    public a(IHttpStack iHttpStack, b bVar) {
        this.b = iHttpStack;
        this.c = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01ba A[Catch: all -> 0x01c1, TRY_LEAVE, TryCatch #1 {all -> 0x01c1, blocks: (B:102:0x01b4, B:104:0x01ba), top: B:114:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.bytedance.sdk.adnet.core.a] */
    @Override // com.bytedance.sdk.adnet.face.b
    public i a(Request<?> request) throws Throwable {
        ?? r18;
        byte[] bArr;
        Throwable th;
        ?? r1;
        while (true) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            List<Header> listEmptyList = Collections.emptyList();
            HttpResponse httpResponse = null;
            try {
                HttpResponse httpResponsePerformRequest = this.b.performRequest(request, a(request.getCacheEntry()));
                try {
                    try {
                        int statusCode = httpResponsePerformRequest.getStatusCode();
                        List<Header> headers = httpResponsePerformRequest.getHeaders();
                        if (statusCode == 304) {
                            try {
                                com.bytedance.sdk.adnet.face.a.C0052a cacheEntry = request.getCacheEntry();
                                if (cacheEntry == null) {
                                    i iVar = new i(304, (byte[]) null, true, SystemClock.elapsedRealtime() - jElapsedRealtime, headers);
                                    if (httpResponsePerformRequest != null) {
                                        try {
                                            if (httpResponsePerformRequest.getContent() != null) {
                                                httpResponsePerformRequest.getContent().close();
                                            }
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    return iVar;
                                }
                                i iVar2 = new i(304, cacheEntry.b, true, SystemClock.elapsedRealtime() - jElapsedRealtime, a(headers, cacheEntry));
                                if (httpResponsePerformRequest != null) {
                                    try {
                                        if (httpResponsePerformRequest.getContent() != null) {
                                            httpResponsePerformRequest.getContent().close();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                                return iVar2;
                            } catch (IOException e) {
                                e = e;
                                bArr = null;
                                httpResponse = httpResponsePerformRequest;
                                r18 = headers;
                            }
                        } else {
                            try {
                                byte[] bArrA = a(request, httpResponsePerformRequest);
                                try {
                                    r1 = this;
                                    r1.a(SystemClock.elapsedRealtime() - jElapsedRealtime, request, bArrA, statusCode);
                                    try {
                                        if (statusCode < 200 || statusCode > 299) {
                                            break;
                                        }
                                        i iVar3 = new i(statusCode, bArrA, false, SystemClock.elapsedRealtime() - jElapsedRealtime, headers);
                                        if (httpResponsePerformRequest != null) {
                                            try {
                                                if (httpResponsePerformRequest.getContent() != null) {
                                                    httpResponsePerformRequest.getContent().close();
                                                }
                                            } catch (Throwable unused3) {
                                            }
                                        }
                                        return iVar3;
                                    } catch (IOException e2) {
                                        e = e2;
                                    }
                                } catch (IOException e3) {
                                    e = e3;
                                    r1 = headers;
                                }
                                r18 = r1;
                                httpResponse = httpResponsePerformRequest;
                                bArr = bArrA;
                            } catch (IOException e4) {
                                e = e4;
                                listEmptyList = headers;
                                r18 = listEmptyList;
                                bArr = null;
                                httpResponse = httpResponsePerformRequest;
                            }
                        }
                    } catch (IOException e5) {
                        e = e5;
                    }
                } catch (MalformedURLException e6) {
                    e = e6;
                    throw new RuntimeException("Bad URL " + request.getUrl(), e);
                } catch (SocketTimeoutException unused4) {
                    httpResponse = httpResponsePerformRequest;
                    a("socket", request, new com.bytedance.sdk.adnet.err.g(602));
                    if (httpResponse != null && httpResponse.getContent() != null) {
                        httpResponse.getContent().close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpResponse = httpResponsePerformRequest;
                    if (httpResponse != null) {
                        try {
                            if (httpResponse.getContent() != null) {
                                httpResponse.getContent().close();
                            }
                        } catch (Throwable unused5) {
                        }
                    }
                    throw th;
                }
            } catch (MalformedURLException e7) {
                e = e7;
            } catch (SocketTimeoutException unused6) {
            } catch (IOException e8) {
                e = e8;
                r18 = listEmptyList;
                bArr = null;
            }
            if (httpResponse == null) {
                throw new com.bytedance.sdk.adnet.err.d(e, 601);
            }
            try {
                int statusCode2 = httpResponse.getStatusCode();
                o.c("Unexpected response code %d for %s", Integer.valueOf(statusCode2), request.getUrl());
                if (bArr != null) {
                    i iVar4 = new i(statusCode2, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, (List<Header>) r18);
                    if (statusCode2 == 401 || statusCode2 == 403) {
                        a("auth", request, new com.bytedance.sdk.adnet.err.a(iVar4));
                    } else {
                        if (statusCode2 >= 400 && statusCode2 <= 499) {
                            throw new com.bytedance.sdk.adnet.err.b(iVar4);
                        }
                        if (statusCode2 < 500 || statusCode2 > 599) {
                            throw new com.bytedance.sdk.adnet.err.f(iVar4);
                        }
                        if (!request.shouldRetryServerErrors()) {
                            throw new com.bytedance.sdk.adnet.err.f(iVar4);
                        }
                        a("server", request, new com.bytedance.sdk.adnet.err.f(iVar4));
                    }
                } else {
                    a("network", request, new com.bytedance.sdk.adnet.err.c(603));
                }
                if (httpResponse != null) {
                    try {
                        if (httpResponse.getContent() != null) {
                            httpResponse.getContent().close();
                        }
                    } catch (Throwable unused7) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (httpResponse != null) {
                    if (httpResponse.getContent() != null) {
                        httpResponse.getContent().close();
                    }
                }
                throw th;
            }
        }
        throw new IOException();
    }

    private void a(long j, Request<?> request, byte[] bArr, int i) {
        if (a || j > 3000) {
            Object[] objArr = new Object[5];
            objArr[0] = request;
            objArr[1] = Long.valueOf(j);
            objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : "null";
            objArr[3] = Integer.valueOf(i);
            objArr[4] = Integer.valueOf(request.getRetryPolicy().b());
            o.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
        }
    }

    private static void a(String str, Request<?> request, VAdError vAdError) throws VAdError {
        com.bytedance.sdk.adnet.face.d retryPolicy = request.getRetryPolicy();
        int timeoutMs = request.getTimeoutMs();
        try {
            retryPolicy.a(vAdError);
            request.addMarker(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(timeoutMs)));
        } catch (VAdError e) {
            request.addMarker(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(timeoutMs)));
            throw e;
        }
    }

    private Map<String, String> a(com.bytedance.sdk.adnet.face.a.C0052a c0052a) {
        if (c0052a == null) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        if (c0052a.c != null) {
            map.put("If-None-Match", c0052a.c);
        }
        if (c0052a.e > 0) {
            map.put("If-Modified-Since", com.bytedance.sdk.adnet.d.c.a(c0052a.e));
        }
        return map;
    }

    protected byte[] a(Request<?> request, HttpResponse httpResponse) throws IOException, com.bytedance.sdk.adnet.err.f {
        if (request instanceof com.bytedance.sdk.adnet.b.c) {
            return ((com.bytedance.sdk.adnet.b.c) request).a(httpResponse);
        }
        InputStream content = httpResponse.getContent();
        return content != null ? a(content, httpResponse.getContentLength()) : new byte[0];
    }

    private byte[] a(InputStream inputStream, int i) throws IOException, com.bytedance.sdk.adnet.err.f {
        c cVar = new c(this.c, i);
        try {
            if (inputStream == null) {
                throw new com.bytedance.sdk.adnet.err.f(606);
            }
            byte[] bArrA = this.c.a(1024);
            while (true) {
                int i2 = inputStream.read(bArrA);
                if (i2 == -1) {
                    break;
                }
                cVar.write(bArrA, 0, i2);
            }
            byte[] byteArray = cVar.toByteArray();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                    o.a("Error occurred when closing InputStream", new Object[0]);
                }
            }
            this.c.a(bArrA);
            cVar.close();
            return byteArray;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                    o.a("Error occurred when closing InputStream", new Object[0]);
                }
            }
            this.c.a((byte[]) null);
            cVar.close();
            throw th;
        }
    }

    private static List<Header> a(List<Header> list, com.bytedance.sdk.adnet.face.a.C0052a c0052a) {
        ArrayList arrayList = new ArrayList();
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (list != null && !list.isEmpty()) {
            for (Header header : list) {
                treeSet.add(header.getName());
                arrayList.add(header);
            }
        }
        if (c0052a != null) {
            if (c0052a.i != null) {
                if (!c0052a.i.isEmpty()) {
                    for (Header header2 : c0052a.i) {
                        if (!treeSet.contains(header2.getName())) {
                            arrayList.add(header2);
                        }
                    }
                }
            } else if (!c0052a.h.isEmpty()) {
                for (Map.Entry<String, String> entry : c0052a.h.entrySet()) {
                    if (!treeSet.contains(entry.getKey())) {
                        arrayList.add(new Header(entry.getKey(), entry.getValue()));
                    }
                }
            }
        }
        return arrayList;
    }
}
