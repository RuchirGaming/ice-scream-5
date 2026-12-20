package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gd extends ViewGroup {
    private final TextView jD;
    private final ft jE;
    private final int jF;
    private final int jG;

    public gd(Context context) {
        super(context);
        io ioVarAe = io.ae(context);
        this.jD = new TextView(context);
        ft ftVar = new ft(context);
        this.jE = ftVar;
        ftVar.setLines(1);
        this.jD.setTextSize(2, 18.0f);
        this.jD.setEllipsize(TextUtils.TruncateAt.END);
        this.jD.setMaxLines(1);
        this.jD.setTextColor(-1);
        this.jF = ioVarAe.L(4);
        this.jG = ioVarAe.L(2);
        io.a(this.jD, "title_text");
        io.a(this.jE, "age_bordering");
        addView(this.jD);
        addView(this.jE);
    }

    public TextView getLeftText() {
        return this.jD;
    }

    public ft getRightBorderedView() {
        return this.jE;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.jD.getMeasuredWidth();
        int measuredHeight = this.jD.getMeasuredHeight();
        int measuredWidth2 = this.jE.getMeasuredWidth();
        int measuredHeight2 = this.jE.getMeasuredHeight();
        int measuredHeight3 = getMeasuredHeight();
        int i5 = (measuredHeight3 - measuredHeight) / 2;
        int i6 = (measuredHeight3 - measuredHeight2) / 2;
        int i7 = this.jF + measuredWidth;
        this.jD.layout(0, i5, measuredWidth, measuredHeight + i5);
        this.jE.layout(i7, i6, measuredWidth2 + i7, measuredHeight2 + i6);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.jE.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2 - (this.jG * 2), Integer.MIN_VALUE));
        int i3 = size / 2;
        if (this.jE.getMeasuredWidth() > i3) {
            this.jE.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2 - (this.jG * 2), Integer.MIN_VALUE));
        }
        this.jD.measure(View.MeasureSpec.makeMeasureSpec((size - this.jE.getMeasuredWidth()) - this.jF, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2 - (this.jG * 2), Integer.MIN_VALUE));
        setMeasuredDimension(this.jD.getMeasuredWidth() + this.jE.getMeasuredWidth() + this.jF, Math.max(this.jD.getMeasuredHeight(), this.jE.getMeasuredHeight()));
    }
}
