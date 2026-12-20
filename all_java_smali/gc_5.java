package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.my.target.common.models.ImageData;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gc extends ImageView {
    private Bitmap bitmap;
    private int maxHeight;
    private int maxWidth;
    private int placeholderHeight;
    private int placeholderWidth;

    public gc(Context context) {
        super(context);
        dj();
    }

    public gc(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        dj();
    }

    private void dj() {
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        setAdjustViewBounds(true);
    }

    public void b(Bitmap bitmap, boolean z) {
        if (!z) {
            setImageBitmap(bitmap);
            return;
        }
        setAlpha(0.0f);
        setImageBitmap(bitmap);
        animate().alpha(1.0f).setDuration(300L);
    }

    public void h(int i, int i2) {
        this.placeholderWidth = i;
        this.placeholderHeight = i2;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        int width;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int height = this.placeholderHeight;
        if (height == 0 || (width = this.placeholderWidth) == 0) {
            Bitmap bitmap = this.bitmap;
            if (bitmap == null) {
                setMeasuredDimension(0, 0);
                return;
            } else {
                width = bitmap.getWidth();
                height = this.bitmap.getHeight();
            }
        }
        if (width <= 0 || height <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        float f = width;
        float f2 = height;
        float f3 = f / f2;
        int i3 = this.maxHeight;
        if (i3 > 0) {
            size2 = Math.min(i3, size2);
        }
        int i4 = this.maxWidth;
        if (i4 > 0) {
            size = Math.min(i4, size);
        }
        if (mode == 1073741824 && mode2 == 1073741824) {
            setMeasuredDimension(size, size2);
            return;
        }
        if (mode != 0 || mode2 != 0) {
            if (mode == 0) {
                width = (int) (size2 * f3);
            } else {
                if (mode2 == 0) {
                    height = (int) (size / f3);
                } else {
                    float f4 = size;
                    float f5 = f4 / f;
                    float f6 = size2;
                    if (Math.min(f5, f6 / f2) != f5 || f3 <= 0.0f) {
                        width = (int) (f6 * f3);
                    } else {
                        height = (int) (f4 / f3);
                    }
                }
                width = size;
            }
            height = size2;
        }
        setMeasuredDimension(width, height);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
        super.setImageBitmap(bitmap);
    }

    public void setImageData(ImageData imageData) {
        Bitmap bitmap;
        if (imageData == null) {
            this.placeholderHeight = 0;
            this.placeholderWidth = 0;
            bitmap = null;
        } else {
            this.placeholderHeight = imageData.getHeight();
            this.placeholderWidth = imageData.getWidth();
            bitmap = imageData.getBitmap();
        }
        setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setMaxHeight(int i) {
        this.maxHeight = i;
    }

    @Override // android.widget.ImageView
    public void setMaxWidth(int i) {
        this.maxWidth = i;
    }
}
