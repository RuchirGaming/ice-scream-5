package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class RoundFrameLayout extends FrameLayout {
    private Path a;
    private Paint b;
    private RectF c;
    private float[] d;

    public RoundFrameLayout(Context context) {
        this(context, null);
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Path();
        this.c = new RectF();
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        this.b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.d = new float[8];
    }

    public void a(float f, float f2, float f3, float f4) {
        float[] fArr = this.d;
        fArr[0] = f;
        fArr[1] = f;
        fArr[2] = f2;
        fArr[3] = f2;
        fArr[4] = f4;
        fArr[5] = f4;
        fArr[6] = f3;
        fArr[7] = f3;
        postInvalidate();
    }

    public void setRadius(float f) {
        Arrays.fill(this.d, f);
        postInvalidate();
    }

    public void setTopLeftRadius(float f) {
        float[] fArr = this.d;
        fArr[0] = f;
        fArr[1] = f;
        postInvalidate();
    }

    public void setTopRightRadius(float f) {
        float[] fArr = this.d;
        fArr[2] = f;
        fArr[3] = f;
        postInvalidate();
    }

    public void setBottomRightRadius(float f) {
        float[] fArr = this.d;
        fArr[5] = f;
        fArr[6] = f;
        postInvalidate();
    }

    public void setBottomLeftRadius(float f) {
        float[] fArr = this.d;
        fArr[6] = f;
        fArr[7] = f;
        postInvalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c.set(0.0f, 0.0f, i, i2);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 28) {
            canvas.save();
            canvas.clipPath(a());
            super.draw(canvas);
        } else {
            canvas.saveLayer(this.c, null, 31);
            super.draw(canvas);
            canvas.drawPath(a(), this.b);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 28) {
            canvas.save();
            canvas.clipPath(a());
            super.dispatchDraw(canvas);
        } else {
            canvas.saveLayer(this.c, null, 31);
            super.dispatchDraw(canvas);
            canvas.drawPath(a(), this.b);
        }
        canvas.restore();
    }

    private Path a() {
        this.a.reset();
        this.a.addRoundRect(this.c, this.d, Path.Direction.CW);
        return this.a;
    }
}
