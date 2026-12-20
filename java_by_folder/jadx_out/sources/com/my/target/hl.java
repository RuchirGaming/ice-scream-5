package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hl extends hk {
    private final int mode;

    public hl(boolean z, View view, View view2, hj.a aVar, View view3, ho hoVar, Context context) {
        super(view, view2, aVar, view3, hoVar, context);
        this.mode = z ? 0 : 1;
    }

    private void e(int i, int i2, int i3, int i4) {
        io.b(this.ni, i2, i);
        io.a(this.ctaButton, 0, (i4 - this.padding) - this.ctaButton.getMeasuredHeight(), i3, i4 - this.padding);
        if (this.mode == 1) {
            io.a(this.nB, i, this.ni.getBottom(), i3, i4);
        }
        io.a(this.disclaimerTextView, 0, (this.ctaButton.getTop() - this.padding) - this.disclaimerTextView.getMeasuredHeight(), i3, this.ctaButton.getTop() - this.padding);
        int top = (this.disclaimerTextView.getVisibility() == 0 ? this.disclaimerTextView.getTop() : this.ctaButton.getTop()) - this.padding;
        io.a(this.descriptionTextView, 0, top - this.descriptionTextView.getMeasuredHeight(), i3, top);
        int top2 = (this.descriptionTextView.getVisibility() == 0 ? this.descriptionTextView.getTop() : top + this.descriptionTextView.getMeasuredHeight()) - this.padding;
        io.a(this.titleTextView, 0, top2 - this.titleTextView.getMeasuredHeight(), i3, top2);
        if (this.mode == 0) {
            io.a(this.nB, i, this.ni.getBottom(), i3, this.descriptionTextView.getTop());
            if (this.nB != null) {
                i4 = this.nB.getBottom();
            }
        }
        io.b(this.no, this.ni.getTop(), this.ni.getLeft());
        io.b(this.np, i4, i);
        io.b(this.nq, (this.nB != null ? this.nB.getTop() : 0) + this.nz, this.nz);
    }

    private void f(int i, int i2, int i3, int i4) {
        io.d(this.ni, i4, i);
        io.d(this.nB, this.ni.getTop(), 0);
        this.no.layout(0, 0, 0, 0);
        View view = this.np;
        if (this.nB != null) {
            i4 = this.nB.getBottom();
        }
        io.b(view, i4, 0);
        io.b(this.nq, (this.nB != null ? this.nB.getTop() : 0) + this.nz, this.nz);
    }

    private void k(int i, int i2) {
        this.titleTextView.setVisibility(8);
        this.descriptionTextView.setVisibility(8);
        this.disclaimerTextView.setVisibility(8);
        this.no.setVisibility(8);
        this.ni.setVisibility(0);
        this.np.setVisibility(0);
        io.b(this.ni, i, i2, Integer.MIN_VALUE);
        io.b(this.np, this.ni.getMeasuredWidth(), this.ni.getMeasuredHeight(), 1073741824);
    }

    private void l(int i, int i2) {
        if (!TextUtils.isEmpty(this.disclaimerTextView.getText())) {
            this.disclaimerTextView.setVisibility(0);
        }
        this.ni.setVisibility(0);
        this.no.setVisibility(0);
        io.b(this.ni, i - this.nu, i2, Integer.MIN_VALUE);
        io.b(this.no, i, this.ni.getMeasuredHeight(), 1073741824);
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
        if (this.mode != 0) {
            this.np.setVisibility(8);
            return;
        }
        this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec((i - (this.padding * 2)) - (this.me * 2), 1073741824), View.MeasureSpec.makeMeasureSpec(i2 - (this.padding * 2), Integer.MIN_VALUE));
        io.b(this.titleTextView, i - (this.padding * 2), i2 - (this.padding * 2), Integer.MIN_VALUE);
        io.b(this.descriptionTextView, i - (this.padding * 2), i2 - (this.padding * 2), Integer.MIN_VALUE);
        io.b(this.disclaimerTextView, i - (this.padding * 2), i2 - (this.padding * 2), Integer.MIN_VALUE);
        this.np.setVisibility(0);
        io.b(this.np, i, i2, 1073741824);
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

    @Override // com.my.target.hk, android.view.View
    protected void onMeasure(int i, int i2) {
        View view;
        int measuredHeight;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size < size2) {
            l(size, size2);
            int i4 = this.mode;
            if (i4 == 1) {
                view = this.nB;
                measuredHeight = size2 - this.no.getMeasuredHeight();
                i3 = this.padding * 2;
            } else if (i4 == 0) {
                view = this.nB;
                measuredHeight = ((((size2 - this.ni.getMeasuredHeight()) - this.titleTextView.getMeasuredHeight()) - this.disclaimerTextView.getMeasuredHeight()) - this.ctaButton.getMeasuredHeight()) - this.descriptionTextView.getMeasuredHeight();
                i3 = this.padding * 8;
            }
            io.b(view, size, measuredHeight - i3, Integer.MIN_VALUE);
        } else {
            k(size, size2);
            int i5 = this.mode;
            if (i5 == 1 || i5 == 0) {
                io.b(this.nB, size, (size2 - this.ni.getHeight()) - (this.padding * 2), 1073741824);
            }
        }
        io.b(this.nh, this.nu, this.nu, 1073741824);
        io.b(this.nq, size, size2, Integer.MIN_VALUE);
        io.b(this.ji, size, size2, Integer.MIN_VALUE);
        setMeasuredDimension(size, size2);
    }

    @Override // com.my.target.hk, com.my.target.hj
    public void setBanner(ce ceVar) {
        super.setBanner(ceVar);
        this.nk.y(true);
        if (this.nB != null) {
            this.nB.setVisibility(0);
        }
    }
}
