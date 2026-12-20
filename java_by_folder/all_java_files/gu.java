package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gu extends RelativeLayout implements gr {
    private static final int jT = io.fi();
    private final fx fB;
    private eg.a fP;
    private float gn;
    private final int jp;
    private final fx ka;
    private final Bitmap kh;
    private final Bitmap ki;
    private gs.a lA;
    private final gc ln;
    private final a ls;
    private final gx lt;
    private final gv lu;
    private final gt lv;
    private final gf lw;
    private final int lx;
    private final int ly;
    private final int lz;
    private final io uiUtils;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isEnabled() || gu.this.lA == null) {
                return;
            }
            gu.this.lA.dz();
        }
    }

    public gu(Context context, boolean z) {
        super(context);
        boolean z2 = (getContext().getResources().getConfiguration().screenLayout & 15) >= 3;
        this.uiUtils = io.ae(context);
        this.ln = new gc(context);
        this.lt = new gx(context, this.uiUtils, z2);
        gv gvVar = new gv(context, this.uiUtils, z2, z);
        this.lu = gvVar;
        gvVar.setId(jT);
        this.fB = new fx(context);
        this.lw = new gf(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(3, jT);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(14, -1);
        this.lv = new gt(context, this.uiUtils);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(12, -1);
        this.lv.setLayoutParams(layoutParams3);
        this.ka = new fx(context);
        this.kh = fi.A(this.uiUtils.L(28));
        this.ki = fi.B(this.uiUtils.L(28));
        this.ls = new a();
        this.jp = this.uiUtils.L(64);
        this.lx = this.uiUtils.L(20);
        io.a(this.ln, "icon_image");
        io.a(this.ka, "sound_button");
        io.a(this.lt, "vertical_view");
        io.a(this.lu, "media_view");
        io.a(this.lv, "panel_view");
        io.a(this.fB, "close_button");
        io.a(this.lw, "progress_wheel");
        addView(this.lv, 0);
        addView(this.ln, 0);
        addView(this.lt, 0, layoutParams);
        addView(this.lu, 0, layoutParams2);
        addView(this.ka);
        addView(this.fB);
        addView(this.lw);
        this.ly = this.uiUtils.L(28);
        this.lz = this.uiUtils.L(10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    private boolean c(ce ceVar) {
        int height;
        int width;
        cf<VideoData> videoBanner = ceVar.getVideoBanner();
        if (videoBanner != null) {
            VideoData videoData = (VideoData) videoBanner.getMediaData();
            if (videoData != null) {
                height = videoData.getHeight();
                width = videoData.getWidth();
            } else {
                width = 0;
                height = 0;
            }
        } else {
            ImageData image = ceVar.getImage();
            if (image != null) {
                height = image.getHeight();
                width = image.getWidth();
            } else {
                width = 0;
                height = 0;
            }
        }
        if (height <= 0 || width <= 0) {
            return false;
        }
        return height > width || ((float) width) / ((float) height) < 1.4f;
    }

    @Override // com.my.target.gr
    public void D(int i) {
        this.lu.D(i);
    }

    @Override // com.my.target.gr
    public void G(boolean z) {
        this.lv.c(this.ka);
        this.lu.J(z);
    }

    @Override // com.my.target.gr
    public final void H(boolean z) {
        fx fxVar;
        String str;
        if (z) {
            this.ka.a(this.ki, false);
            fxVar = this.ka;
            str = "sound_off";
        } else {
            this.ka.a(this.kh, false);
            fxVar = this.ka;
            str = "sound_on";
        }
        fxVar.setContentDescription(str);
    }

    @Override // com.my.target.gr
    public void a(ce ceVar) {
        this.ka.setVisibility(8);
        this.fB.setVisibility(0);
        stop(false);
        this.lu.a(ceVar);
    }

    @Override // com.my.target.gr
    public void destroy() {
        this.lu.destroy();
    }

    @Override // com.my.target.gr
    public void ek() {
        this.lu.ek();
    }

    @Override // com.my.target.gs
    public void el() {
        this.fB.setVisibility(0);
    }

    @Override // com.my.target.gr
    public void finish() {
    }

    @Override // com.my.target.gs
    public View getCloseButton() {
        return this.fB;
    }

    @Override // com.my.target.gr
    public gv getPromoMediaView() {
        return this.lu;
    }

    @Override // com.my.target.gs
    public View getView() {
        return this;
    }

    @Override // com.my.target.gr
    public boolean isPaused() {
        return this.lu.isPaused();
    }

    @Override // com.my.target.gr
    public boolean isPlaying() {
        return this.lu.isPlaying();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fx fxVar = this.fB;
        fxVar.layout(i3 - fxVar.getMeasuredWidth(), 0, i3, this.fB.getMeasuredHeight());
        gf gfVar = this.lw;
        int i5 = this.lz;
        gfVar.layout(i5, i5, gfVar.getMeasuredWidth() + this.lz, this.lw.getMeasuredHeight() + this.lz);
        if (i4 <= i3) {
            setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            int measuredWidth = (i3 - this.lu.getMeasuredWidth()) / 2;
            int measuredHeight = (i4 - this.lu.getMeasuredHeight()) / 2;
            gv gvVar = this.lu;
            gvVar.layout(measuredWidth, measuredHeight, gvVar.getMeasuredWidth() + measuredWidth, this.lu.getMeasuredHeight() + measuredHeight);
            this.ln.layout(0, 0, 0, 0);
            this.lt.layout(0, 0, 0, 0);
            gt gtVar = this.lv;
            gtVar.layout(0, i4 - gtVar.getMeasuredHeight(), i3, i4);
            fx fxVar2 = this.ka;
            fxVar2.layout(i3 - fxVar2.getMeasuredWidth(), this.lv.getTop() - this.ka.getMeasuredHeight(), i3, this.lv.getTop());
            if (this.lu.isPlaying()) {
                this.lv.a(this.ka);
                return;
            }
            return;
        }
        if (this.ka.getTranslationY() > 0.0f) {
            this.ka.setTranslationY(0.0f);
        }
        setBackgroundColor(-1);
        int measuredWidth2 = (i3 - this.lu.getMeasuredWidth()) / 2;
        gv gvVar2 = this.lu;
        gvVar2.layout(measuredWidth2, 0, gvVar2.getMeasuredWidth() + measuredWidth2, this.lu.getMeasuredHeight());
        this.lt.layout(0, this.lu.getBottom(), i3, i4);
        int bottom = this.lx;
        if (this.lu.getMeasuredHeight() != 0) {
            bottom = this.lu.getBottom() - (this.ln.getMeasuredHeight() / 2);
        }
        gc gcVar = this.ln;
        int i6 = this.lx;
        gcVar.layout(i6, bottom, gcVar.getMeasuredWidth() + i6, this.ln.getMeasuredHeight() + bottom);
        this.lv.layout(0, 0, 0, 0);
        fx fxVar3 = this.ka;
        fxVar3.layout(i3 - fxVar3.getMeasuredWidth(), this.lu.getBottom() - this.ka.getMeasuredHeight(), i3, this.lu.getBottom());
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.ka.measure(i, i2);
        this.fB.measure(i, i2);
        this.lw.measure(View.MeasureSpec.makeMeasureSpec(this.ly, 1073741824), View.MeasureSpec.makeMeasureSpec(this.ly, 1073741824));
        gt gtVar = this.lv;
        if (size2 > size) {
            gtVar.setVisibility(8);
            this.lu.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            this.lt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2 - this.lu.getMeasuredHeight(), Integer.MIN_VALUE));
            this.ln.measure(View.MeasureSpec.makeMeasureSpec(this.jp, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        } else {
            gtVar.setVisibility(0);
            this.lu.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            this.lv.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        }
        setMeasuredDimension(i, i2);
    }

    @Override // com.my.target.gr
    public void pause() {
        this.lv.d(this.ka);
        this.lu.pause();
    }

    @Override // com.my.target.gr
    public void resume() {
        this.lv.c(this.ka);
        this.lu.resume();
    }

    @Override // com.my.target.gs
    public void setBanner(ce ceVar) {
        int width;
        int height;
        fx fxVar;
        String str;
        this.lw.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.ly, this.uiUtils.L(28));
        layoutParams.addRule(9);
        layoutParams.topMargin = this.uiUtils.L(10);
        layoutParams.leftMargin = this.uiUtils.L(10);
        this.lw.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(11);
        this.fB.setVisibility(8);
        cf<VideoData> videoBanner = ceVar.getVideoBanner();
        if (videoBanner == null) {
            this.ka.setVisibility(8);
        }
        this.fB.setLayoutParams(layoutParams2);
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        boolean z = displayMetrics.widthPixels + displayMetrics.heightPixels < 1280 || c(ceVar);
        this.lv.initView();
        this.lv.setBanner(ceVar);
        this.lt.a(displayMetrics.widthPixels, displayMetrics.heightPixels, z);
        this.lt.setBanner(ceVar);
        this.lu.initView();
        this.lu.a(ceVar, 0);
        ImageData closeIcon = ceVar.getCloseIcon();
        if (closeIcon == null || closeIcon.getData() == null) {
            Bitmap bitmapZ = fh.z(this.uiUtils.L(28));
            if (bitmapZ != null) {
                this.fB.a(bitmapZ, false);
            }
        } else {
            this.fB.a(closeIcon.getData(), true);
        }
        ImageData icon = ceVar.getIcon();
        if (icon != null) {
            width = icon.getWidth();
            height = icon.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.bottomMargin = this.uiUtils.L(4);
        if (width != 0 && height != 0) {
            int iL = (int) (this.uiUtils.L(64) * (height / width));
            layoutParams3.width = this.jp;
            layoutParams3.height = iL;
            if (!z) {
                layoutParams3.bottomMargin = (-iL) / 2;
            }
        }
        layoutParams3.addRule(8, jT);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams3.setMarginStart(this.uiUtils.L(20));
        } else {
            layoutParams3.leftMargin = this.uiUtils.L(20);
        }
        this.ln.setLayoutParams(layoutParams3);
        if (icon != null) {
            this.ln.setImageBitmap(icon.getData());
        }
        if (videoBanner != null && videoBanner.isAutoPlay()) {
            G(true);
            post(new Runnable() { // from class: com.my.target.gu.1
                @Override // java.lang.Runnable
                public void run() {
                    gu.this.lv.a(gu.this.ka);
                }
            });
        }
        if (videoBanner != null) {
            this.gn = videoBanner.getDuration();
            if (videoBanner.isAutoMute()) {
                this.ka.a(this.ki, false);
                fxVar = this.ka;
                str = "sound_off";
            } else {
                this.ka.a(this.kh, false);
                fxVar = this.ka;
                str = "sound_on";
            }
            fxVar.setContentDescription(str);
        }
        this.ka.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.gu.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (gu.this.fP != null) {
                    gu.this.fP.df();
                }
            }
        });
    }

    @Override // com.my.target.gs
    public void setClickArea(bq bqVar) {
        ae.a("Apply click area " + bqVar.bp() + " to view");
        if (bqVar.dM || bqVar.dW) {
            this.ln.setOnClickListener(this.ls);
        } else {
            this.ln.setOnClickListener(null);
        }
        this.lt.a(bqVar, this.ls);
        this.lv.a(bqVar, this.ls);
        if (bqVar.dN || bqVar.dW) {
            this.lu.getClickableLayout().setOnClickListener(new View.OnClickListener() { // from class: com.my.target.gu.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (gu.this.lA != null) {
                        gu.this.lA.dz();
                    }
                }
            });
        } else {
            this.lu.getClickableLayout().setOnClickListener(null);
            this.lu.getClickableLayout().setEnabled(false);
        }
    }

    @Override // com.my.target.gs
    public void setInterstitialPromoViewListener(gs.a aVar) {
        this.lA = aVar;
    }

    @Override // com.my.target.gr
    public void setMediaListener(eg.a aVar) {
        this.fP = aVar;
        this.lu.setInterstitialPromoViewListener(aVar);
        this.lu.em();
    }

    @Override // com.my.target.gr
    public void setTimeChanged(float f) {
        this.lw.setVisibility(0);
        float f2 = this.gn;
        if (f2 > 0.0f) {
            this.lw.setProgress(f / f2);
        }
        this.lw.setDigit((int) ((this.gn - f) + 1.0f));
    }

    @Override // com.my.target.gr
    public void stop(boolean z) {
        this.lw.setVisibility(8);
        this.lv.d(this.ka);
        this.lu.I(z);
    }
}
