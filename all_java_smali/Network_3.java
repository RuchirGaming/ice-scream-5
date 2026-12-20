package com.yodo1.nohttp;

import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public interface Network extends Closeable {
    OutputStream getOutputStream();

    int getResponseCode();

    Map<String, List<String>> getResponseHeaders();

    InputStream getServerStream(int i, Headers headers);
}
