package com.yandex.mobile.ads.impl;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class oe {
    public static int a(oc ocVar, byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        int i3 = 0;
        while (i3 < i2) {
            int iC = ocVar.c(bArr, i + i3, i2 - i3);
            if (iC == -1) {
                break;
            }
            i3 += iC;
        }
        return i3;
    }
}
