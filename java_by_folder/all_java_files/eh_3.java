package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;

/* JADX INFO: compiled from: GifView.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class eh extends ImageView implements ef.a {
    private ef a;
    private float b;
    private boolean c;
    private String d;

    public eh(Context context) {
        this(context, (byte) 0);
    }

    private eh(Context context, byte b) {
        super(context, null);
        this.b = 1.0f;
        this.c = true;
        this.d = "unspecified";
        setLayerType(1, null);
    }

    public void setPaused(boolean z) {
        this.a.a(z);
    }

    public void setGifImpl(ef efVar) {
        this.a = efVar;
        if (efVar != null) {
            efVar.a(this);
            this.a.a();
        }
        requestLayout();
    }

    public void setContentMode(String str) {
        this.d = str;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0047  */
    private float[] a(Canvas canvas) {
        byte b;
        float fMax;
        float f;
        float f2;
        float width = getWidth();
        float height = getHeight();
        float fB = this.a.b() * this.b;
        float fC = this.a.c() * this.b;
        String str = this.d;
        int iHashCode = str.hashCode();
        if (iHashCode != -1362001767) {
            if (iHashCode == 727618043 && str.equals("aspectFill")) {
                b = 0;
            } else {
                b = -1;
            }
        } else if (str.equals("aspectFit")) {
            b = 1;
        } else {
            b = -1;
        }
        float f3 = 0.0f;
        if (b != 0) {
            if (b == 1) {
                fMax = Math.min(height / fC, width / fB);
                float f4 = (width - (fB * fMax)) / 2.0f;
                float f5 = this.b;
                f3 = f4 / (fMax * f5);
                f = ((height - (fC * fMax)) / 2.0f) / (f5 * fMax);
                canvas.scale(fMax, fMax);
            } else {
                f2 = height / fC;
                canvas.scale(width / fB, f2);
                f = 0.0f;
            }
            return new float[]{f3, f, f2};
        }
        fMax = Math.max(height / fC, width / fB);
        float f6 = (width - (fB * fMax)) / 2.0f;
        float f7 = this.b;
        f3 = f6 / (fMax * f7);
        f = ((height - (fC * fMax)) / 2.0f) / (f7 * fMax);
        canvas.scale(fMax, fMax);
        f2 = fMax;
        return new float[]{f3, f, f2};
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        this.b = getScale();
        Drawable drawable = getDrawable();
        int intrinsicWidth = 0;
        int i3 = 1;
        if (drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth <= 0) {
                intrinsicWidth = 1;
            }
            if (intrinsicHeight > 0) {
                i3 = intrinsicHeight;
            }
        } else {
            ef efVar = this.a;
            if (efVar != null) {
                int iB = efVar.b();
                int iC = this.a.c();
                if (iB <= 0) {
                    iB = 1;
                }
                i3 = iC > 0 ? iC : 1;
                intrinsicWidth = iB;
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(resolveSize(Math.max(intrinsicWidth + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i), resolveSize(Math.max(i3 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2));
    }

    private int getDensity() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (!(getContext() instanceof Activity)) {
            return PsExtractor.VIDEO_STREAM_MASK;
        }
        ((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }

    private float getScale() {
        float density = getContext().getResources().getDisplayMetrics().densityDpi / getDensity();
        this.b = density;
        if (density < 0.1f) {
            this.b = 0.1f;
        }
        if (this.b > 5.0f) {
            this.b = 5.0f;
        }
        return this.b;
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.c = getVisibility() == 0;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        ef efVar = this.a;
        if (efVar != null) {
            if (efVar.d()) {
                this.a.e();
                b(canvas);
                b();
                return;
            }
            b(canvas);
        }
    }

    private void b(Canvas canvas) {
        canvas.save();
        float f = this.b;
        canvas.scale(f, f);
        float[] fArrA = a(canvas);
        this.a.a(canvas, fArrA[0], fArrA[1]);
        canvas.restore();
    }

    private void b() {
        if (this.c) {
            if (Build.VERSION.SDK_INT >= 16) {
                postInvalidateOnAnimation();
            } else {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        this.c = i == 1;
        b();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        this.c = i == 0;
        b();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.c = i == 0;
        b();
    }

    @Override // com.inmobi.media.ef.a
    public final void a() {
        invalidate();
    }
}
