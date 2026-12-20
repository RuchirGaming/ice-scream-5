package com.yodo1.nohttp;

import com.yodo1.nohttp.able.Cancelable;
import java.io.OutputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public interface Binary extends Cancelable {
    String getFileName();

    long getLength();

    String getMimeType();

    void onWriteBinary(OutputStream outputStream);
}
