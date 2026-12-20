package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class qd {
    private final qe a = new qe();
    private final yk b = new yk(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    private int c = -1;
    private int d;
    private boolean e;

    qd() {
    }

    public final void a() {
        this.a.a();
        this.b.a();
        this.c = -1;
        this.e = false;
    }

    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        int i;
        xu.b(ocVar != null);
        if (this.e) {
            this.e = false;
            this.b.a();
        }
        while (!this.e) {
            if (this.c < 0) {
                if (!this.a.a(ocVar, true)) {
                    return false;
                }
                int iA = this.a.h;
                if ((this.a.b & 1) == 1 && this.b.c() == 0) {
                    iA += a(0);
                    i = this.d + 0;
                } else {
                    i = 0;
                }
                ocVar.b(iA);
                this.c = i;
            }
            int iA2 = a(this.c);
            int i2 = this.c + this.d;
            if (iA2 > 0) {
                if (this.b.a.length < this.b.c() + iA2) {
                    yk ykVar = this.b;
                    ykVar.a = Arrays.copyOf(ykVar.a, this.b.c() + iA2);
                }
                ocVar.b(this.b.a, this.b.c(), iA2);
                yk ykVar2 = this.b;
                ykVar2.b(ykVar2.c() + iA2);
                this.e = this.a.j[i2 + (-1)] != 255;
            }
            if (i2 == this.a.g) {
                i2 = -1;
            }
            this.c = i2;
        }
        return true;
    }

    public final qe b() {
        return this.a;
    }

    public final yk c() {
        return this.b;
    }

    public final void d() {
        if (this.b.a.length == 65025) {
            return;
        }
        yk ykVar = this.b;
        ykVar.a = Arrays.copyOf(ykVar.a, Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, this.b.c()));
    }

    private int a(int i) {
        int i2 = 0;
        this.d = 0;
        while (this.d + i < this.a.g) {
            int[] iArr = this.a.j;
            int i3 = this.d;
            this.d = i3 + 1;
            int i4 = iArr[i3 + i];
            i2 += i4;
            if (i4 != 255) {
                break;
            }
        }
        return i2;
    }
}
