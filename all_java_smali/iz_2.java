package com.tapjoy.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class iz implements iv {
    public final it a = new it();
    public final je b;
    boolean c;

    iz(je jeVar) {
        if (jeVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.b = jeVar;
    }

    @Override // com.tapjoy.internal.je
    public final long b(it itVar, long j) {
        if (itVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (this.a.b == 0 && this.b.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.a.b(itVar, Math.min(j, this.a.b));
    }

    @Override // com.tapjoy.internal.iv
    public final boolean b() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        return this.a.b() && this.b.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // com.tapjoy.internal.iv
    public final byte d() throws EOFException {
        a(1L);
        return this.a.d();
    }

    @Override // com.tapjoy.internal.iv
    public final iw b(long j) throws EOFException {
        a(j);
        return this.a.b(j);
    }

    @Override // com.tapjoy.internal.iv
    public final String c(long j) throws EOFException {
        a(j);
        return this.a.c(j);
    }

    @Override // com.tapjoy.internal.iv
    public final int f() throws EOFException {
        a(4L);
        return jg.a(this.a.e());
    }

    @Override // com.tapjoy.internal.iv
    public final long g() throws EOFException {
        a(8L);
        return this.a.g();
    }

    @Override // com.tapjoy.internal.iv
    public final void d(long j) throws EOFException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            if (this.a.b == 0 && this.b.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.a.b);
            this.a.d(jMin);
            j -= jMin;
        }
    }

    @Override // com.tapjoy.internal.je, java.lang.AutoCloseable
    public final void close() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.close();
        it itVar = this.a;
        try {
            itVar.d(itVar.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final String toString() {
        return "buffer(" + this.b + ")";
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    @Override // com.tapjoy.internal.iv
    public final void a(long j) throws EOFException {
        boolean z;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (this.a.b < j) {
            if (this.b.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                z = false;
                if (z) {
                    throw new EOFException();
                }
            }
        }
        z = true;
        if (z) {
            throw new EOFException();
        }
    }
}
