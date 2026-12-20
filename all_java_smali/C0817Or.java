package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Or, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0817Or extends InputStream {
    public int A00;
    public long A01;
    public HR A02;
    public final Uri A03;
    public final HQ A04;

    public C0817Or(Uri uri, HQ hq) throws IOException {
        this.A04 = hq;
        this.A03 = uri;
        A00(0);
    }

    private void A00(int i) throws IOException {
        HR hr = this.A02;
        if (hr != null) {
            hr.close();
        }
        this.A02 = this.A04.A4C();
        this.A01 = (int) this.A02.ACf(new HV(this.A03, i, -1L, null));
    }

    @Override // java.io.InputStream
    public final int available() {
        return ((int) this.A01) - this.A00;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.A02.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        return read(new byte[1]);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.A02.read(bArr, i, i2);
        this.A00 += i3;
        return i3;
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        long j2 = this.A01 - ((long) this.A00);
        if (j2 <= 0) {
            return 0L;
        }
        if (j > j2) {
            j = j2;
        }
        this.A00 = (int) (((long) this.A00) + j);
        A00(this.A00);
        return j;
    }
}
