package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aou {
    public static Bitmap a(Bitmap bitmap) {
        try {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * 0.1f), Math.round(bitmap.getHeight() * 0.1f), false);
            int i = 1;
            Bitmap bitmapCopy = bitmapCreateScaledBitmap.copy(bitmapCreateScaledBitmap.getConfig(), true);
            int width = bitmapCopy.getWidth();
            int height = bitmapCopy.getHeight();
            int i2 = width * height;
            int[] iArr = new int[i2];
            bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
            int i3 = width - 1;
            int i4 = height - 1;
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            int[] iArr4 = new int[i2];
            int[] iArr5 = new int[Math.max(width, height)];
            int[] iArr6 = new int[1024];
            for (int i5 = 0; i5 < 1024; i5++) {
                iArr6[i5] = i5 / 4;
            }
            int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) int.class, 3, 3);
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (i6 < height) {
                int i9 = -1;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                while (i9 <= i) {
                    int i19 = iArr[i7 + Math.min(i3, Math.max(i9, 0))];
                    int i20 = i9 + 1;
                    int[] iArr8 = iArr7[i20];
                    iArr8[0] = (i19 & 16711680) >> 16;
                    iArr8[1] = (i19 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                    iArr8[2] = i19 & 255;
                    int iAbs = 2 - StrictMath.abs(i9);
                    i10 += iArr8[0] * iAbs;
                    i11 += iArr8[1] * iAbs;
                    i12 += iArr8[2] * iAbs;
                    if (i9 > 0) {
                        i14 += iArr8[0];
                        i16 += iArr8[1];
                        i18 += iArr8[2];
                    } else {
                        i13 += iArr8[0];
                        i15 += iArr8[1];
                        i17 += iArr8[2];
                    }
                    i9 = i20;
                    i = 1;
                }
                int i21 = 0;
                int i22 = 1;
                while (i21 < width) {
                    iArr2[i7] = iArr6[i10];
                    iArr3[i7] = iArr6[i11];
                    iArr4[i7] = iArr6[i12];
                    int i23 = i10 - i13;
                    int i24 = i11 - i15;
                    int i25 = i12 - i17;
                    int[] iArr9 = iArr7[((i22 - 1) + 3) % 3];
                    int i26 = i13 - iArr9[0];
                    int i27 = i15 - iArr9[1];
                    int i28 = i17 - iArr9[2];
                    if (i6 == 0) {
                        iArr5[i21] = Math.min(i21 + 1 + 1, i3);
                    }
                    int i29 = iArr[i8 + iArr5[i21]];
                    iArr9[0] = (i29 & 16711680) >> 16;
                    iArr9[1] = (i29 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                    iArr9[2] = i29 & 255;
                    int i30 = i14 + iArr9[0];
                    int i31 = i16 + iArr9[1];
                    int i32 = i18 + iArr9[2];
                    i10 = i23 + i30;
                    i11 = i24 + i31;
                    i12 = i25 + i32;
                    i22 = (i22 + 1) % 3;
                    int[] iArr10 = iArr7[i22 % 3];
                    i13 = i26 + iArr10[0];
                    i15 = i27 + iArr10[1];
                    i17 = i28 + iArr10[2];
                    i14 = i30 - iArr10[0];
                    i16 = i31 - iArr10[1];
                    i18 = i32 - iArr10[2];
                    i7++;
                    i21++;
                    bitmapCopy = bitmapCopy;
                }
                i8 += width;
                i6++;
                i = 1;
            }
            Bitmap bitmap2 = bitmapCopy;
            int i33 = 0;
            while (i33 < width) {
                int i34 = width * (-1);
                int[] iArr11 = iArr5;
                int[] iArr12 = iArr6;
                int i35 = 0;
                int i36 = 0;
                int i37 = 0;
                int i38 = -1;
                int i39 = 0;
                int i40 = 0;
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                int i44 = 0;
                for (int i45 = 1; i38 <= i45; i45 = 1) {
                    int iMax = Math.max(0, i34) + i33;
                    int i46 = i38 + 1;
                    int[] iArr13 = iArr7[i46];
                    iArr13[0] = iArr2[iMax];
                    iArr13[1] = iArr3[iMax];
                    iArr13[2] = iArr4[iMax];
                    int iAbs2 = 2 - StrictMath.abs(i38);
                    i35 += iArr2[iMax] * iAbs2;
                    i36 += iArr3[iMax] * iAbs2;
                    i37 += iArr4[iMax] * iAbs2;
                    if (i38 > 0) {
                        i40 += iArr13[0];
                        i42 += iArr13[1];
                        i44 += iArr13[2];
                    } else {
                        i39 += iArr13[0];
                        i41 += iArr13[1];
                        i43 += iArr13[2];
                    }
                    if (i38 < i4) {
                        i34 += width;
                    }
                    i38 = i46;
                }
                int i47 = i33;
                int i48 = 0;
                int i49 = 1;
                while (i48 < height) {
                    iArr[i47] = (iArr[i47] & ViewCompat.MEASURED_STATE_MASK) | (iArr12[i35] << 16) | (iArr12[i36] << 8) | iArr12[i37];
                    int i50 = i35 - i39;
                    int i51 = i36 - i41;
                    int i52 = i37 - i43;
                    int[] iArr14 = iArr7[((i49 - 1) + 3) % 3];
                    int i53 = i39 - iArr14[0];
                    int i54 = i41 - iArr14[1];
                    int i55 = i43 - iArr14[2];
                    if (i33 == 0) {
                        iArr11[i48] = Math.min(i48 + 2, i4) * width;
                    }
                    int i56 = iArr11[i48] + i33;
                    iArr14[0] = iArr2[i56];
                    iArr14[1] = iArr3[i56];
                    iArr14[2] = iArr4[i56];
                    int i57 = i40 + iArr14[0];
                    int i58 = i42 + iArr14[1];
                    int i59 = i44 + iArr14[2];
                    i35 = i50 + i57;
                    i36 = i51 + i58;
                    i37 = i52 + i59;
                    i49 = (i49 + 1) % 3;
                    int[] iArr15 = iArr7[i49];
                    i39 = i53 + iArr15[0];
                    i41 = i54 + iArr15[1];
                    i43 = i55 + iArr15[2];
                    i40 = i57 - iArr15[0];
                    i42 = i58 - iArr15[1];
                    i44 = i59 - iArr15[2];
                    i47 += width;
                    i48++;
                    height = height;
                }
                i33++;
                iArr5 = iArr11;
                iArr6 = iArr12;
                height = height;
            }
            bitmap2.setPixels(iArr, 0, width, 0, 0, width, height);
            return bitmap2;
        } catch (Throwable unused) {
            return bitmap;
        }
    }
}
