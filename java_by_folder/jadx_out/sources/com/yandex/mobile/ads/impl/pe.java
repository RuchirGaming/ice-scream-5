package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class pe {
    private final yk a = new yk(8);
    private int b;

    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        long jD = ocVar.d();
        long j = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        if (jD != -1 && jD <= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            j = jD;
        }
        int i = (int) j;
        ocVar.d(this.a.a, 0, 4);
        long jM = this.a.m();
        this.b = 4;
        while (jM != 440786851) {
            int i2 = this.b + 1;
            this.b = i2;
            if (i2 == i) {
                return false;
            }
            ocVar.d(this.a.a, 0, 1);
            jM = ((jM << 8) & (-256)) | ((long) (this.a.a[0] & 255));
        }
        long jB = b(ocVar);
        long j2 = this.b;
        if (jB != Long.MIN_VALUE && (jD == -1 || j2 + jB < jD)) {
            while (true) {
                int i3 = this.b;
                long j3 = j2 + jB;
                if (i3 < j3) {
                    if (b(ocVar) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jB2 = b(ocVar);
                    if (jB2 < 0 || jB2 > 2147483647L) {
                        return false;
                    }
                    if (jB2 != 0) {
                        int i4 = (int) jB2;
                        ocVar.c(i4);
                        this.b += i4;
                    }
                } else if (i3 == j3) {
                    return true;
                }
            }
        }
        return false;
    }

    private long b(oc ocVar) throws InterruptedException, IOException {
        int i = 0;
        ocVar.d(this.a.a, 0, 1);
        int i2 = this.a.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (i3 ^ (-1));
        ocVar.d(this.a.a, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.a.a[i] & 255) + (i5 << 8);
        }
        this.b += i4 + 1;
        return i5;
    }
}
