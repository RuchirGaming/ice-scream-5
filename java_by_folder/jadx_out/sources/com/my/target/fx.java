package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fx extends View {
    private final float density;
    private final Paint jm;
    private final ColorFilter jn;
    private Bitmap jo;
    private int jp;
    private int jq;
    private final int padding;
    private final Rect rect;

    public fx(Context context) {
        super(context);
        Paint paint = new Paint();
        this.jm = paint;
        paint.setFilterBitmap(true);
        this.density = context.getResources().getDisplayMetrics().density;
        this.padding = io.c(10, context);
        this.rect = new Rect();
        this.jn = new LightingColorFilter(-3355444, 1);
    }

    public void a(Bitmap bitmap, boolean z) {
        int width;
        this.jo = bitmap;
        if (bitmap != null) {
            if (z) {
                float f = this.density > 1.0f ? 2.0f : 1.0f;
                this.jq = (int) ((this.jo.getHeight() / f) * this.density);
                width = (int) ((this.jo.getWidth() / f) * this.density);
            } else {
                this.jp = bitmap.getWidth();
                this.jq = this.jo.getHeight();
            }
            int i = this.jp;
            int i2 = this.padding;
            setMeasuredDimension(i + (i2 * 2), this.jq + (i2 * 2));
            requestLayout();
        }
        width = 0;
        this.jq = 0;
        this.jp = width;
        int i3 = this.jp;
        int i4 = this.padding;
        setMeasuredDimension(i3 + (i4 * 2), this.jq + (i4 * 2));
        requestLayout();
    }

    public int getPadding() {
        return this.padding;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.jo != null) {
            this.rect.left = this.padding;
            this.rect.top = this.padding;
            this.rect.right = this.jp + this.padding;
            this.rect.bottom = this.jq + this.padding;
            canvas.drawBitmap(this.jo, (Rect) null, this.rect, this.jm);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Paint paint;
        ColorFilter colorFilter;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 3) {
                    return super.onTouchEvent(motionEvent);
                }
            } else if (motionEvent.getX() >= 0.0f && motionEvent.getX() <= getMeasuredWidth() && motionEvent.getY() >= 0.0f && motionEvent.getY() <= getMeasuredHeight()) {
                performClick();
            }
            paint = this.jm;
            colorFilter = null;
        } else {
            paint = this.jm;
            colorFilter = this.jn;
        }
        paint.setColorFilter(colorFilter);
        invalidate();
        return true;
    }
}
