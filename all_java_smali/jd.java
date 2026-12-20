package com.tapjoy.internal;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface jd extends Closeable, Flushable {
    void a(it itVar, long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable, com.tapjoy.internal.je
    void close();

    void flush();
}
