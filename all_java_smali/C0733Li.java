package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0733Li implements Closeable {

    @Nullable
    public C0732Lh A00;
    public boolean A01;
    public final C0731Lg A02;
    public final Runnable A03;

    public C0733Li(long j, Runnable runnable) {
        this.A02 = new C0731Lg(j);
        this.A02.A02();
        this.A03 = runnable;
        this.A01 = false;
    }

    private final synchronized void A03() {
        if (this.A00 == null && !this.A01) {
            this.A00 = new C0732Lh(this);
        }
    }

    public final C0731Lg A04() {
        return this.A02;
    }

    public final synchronized void A05() {
        if (this.A01) {
            return;
        }
        if (this.A00 == null) {
            this.A00 = new C0732Lh(this);
        }
        this.A00.A00();
    }

    public final synchronized void A06() {
        if (this.A02.A05() && !this.A01) {
            A03();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        C0732Lh c0732Lh;
        synchronized (this) {
            this.A01 = true;
            c0732Lh = this.A00;
        }
        if (c0732Lh != null) {
            c0732Lh.close();
        }
    }
}
