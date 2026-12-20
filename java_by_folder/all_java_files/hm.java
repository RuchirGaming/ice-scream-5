package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hm extends hk {
    public hm(View view, View view2, hj.a aVar, View view3, ho hoVar, Context context) {
        super(view, view2, aVar, view3, hoVar, context);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0191  */
    private void e(int i, int i2, int i3, int i4) {
        int top;
        TextView textView;
        io.b(this.ni, i2, i);
        io.a(this.ctaButton, 0, (i4 - this.padding) - this.ctaButton.getMeasuredHeight(), i3, i4 - this.padding);
        io.a(this.imageView, i, i2, i3, i4);
        int measuredHeight = this.descriptionTextView.getMeasuredHeight() + (this.padding / 2);
        if (this.titleTextView.getVisibility() == 0) {
            measuredHeight += this.padding + this.titleTextView.getMeasuredHeight();
        }
        if (this.disclaimerTextView.getVisibility() == 0) {
            measuredHeight += this.padding + this.disclaimerTextView.getMeasuredHeight();
        }
        int i5 = i3 - i;
        int measuredWidth = this.padding + (((i5 - (this.padding * 2)) - this.titleTextView.getMeasuredWidth()) / 2);
        int measuredWidth2 = this.padding + (((i5 - (this.padding * 2)) - this.descriptionTextView.getMeasuredWidth()) / 2);
        int measuredWidth3 = this.padding + (((i5 - (this.padding * 2)) - this.disclaimerTextView.getMeasuredWidth()) / 2);
        int bottom = this.imageView.getBottom();
        if (measuredHeight < this.ctaButton.getTop() - bottom) {
            int top2 = bottom + (((this.ctaButton.getTop() - bottom) - measuredHeight) / 2);
            io.b(this.titleTextView, top2, measuredWidth);
            io.b(this.descriptionTextView, io.c(top2, this.titleTextView.getBottom() + this.padding), measuredWidth2);
            io.b(this.disclaimerTextView, io.c(top2, this.titleTextView.getBottom() + this.padding, this.descriptionTextView.getBottom() + this.padding), measuredWidth3);
        } else {
            io.d(this.disclaimerTextView, this.ctaButton.getTop() - this.padding, measuredWidth3);
            io.d(this.descriptionTextView, (this.disclaimerTextView.getVisibility() == 0 ? this.disclaimerTextView.getTop() : this.ctaButton.getTop()) - this.padding, measuredWidth2);
            this.titleTextView.layout(0, 0, 0, 0);
        }
        if (this.titleTextView.getTop() > 0) {
            textView = this.titleTextView;
        } else {
            if (this.descriptionTextView.getTop() <= 0) {
                if (this.disclaimerTextView.getTop() > 0) {
                    textView = this.disclaimerTextView;
                } else {
                    top = this.ctaButton.getTop();
                }
                int i6 = top - this.padding;
                io.b(this.no, this.ni.getTop(), this.ni.getLeft());
                io.b(this.np, i6, i);
                io.d(this.nq, Math.min(this.np.getTop(), this.imageView.getBottom()) - this.nz, this.nz);
                hj.a aVar = this.nk;
                double bottom2 = this.imageView.getBottom() - this.np.getTop();
                double measuredHeight2 = this.imageView.getMeasuredHeight();
                Double.isNaN(measuredHeight2);
                aVar.y(bottom2 > measuredHeight2 * 0.1d);
                io.e(this.mR, (i4 - i2) + this.mY, i3 + this.mY);
            }
            textView = this.descriptionTextView;
        }
        top = textView.getTop();
        int i7 = top - this.padding;
        io.b(this.no, this.ni.getTop(), this.ni.getLeft());
        io.b(this.np, i7, i);
        io.d(this.nq, Math.min(this.np.getTop(), this.imageView.getBottom()) - this.nz, this.nz);
        hj.a aVar2 = this.nk;
        double bottom3 = this.imageView.getBottom() - this.np.getTop();
        double measuredHeight3 = this.imageView.getMeasuredHeight();
        Double.isNaN(measuredHeight3);
        aVar2.y(bottom3 > measuredHeight3 * 0.1d);
        io.e(this.mR, (i4 - i2) + this.mY, i3 + this.mY);
    }

    private void f(int i, int i2, int i3, int i4) {
        if (F(i3 - i)) {
            io.a(this.imageView, i, i2, this.imageView.getMeasuredWidth() + i, i4);
            io.a(this.nB, i, i2, (this.nB != null ? this.nB.getMeasuredWidth() : 0) + i, i4);
            this.ni.layout(this.imageView.getRight(), i2, i3, i4);
            this.no.layout(0, 0, 0, 0);
            int i5 = i4 - i2;
            io.d(this.nq, Math.min(i5 - this.nz, i5 - this.nz), Math.min(this.imageView.getLeft(), this.nz));
            this.nk.y(false);
            return;
        }
        io.d(this.ni, i4 - i2, i);
        io.a(this.imageView, i, i2, i3, i4);
        io.a(this.nB, i, i2, i3, i4);
        this.nn.layout(this.imageView.getLeft(), this.imageView.getTop(), this.imageView.getRight(), this.imageView.getBottom());
        this.no.layout(0, 0, 0, 0);
        io.b(this.np, this.ni.getTop(), this.ni.getLeft());
        io.d(this.nq, Math.min(this.np.getTop(), this.imageView.getBottom()) - this.nz, Math.min(this.imageView.getLeft(), this.nz));
        this.nk.y(true);
    }

    private void k(int i, int i2) {
        this.titleTextView.setVisibility(8);
        this.descriptionTextView.setVisibility(8);
        this.disclaimerTextView.setVisibility(8);
        this.no.setVisibility(8);
        this.ni.setVisibility(0);
        this.mR.setVisibility(8);
        if (F(i)) {
            this.np.setVisibility(8);
            int[] iArr = new int[2];
            iArr[0] = this.nB != null ? this.nB.getMeasuredWidth() : 0;
            iArr[1] = this.imageView.getMeasuredWidth();
            int iC = i - io.c(iArr);
            io.b(this.ni, iC, iC, Integer.MIN_VALUE);
        } else {
            this.np.setVisibility(0);
            io.b(this.ni, i, i2, Integer.MIN_VALUE);
        }
        io.b(this.np, this.ni.getMeasuredWidth(), this.ni.getMeasuredHeight(), 1073741824);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0067  */
    private void l(int i, int i2) {
        if (!TextUtils.isEmpty(this.disclaimerTextView.getText())) {
            this.disclaimerTextView.setVisibility(0);
        }
        this.ni.setVisibility(0);
        this.no.setVisibility(0);
        this.np.setVisibility(0);
        this.mR.setVisibility(0);
        io.b(this.ni, i - this.nu, i2, Integer.MIN_VALUE);
        io.b(this.no, i, this.ni.getMeasuredHeight(), 1073741824);
        double measuredHeight = this.imageView.getMeasuredHeight();
        Double.isNaN(measuredHeight);
        if (measuredHeight * 1.6d > i2) {
            this.titleTextView.setVisibility(8);
            if (!TextUtils.isEmpty(this.descriptionTextView.getText())) {
                this.descriptionTextView.setVisibility(0);
            }
        } else {
            if (TextUtils.isEmpty(this.titleTextView.getText())) {
                this.titleTextView.setVisibility(8);
            } else {
                this.titleTextView.setVisibility(0);
            }
            if (TextUtils.isEmpty(this.descriptionTextView.getText())) {
                this.descriptionTextView.setVisibility(8);
            } else {
                this.descriptionTextView.setVisibility(0);
            }
        }
        this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec((i - (this.padding * 2)) - (this.me * 2), 1073741824), View.MeasureSpec.makeMeasureSpec(i2 - (this.padding * 2), Integer.MIN_VALUE));
        io.b(this.titleTextView, i - (this.padding * 2), i2 - (this.padding * 2), Integer.MIN_VALUE);
        io.b(this.descriptionTextView, i - (this.padding * 2), i2 - (this.padding * 2), Integer.MIN_VALUE);
        io.b(this.disclaimerTextView, i - (this.padding * 2), i2 - (this.padding * 2), Integer.MIN_VALUE);
        io.b(this.np, i, i2, 1073741824);
        io.b(this.mR, this.me, this.mV, Integer.MIN_VALUE);
    }

    @Override // com.my.target.hk, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (i5 < i4 - i2) {
            e(i, i2, i3, i4);
        } else {
            f(i, i2, i3, i4);
        }
        io.c(this.nh.getVisibility() == 0 ? this.nh : this.lw, this.ny + i2, i5 - this.ny);
        io.c(this.ji, io.c(i2 + this.padding, this.nh.getBottom() + this.padding, this.lw.getBottom() + this.padding), i3 - this.padding);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    @Override // com.my.target.hk, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.lI > 0 && this.lH > 0) {
            float f = this.lI / this.lH;
            float f2 = size;
            float f3 = f2 / this.lI;
            float f4 = size2;
            if (Math.min(f3, f4 / this.lH) != f3 || f <= 0.0f) {
                i3 = (int) (f4 * f);
            } else {
                i4 = (int) (f2 / f);
                i3 = size;
            }
            io.b(this.imageView, i3, i4, Integer.MIN_VALUE);
            if (size < size2) {
                l(size, size2);
            } else {
                k(size, size2);
            }
            io.b(this.nh, this.nu, this.nu, 1073741824);
            io.b(this.nq, size, size2, Integer.MIN_VALUE);
            io.b(this.ji, size, size2, Integer.MIN_VALUE);
            setMeasuredDimension(size, size2);
        }
        i3 = size;
        i4 = size2;
        io.b(this.imageView, i3, i4, Integer.MIN_VALUE);
        if (size < size2) {
            l(size, size2);
        } else {
            k(size, size2);
        }
        io.b(this.nh, this.nu, this.nu, 1073741824);
        io.b(this.nq, size, size2, Integer.MIN_VALUE);
        io.b(this.ji, size, size2, Integer.MIN_VALUE);
        setMeasuredDimension(size, size2);
    }

    @Override // com.my.target.hk, com.my.target.hj
    public void setBanner(ce ceVar) {
        super.setBanner(ceVar);
        if (this.nB != null) {
            this.nB.setVisibility(8);
        }
        this.nn.setVisibility(8);
    }
}
