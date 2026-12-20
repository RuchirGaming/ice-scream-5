package com.my.target;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ft extends TextView {
    private final GradientDrawable iT;
    private int iU;

    public ft(Context context) {
        this(context, null);
    }

    public ft(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ft(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.iT = gradientDrawable;
        gradientDrawable.setStroke(0, -13421773);
        this.iT.setColor(0);
        this.iU = (int) TypedValue.applyDimension(1, 2.0f, context.getResources().getDisplayMetrics());
    }

    public void a(int i, int i2, int i3) {
        this.iT.setStroke(i, i2);
        this.iT.setCornerRadius(i3);
        invalidate();
    }

    public void e(int i, int i2) {
        a(i, i2, 0);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        this.iT.setBounds(getPaddingLeft() - this.iU, getPaddingTop(), getWidth(), getHeight());
        this.iT.draw(canvas);
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getMeasuredWidth() + (this.iU * 2), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.iT.setColor(i);
        invalidate();
    }
}
