package com.tapjoy.internal;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bz implements by {
    private final String a;
    private final URL b;

    public bz(String str, URL url) {
        this.a = str;
        this.b = url;
    }

    @Override // com.tapjoy.internal.by
    public final <Result> Result a(bv<Result> bvVar) throws IOException {
        URL url = new URL(this.b, bvVar.c());
        String strB = bvVar.b();
        if ("GET".equals(strB) || "DELETE".equals(strB)) {
            Map<String, Object> mapE = bvVar.e();
            if (!mapE.isEmpty()) {
                url = new URL(url, url.getPath() + "?" + fl.a(mapE));
            }
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) fk.a(url);
        httpURLConnection.setRequestMethod(strB);
        httpURLConnection.setRequestProperty("User-Agent", this.a);
        for (Map.Entry<String, Object> entry : bvVar.a().entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue().toString());
        }
        if (!"GET".equals(strB) && !"DELETE".equals(strB)) {
            if ("POST".equals(strB) || "PUT".equals(strB)) {
                String strD = bvVar.d();
                if (strD == null) {
                    fl.a(httpURLConnection, "application/x-www-form-urlencoded", fl.a(bvVar.e()), jo.c);
                } else if ("application/json".equals(strD)) {
                    fl.a(httpURLConnection, "application/json; charset=utf-8", bc.a((Object) bvVar.e()), jo.c);
                } else {
                    throw new IllegalArgumentException("Unknown content type: ".concat(String.valueOf(strD)));
                }
            } else {
                throw new IllegalArgumentException("Unknown method: ".concat(String.valueOf(strB)));
            }
        }
        httpURLConnection.connect();
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode != 200 && responseCode != 201 && responseCode != 409) {
            throw new IOException("Unexpected status code: " + httpURLConnection.getResponseCode());
        }
        InputStream inputStream = httpURLConnection.getInputStream();
        URI uri = null;
        try {
            try {
                uri = httpURLConnection.getURL().toURI();
            } catch (URISyntaxException unused) {
            }
            return bvVar.a(uri, inputStream);
        } finally {
            inputStream.close();
        }
    }
}
