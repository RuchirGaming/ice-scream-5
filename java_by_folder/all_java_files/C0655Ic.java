package com.facebook.ads.redexgen.X;

import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ic, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0655Ic extends BufferedOutputStream {
    public boolean A00;

    public C0655Ic(OutputStream outputStream) {
        super(outputStream);
    }

    public C0655Ic(OutputStream outputStream, int i) {
        super(outputStream, i);
    }

    public final void A00(OutputStream outputStream) {
        I6.A04(this.A00);
        this.out = outputStream;
        this.count = 0;
        this.A00 = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.A00 = true;
        Throwable th = null;
        try {
            flush();
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.out.close();
        } catch (Throwable e) {
            if (th == null) {
                th = e;
            }
        }
        if (th != null) {
            C0664Il.A0Y(th);
        }
    }
}
