package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fo extends gc {
    private int iE;

    public fo(Context context) {
        this(context, null);
    }

    public fo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public fo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.iE = -1;
        this.iE = io.c(20, context);
    }

    @Override // com.my.target.gc, android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.iE >= 0) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setFixedHeight(int i) {
        this.iE = i;
    }

    @Override // com.my.target.gc, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        int paddingTop;
        int width;
        int i = this.iE;
        int height = 0;
        if (i >= 0) {
            paddingTop = (i - getPaddingTop()) - getPaddingBottom();
            if (paddingTop < 0) {
                paddingTop = 0;
            }
        } else {
            paddingTop = -1;
        }
        if (paddingTop >= 0) {
            if (bitmap != null) {
                width = bitmap.getWidth();
                height = bitmap.getHeight();
            } else {
                width = 0;
            }
            setMeasuredDimension(((int) (paddingTop * (height > 0 ? width / height : 0.0f))) + getPaddingLeft() + getPaddingRight(), this.iE);
        }
        super.setImageBitmap(bitmap);
    }
}
