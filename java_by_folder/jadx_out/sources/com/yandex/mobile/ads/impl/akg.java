package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.internal.view.SupportMenu;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class akg extends FrameLayout {
    private final fe a;
    private final Paint b;
    private final fw c;
    private int d;

    public akg(Context context, fe feVar) {
        super(context);
        this.a = feVar;
        this.b = new Paint();
        this.c = new fv();
        int iA = fe.a(context, 1.0f);
        this.d = fe.a(context, 0.5f);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setStrokeWidth(iA);
        this.b.setColor(SupportMenu.CATEGORY_MASK);
        setClickable(false);
        setFocusable(false);
        setWillNotDraw(false);
    }

    public final void setColor(int i) {
        if (this.b.getColor() != i) {
            this.b.setColor(i);
            requestLayout();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int i, int i2) {
        fw.a aVarA = this.c.a(i, i2);
        super.onMeasure(aVarA.a, aVarA.b);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Object parent = getParent();
        if (parent instanceof View) {
            View view = (View) parent;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            setLeft(0);
            setTop(0);
            setRight(measuredWidth);
            setBottom(measuredHeight);
            super.onLayout(z, 0, 0, measuredWidth, measuredHeight);
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.d;
        canvas.drawRect(i, i, getWidth() - this.d, getHeight() - this.d, this.b);
    }
}
