package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface Transformation {
    String key();

    Bitmap transform(Bitmap bitmap);
}
