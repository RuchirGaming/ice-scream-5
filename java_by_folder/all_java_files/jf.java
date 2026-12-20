package com.tapjoy.internal;

import java.io.InterruptedIOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class jf {
    public static final jf a = new jf() { // from class: com.tapjoy.internal.jf.1
        @Override // com.tapjoy.internal.jf
        public final void a() {
        }
    };
    private boolean b;
    private long c;

    public void a() throws InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.b && this.c - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}
