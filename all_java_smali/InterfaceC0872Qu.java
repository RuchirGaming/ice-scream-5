package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public interface InterfaceC0872Qu {
    boolean AAY(C0870Qs c0870Qs);

    HttpURLConnection ACi(String str, Proxy proxy) throws IOException;

    InputStream ACj(HttpURLConnection httpURLConnection) throws IOException;

    OutputStream ACk(HttpURLConnection httpURLConnection) throws IOException;

    void AD0(HttpURLConnection httpURLConnection, EnumC0868Qq enumC0868Qq, String str) throws IOException;

    byte[] ADK(InputStream inputStream) throws IOException;

    void AFX(OutputStream outputStream, byte[] bArr) throws IOException;
}
