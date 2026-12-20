package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.SimpleExoPlayer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fq extends FrameLayout {
    private final TextureView iI;
    private SurfaceView iJ;
    private a iK;
    private int iL;
    private int videoHeight;
    private int videoWidth;

    public interface a {
        void J();
    }

    public fq(Context context) {
        super(context);
        this.iI = new TextureView(context);
        dj();
    }

    private void dj() {
        View view;
        io.a(this.iI, "ad_video");
        if (getChildAt(0) != null) {
            removeViewAt(0);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        if (this.iL == 0) {
            view = this.iI;
        } else {
            if (this.iJ == null) {
                this.iJ = new SurfaceView(getContext());
            }
            view = this.iJ;
        }
        addView(view, layoutParams);
    }

    public void d(int i, int i2) {
        this.videoWidth = i;
        this.videoHeight = i2;
        requestLayout();
        invalidate();
    }

    public Bitmap getScreenShot() {
        if (this.iL == 1) {
            return null;
        }
        try {
            return this.iI.getBitmap(getWidth(), getHeight());
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public TextureView getTextureView() {
        return this.iI;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        a aVar;
        super.onAttachedToWindow();
        if (io.k(this) || (aVar = this.iK) == null) {
            return;
        }
        aVar.J();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i4 = this.videoWidth;
        if (i4 <= 0 || (i3 = this.videoHeight) <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        float f = i4 / i3;
        if (mode == 0 && mode2 == 0) {
            size = i4;
            size2 = i3;
        } else {
            if (mode == 0) {
                size = (int) (size2 * f);
            } else {
                float f2 = size;
                if (mode2 == 0) {
                    size2 = (int) (f2 / f);
                } else {
                    float f3 = f2 / this.videoWidth;
                    float f4 = size2;
                    if (Math.min(f3, f4 / this.videoHeight) != f3 || f <= 0.0f) {
                        i4 = size;
                        i3 = size2;
                        size = (int) (f4 * f);
                    } else {
                        i4 = size;
                        i3 = size2;
                        size2 = (int) (f2 / f);
                    }
                }
            }
            i4 = size;
            i3 = size2;
        }
        this.iI.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        SurfaceView surfaceView = this.iJ;
        if (surfaceView != null) {
            surfaceView.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        setMeasuredDimension(i4, i3);
    }

    public void setAdVideoViewListener(a aVar) {
        this.iK = aVar;
    }

    public void setExoPlayer(SimpleExoPlayer simpleExoPlayer) {
        if (simpleExoPlayer != null) {
            int i = this.iL;
            if (i == 0) {
                simpleExoPlayer.setVideoSurfaceView(null);
                simpleExoPlayer.setVideoTextureView(this.iI);
            } else if (i == 1) {
                simpleExoPlayer.setVideoTextureView(null);
                simpleExoPlayer.setVideoSurfaceView(this.iJ);
            }
        }
    }

    public void setViewMode(int i) {
        if (this.iL != i) {
            this.iL = i;
            dj();
        }
    }
}
