package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hn extends hk {
    public hn(View view, View view2, hj.a aVar, View view3, ho hoVar, Context context) {
        super(view, view2, aVar, view3, hoVar, context);
        addView(this.ng);
        addView(this.nl);
        addView(this.nm);
        addView(this.lE);
        addView(this.lw);
        addView(view2);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0229  */
    /* JADX WARN: Code duplicated, block: B:53:0x0235  */
    private void e(int i, int i2, int i3, int i4) {
        int top;
        TextView textView;
        io.b(this.ni, i2, i);
        io.a(this.ctaButton, 0, (i4 - this.padding) - this.ctaButton.getMeasuredHeight(), i3, i4 - this.padding);
        io.a(this.nB, i, i2, i3, i4);
        if (this.imageView.getMeasuredWidth() > 0 && this.imageView.getMeasuredHeight() > 0) {
            io.a(this.imageView, i, i2, i3, i4);
        }
        int left = this.nB != null ? this.nB.getLeft() : 0;
        int top2 = this.nB != null ? this.nB.getTop() : 0;
        int[] iArr = new int[2];
        iArr[0] = this.nB != null ? this.nB.getRight() : 0;
        iArr[1] = this.imageView.getRight();
        int iC = io.c(iArr);
        int[] iArr2 = new int[2];
        iArr2[0] = this.nB != null ? this.nB.getBottom() : 0;
        iArr2[1] = this.imageView.getBottom();
        int iC2 = io.c(iArr2);
        this.nn.layout(left, top2, iC, iC2);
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
        int iC3 = io.c(this.imageView.getBottom(), iC2);
        if (measuredHeight < this.ctaButton.getTop() - iC3) {
            int top3 = iC3 + (((this.ctaButton.getTop() - iC3) - measuredHeight) / 2);
            io.b(this.titleTextView, top3, measuredWidth);
            io.b(this.descriptionTextView, io.c(top3, this.titleTextView.getBottom() + this.padding), measuredWidth2);
            io.b(this.disclaimerTextView, io.c(top3, this.titleTextView.getBottom() + this.padding, this.descriptionTextView.getBottom() + this.padding), measuredWidth3);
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
                io.d(this.nq, Math.min(this.np.getTop(), Math.max(iC2, this.imageView.getBottom())) - this.nz, this.nz);
                io.e(this.ng, Math.min(this.np.getTop(), Math.max(iC2, this.imageView.getBottom())) - this.nz, i3 - this.padding);
                hj.a aVar = this.nk;
                double bottom = this.imageView.getBottom() - this.np.getTop();
                double measuredHeight2 = this.imageView.getMeasuredHeight();
                Double.isNaN(measuredHeight2);
                aVar.y(bottom > measuredHeight2 * 0.1d);
                if (this.nj.getVisibility() == 0) {
                    i4 = this.nj.getTop();
                }
                io.e(this.mR, i4 + this.mY, i3 + this.mY);
            }
            textView = this.descriptionTextView;
        }
        top = textView.getTop();
        int i7 = top - this.padding;
        io.b(this.no, this.ni.getTop(), this.ni.getLeft());
        io.b(this.np, i7, i);
        io.d(this.nq, Math.min(this.np.getTop(), Math.max(iC2, this.imageView.getBottom())) - this.nz, this.nz);
        io.e(this.ng, Math.min(this.np.getTop(), Math.max(iC2, this.imageView.getBottom())) - this.nz, i3 - this.padding);
        hj.a aVar2 = this.nk;
        double bottom2 = this.imageView.getBottom() - this.np.getTop();
        double measuredHeight3 = this.imageView.getMeasuredHeight();
        Double.isNaN(measuredHeight3);
        aVar2.y(bottom2 > measuredHeight3 * 0.1d);
        if (this.nj.getVisibility() == 0) {
            i4 = this.nj.getTop();
        }
        io.e(this.mR, i4 + this.mY, i3 + this.mY);
    }

    private void f(int i, int i2, int i3, int i4) {
        if (!F(i3 - i)) {
            io.d(this.ni, i4 - i2, i);
            io.a(this.imageView, i, i2, i3, i4);
            io.a(this.nB, i, i2, i3, i4);
            int left = this.nB != null ? this.nB.getLeft() : this.imageView.getLeft();
            int right = this.nB != null ? this.nB.getRight() : this.imageView.getRight();
            int bottom = this.nB != null ? this.nB.getBottom() : this.imageView.getBottom();
            this.nn.layout(this.imageView.getLeft(), this.imageView.getTop(), this.imageView.getRight(), this.imageView.getBottom());
            this.no.layout(0, 0, 0, 0);
            io.b(this.np, this.ni.getTop(), this.ni.getLeft());
            io.d(this.nq, Math.min(this.np.getTop(), Math.max(bottom, this.imageView.getBottom())) - this.nz, Math.min(this.imageView.getLeft(), (this.nB != null ? left : 0) + this.nz));
            io.e(this.ng, Math.min(this.np.getTop(), Math.max(bottom, this.imageView.getBottom())) - this.nz, Math.max(this.imageView.getRight(), right) - this.padding);
            this.nk.y(true);
            return;
        }
        io.a(this.imageView, i, i2, this.imageView.getMeasuredWidth() + i, i4);
        io.a(this.nB, i, i2, (this.nB != null ? this.nB.getMeasuredWidth() : 0) + i, i4);
        int left2 = this.nB != null ? this.nB.getLeft() : this.imageView.getLeft();
        int right2 = this.nB != null ? this.nB.getRight() : this.imageView.getRight();
        this.nn.layout(left2, this.nB != null ? this.nB.getTop() : this.imageView.getTop(), right2, this.nB != null ? this.nB.getBottom() : this.imageView.getBottom());
        this.ni.layout(io.c(right2, this.imageView.getRight()), i2, i3, i4);
        this.no.layout(0, 0, 0, 0);
        int iMin = Math.min(this.imageView.getLeft(), left2 + this.nz);
        int i5 = i4 - i2;
        int iMin2 = Math.min(i5 - this.nz, (i5 - this.nj.getMeasuredHeight()) - this.nz);
        io.d(this.nq, iMin2, iMin);
        io.e(this.ng, iMin2, Math.max(this.imageView.getRight(), right2) - this.padding);
        this.nk.y(false);
        io.b(this.np, i4, this.ni.getLeft());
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

    /* JADX WARN: Code duplicated, block: B:13:0x007f  */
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
        int[] iArr = new int[2];
        iArr[0] = this.nB != null ? this.nB.getMeasuredHeight() : 0;
        iArr[1] = this.imageView.getMeasuredHeight();
        double dC = io.c(iArr);
        Double.isNaN(dC);
        double d = dC * 1.6d;
        double d2 = i2;
        TextView textView = this.titleTextView;
        if (d > d2) {
            textView.setVisibility(8);
            if (!TextUtils.isEmpty(this.descriptionTextView.getText())) {
                this.descriptionTextView.setVisibility(0);
            }
        } else {
            if (TextUtils.isEmpty(textView.getText())) {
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
        if (this.nj.getVisibility() == 0) {
            io.d(this.nj, i4 - i2, i);
        }
        int i5 = i3 - i;
        if (i5 < i4 - i2) {
            e(i, i2, i3, i4);
        } else {
            f(i, i2, i3, i4);
        }
        int left = this.nB != null ? this.nB.getLeft() : this.imageView.getLeft();
        int top = this.nB != null ? this.nB.getTop() : this.imageView.getTop();
        int[] iArr = new int[2];
        iArr[0] = this.nB != null ? this.nB.getRight() : 0;
        iArr[1] = this.imageView.getRight();
        int iC = io.c(iArr);
        int[] iArr2 = new int[2];
        iArr2[0] = this.nB != null ? this.nB.getBottom() : 0;
        iArr2[1] = this.imageView.getBottom();
        int iC2 = io.c(iArr2);
        if (this.lE.getVisibility() == 0) {
            io.a(this.lE, left, top, iC, iC2);
        }
        if (this.nl.getVisibility() == 0) {
            if (this.nm.getVisibility() != 0) {
                io.a(this.nl, left, top, iC, iC2);
            } else {
                int measuredWidth = left + (((iC - left) - ((this.nl.getMeasuredWidth() + this.padding) + this.nm.getMeasuredWidth())) / 2);
                int measuredHeight = top + (((iC2 - top) - this.nl.getMeasuredHeight()) / 2);
                io.b(this.nl, measuredHeight, measuredWidth);
                io.b(this.nm, measuredHeight, this.nl.getRight() + this.padding);
            }
        }
        io.c(this.nh.getVisibility() == 0 ? this.nh : this.lw, this.ny + i2, i5 - this.ny);
        io.c(this.ji, io.c(i2 + this.padding, this.nh.getBottom() + this.padding, this.lw.getBottom() + this.padding), i3 - this.padding);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:20:0x007a  */
    /* JADX WARN: Code duplicated, block: B:22:0x008b  */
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
            io.b(this.nB, i3, i4, Integer.MIN_VALUE);
            io.b(this.imageView, i3, i4, Integer.MIN_VALUE);
            io.b(this.nn, i3, i4, 1073741824);
            if (size < size2) {
                l(size, size2);
            } else {
                k(size, size2);
            }
            io.b(this.ng, this.nA, this.nA, 1073741824);
            io.b(this.nh, this.nu, this.nu, 1073741824);
            io.b(this.lw, this.nv, this.nv, 1073741824);
            if (this.nl.getVisibility() == 0) {
                io.b(this.nl, this.nw, this.nw, 1073741824);
                if (this.nm.getVisibility() == 0) {
                    this.nm.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.nl.getMeasuredHeight(), 1073741824));
                }
            }
            io.b(this.lE, this.nw, this.nw, 1073741824);
            io.b(this.nj, size, this.nx, 1073741824);
            io.b(this.nq, size, size2, Integer.MIN_VALUE);
            io.b(this.ji, size, size2, Integer.MIN_VALUE);
            setMeasuredDimension(size, size2);
        }
        i3 = size;
        i4 = size2;
        io.b(this.nB, i3, i4, Integer.MIN_VALUE);
        io.b(this.imageView, i3, i4, Integer.MIN_VALUE);
        io.b(this.nn, i3, i4, 1073741824);
        if (size < size2) {
            l(size, size2);
        } else {
            k(size, size2);
        }
        io.b(this.ng, this.nA, this.nA, 1073741824);
        io.b(this.nh, this.nu, this.nu, 1073741824);
        io.b(this.lw, this.nv, this.nv, 1073741824);
        if (this.nl.getVisibility() == 0) {
            io.b(this.nl, this.nw, this.nw, 1073741824);
            if (this.nm.getVisibility() == 0) {
                this.nm.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.nl.getMeasuredHeight(), 1073741824));
            }
        }
        io.b(this.lE, this.nw, this.nw, 1073741824);
        io.b(this.nj, size, this.nx, 1073741824);
        io.b(this.nq, size, size2, Integer.MIN_VALUE);
        io.b(this.ji, size, size2, Integer.MIN_VALUE);
        setMeasuredDimension(size, size2);
    }

    @Override // com.my.target.hk, com.my.target.hj
    public void setBanner(ce ceVar) {
        fy fyVar;
        String str;
        ImageData image;
        Bitmap bitmap;
        super.setBanner(ceVar);
        cf<VideoData> videoBanner = ceVar.getVideoBanner();
        if (videoBanner == null) {
            return;
        }
        this.nj.setVisibility(0);
        this.ng.setVisibility(0);
        this.ng.setOnClickListener(this);
        if (videoBanner.isAutoMute()) {
            this.ng.a(this.ki, false);
            fyVar = this.ng;
            str = "sound_off";
        } else {
            this.ng.a(this.kh, false);
            fyVar = this.ng;
            str = "sound_on";
        }
        fyVar.setContentDescription(str);
        this.nl.setImageBitmap(this.nr);
        this.nC = 0;
        if (this.nB != null) {
            this.nB.setOnClickListener(this);
        }
        this.nn.setOnClickListener(this);
        VideoData videoData = (VideoData) videoBanner.getMediaData();
        ImageData preview = videoBanner.getPreview();
        if (videoData != null) {
            this.lI = videoData.getWidth();
            this.lH = videoData.getHeight();
        }
        if ((this.lI <= 0 || this.lH <= 0) && preview != null) {
            this.lI = preview.getWidth();
            this.lH = preview.getHeight();
        }
        if ((this.lI <= 0 || this.lH <= 0) && (image = ceVar.getImage()) != null) {
            this.lI = image.getWidth();
            this.lH = image.getHeight();
            if ((this.lI <= 0 || this.lH <= 0) && (bitmap = image.getBitmap()) != null) {
                this.lI = bitmap.getWidth();
                this.lH = bitmap.getHeight();
            }
        }
    }
}
