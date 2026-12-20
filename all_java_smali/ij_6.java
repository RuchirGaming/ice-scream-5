package com.tapjoy.internal;

import android.graphics.Bitmap;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class ij implements ie.a {
    ij() {
    }

    @Override // com.tapjoy.internal.ie.a
    @Nonnull
    public final Bitmap a(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.tapjoy.internal.ie.a
    public final byte[] a(int i) {
        return new byte[i];
    }

    @Override // com.tapjoy.internal.ie.a
    public final int[] b(int i) {
        return new int[i];
    }
}
