package com.yandex.mobile.ads.impl;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ti implements wi {
    private final wi a;
    private final int b;
    private final a c;
    private final byte[] d;
    private int e;

    public interface a {
        void a(yk ykVar);
    }

    public ti(wi wiVar, int i, a aVar) {
        xu.a(i > 0);
        this.a = wiVar;
        this.b = i;
        this.c = aVar;
        this.d = new byte[1];
        this.e = i;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final void a(wz wzVar) {
        this.a.a(wzVar);
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final long a(wk wkVar) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final int a(byte[] bArr, int i, int i2) throws IOException {
        if (this.e == 0) {
            boolean z = true;
            if (this.a.a(this.d, 0, 1) == -1) {
                z = false;
                break;
            }
            int i3 = (this.d[0] & 255) << 4;
            if (i3 != 0) {
                byte[] bArr2 = new byte[i3];
                int i4 = i3;
                int i5 = 0;
                while (true) {
                    if (i4 > 0) {
                        int iA = this.a.a(bArr2, i5, i4);
                        if (iA == -1) {
                            z = false;
                            break;
                        }
                        i5 += iA;
                        i4 -= iA;
                    } else {
                        while (i3 > 0 && bArr2[i3 - 1] == 0) {
                            i3--;
                        }
                        if (i3 <= 0) {
                            break;
                        }
                        this.c.a(new yk(bArr2, i3));
                        break;
                    }
                }
            }
            if (!z) {
                return -1;
            }
            this.e = this.b;
        }
        int iA2 = this.a.a(bArr, i, Math.min(this.e, i2));
        if (iA2 != -1) {
            this.e -= iA2;
        }
        return iA2;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final Uri a() {
        return this.a.a();
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final Map<String, List<String>> b() {
        return this.a.b();
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final void c() throws IOException {
        throw new UnsupportedOperationException();
    }
}
