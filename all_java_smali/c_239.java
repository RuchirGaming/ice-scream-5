package com.bytedance.sdk.a.b;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class c implements Closeable, Flushable {
    final com.bytedance.sdk.a.b.a.a.e a;
    final com.bytedance.sdk.a.b.a.a.d b;

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }
}
