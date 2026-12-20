package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ash extends arm<Bitmap> {
    private static final Object f = new Object();
    private final aro.b<Bitmap> a;
    private final Bitmap.Config b;
    private final int c;
    private final int d;
    private ImageView.ScaleType e;

    @Override // com.yandex.mobile.ads.impl.arm
    protected final /* synthetic */ void b(Bitmap bitmap) {
        this.a.a(bitmap);
    }

    public ash(String str, aro.b<Bitmap> bVar, int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, aro.a aVar) {
        super(0, str, aVar);
        a((arq) new arh(1000, 2, 2.0f));
        this.a = bVar;
        this.b = config;
        this.c = i;
        this.d = i2;
        this.e = scaleType;
    }

    @Override // com.yandex.mobile.ads.impl.arm
    public final arm.a o() {
        return arm.a.LOW;
    }

    private static int a(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i == 0 ? i3 : i;
        }
        if (i == 0) {
            double d = i2;
            double d2 = i4;
            Double.isNaN(d);
            Double.isNaN(d2);
            double d3 = i3;
            Double.isNaN(d3);
            return (int) (d3 * (d / d2));
        }
        if (i2 == 0) {
            return i;
        }
        double d4 = i4;
        double d5 = i3;
        Double.isNaN(d4);
        Double.isNaN(d5);
        double d6 = d4 / d5;
        if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            double d7 = i;
            Double.isNaN(d7);
            double d8 = i2;
            if (d7 * d6 >= d8) {
                return i;
            }
            Double.isNaN(d8);
            return (int) (d8 / d6);
        }
        double d9 = i;
        Double.isNaN(d9);
        double d10 = i2;
        if (d9 * d6 <= d10) {
            return i;
        }
        Double.isNaN(d10);
        return (int) (d10 / d6);
    }

    @Override // com.yandex.mobile.ads.impl.arm
    protected final aro<Bitmap> a_(arl arlVar) {
        Bitmap bitmapDecodeByteArray;
        aro<Bitmap> aroVarA;
        synchronized (f) {
            try {
                try {
                    byte[] bArr = arlVar.b;
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    if (this.c == 0 && this.d == 0) {
                        options.inPreferredConfig = this.b;
                        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                    } else {
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                        int i = options.outWidth;
                        int i2 = options.outHeight;
                        int iA = a(this.c, this.d, i, i2, this.e);
                        int iA2 = a(this.d, this.c, i2, i, this.e);
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = a(i, i2, iA, iA2);
                        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                        if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iA || bitmapDecodeByteArray.getHeight() > iA2)) {
                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iA, iA2, true);
                            bitmapDecodeByteArray.recycle();
                            bitmapDecodeByteArray = bitmapCreateScaledBitmap;
                        }
                    }
                    if (bitmapDecodeByteArray == null) {
                        aroVarA = aro.a(new arw(arlVar));
                    } else {
                        aroVarA = aro.a(bitmapDecodeByteArray, asd.a(arlVar));
                    }
                } catch (OutOfMemoryError e) {
                    arr.c("Caught OOM for %d byte image, url=%s", Integer.valueOf(arlVar.b.length), b());
                    return aro.a(new arw(e));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aroVarA;
    }

    private static int a(int i, int i2, int i3, int i4) {
        double d = i;
        double d2 = i3;
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = i2;
        double d4 = i4;
        Double.isNaN(d3);
        Double.isNaN(d4);
        double dMin = Math.min(d / d2, d3 / d4);
        float f2 = 1.0f;
        while (true) {
            float f3 = 2.0f * f2;
            if (f3 > dMin) {
                return (int) f2;
            }
            f2 = f3;
        }
    }
}
