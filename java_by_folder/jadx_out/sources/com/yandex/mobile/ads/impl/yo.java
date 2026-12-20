package com.yandex.mobile.ads.impl;

import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yo extends BufferedOutputStream {
    private boolean a;

    public yo(OutputStream outputStream) {
        super(outputStream);
    }

    public yo(OutputStream outputStream, int i) {
        super(outputStream, i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.a = true;
        flush();
        th = null;
        try {
            this.out.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        if (th != null) {
            yw.a(th);
        }
    }

    public final void a(OutputStream outputStream) {
        xu.b(this.a);
        this.out = outputStream;
        this.count = 0;
        this.a = false;
    }
}
