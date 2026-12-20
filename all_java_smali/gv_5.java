package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gv extends ViewGroup implements fq.a {
    private is aA;
    private boolean allowReplay;
    private final fq gm;
    private final gc imageView;
    private final b lC;
    private final FrameLayout lD;
    private final ProgressBar lE;
    private VideoData lF;
    private a lG;
    private int lH;
    private int lI;
    private Bitmap lJ;
    private final boolean ld;
    private final fx playButton;
    private final io uiUtils;
    private final boolean useExoPlayer;

    public interface a extends AudioManager.OnAudioFocusChangeListener, is.a {
        void de();

        void dg();

        void dh();

        void di();
    }

    class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (gv.this.lG == null) {
                return;
            }
            if (!gv.this.isPlaying() && !gv.this.isPaused()) {
                gv.this.lG.de();
            } else if (gv.this.isPaused()) {
                gv.this.lG.dh();
            } else {
                gv.this.lG.dg();
            }
        }
    }

    public gv(Context context, io ioVar, boolean z, boolean z2) {
        super(context);
        this.allowReplay = true;
        this.uiUtils = ioVar;
        this.ld = z;
        this.useExoPlayer = z2;
        this.imageView = new gc(context);
        this.playButton = new fx(context);
        this.lE = new ProgressBar(context, null, android.R.attr.progressBarStyleLarge);
        FrameLayout frameLayout = new FrameLayout(context);
        this.lD = frameLayout;
        io.a(frameLayout, 0, 868608760);
        fq fqVar = new fq(context);
        this.gm = fqVar;
        fqVar.setAdVideoViewListener(this);
        this.lC = new b();
    }

    private void b(ce ceVar, int i) {
        io ioVar;
        int i2;
        this.lD.setVisibility(8);
        cf<VideoData> videoBanner = ceVar.getVideoBanner();
        if (videoBanner == null) {
            return;
        }
        VideoData videoData = (VideoData) videoBanner.getMediaData();
        this.lF = videoData;
        if (videoData == null) {
            return;
        }
        this.aA = (this.useExoPlayer && id.eG()) ? iu.ag(getContext()) : it.fn();
        this.aA.a(this.lG);
        if (videoBanner.isAutoMute()) {
            this.aA.setVolume(0.0f);
        }
        this.lI = this.lF.getWidth();
        this.lH = this.lF.getHeight();
        ImageData preview = videoBanner.getPreview();
        if (preview != null) {
            this.lJ = preview.getData();
            if (this.lI <= 0 || this.lH <= 0) {
                this.lI = preview.getWidth();
                this.lH = preview.getHeight();
            }
            this.imageView.setImageBitmap(this.lJ);
        } else {
            ImageData image = ceVar.getImage();
            if (image != null) {
                if (this.lI <= 0 || this.lH <= 0) {
                    this.lI = image.getWidth();
                    this.lH = image.getHeight();
                }
                Bitmap data = image.getData();
                this.lJ = data;
                this.imageView.setImageBitmap(data);
            }
        }
        if (i != 1) {
            if (this.ld) {
                ioVar = this.uiUtils;
                i2 = IronSourceConstants.USING_CACHE_FOR_INIT_EVENT;
            } else {
                ioVar = this.uiUtils;
                i2 = 96;
            }
            this.playButton.a(fi.C(ioVar.L(i2)), false);
        }
    }

    private void d(ce ceVar) {
        this.lD.setVisibility(0);
        setOnClickListener(null);
        this.playButton.setVisibility(8);
        this.lE.setVisibility(8);
        this.gm.setVisibility(8);
        this.imageView.setVisibility(0);
        ImageData image = ceVar.getImage();
        if (image == null || image.getData() == null) {
            return;
        }
        this.lI = image.getWidth();
        int height = image.getHeight();
        this.lH = height;
        if (this.lI == 0 || height == 0) {
            this.lI = image.getData().getWidth();
            this.lH = image.getData().getHeight();
        }
        this.imageView.setImageBitmap(image.getData());
        this.imageView.setClickable(false);
    }

    public void D(int i) {
        is isVar = this.aA;
        if (isVar != null) {
            if (i == 0) {
                isVar.N();
            } else if (i != 1) {
                isVar.da();
            } else {
                isVar.M();
            }
        }
    }

    void I(boolean z) {
        is isVar = this.aA;
        if (isVar != null) {
            isVar.stop();
        }
        this.lE.setVisibility(8);
        this.imageView.setVisibility(0);
        this.imageView.setImageBitmap(this.lJ);
        this.allowReplay = z;
        if (z) {
            this.playButton.setVisibility(0);
            return;
        }
        this.imageView.setOnClickListener(null);
        this.playButton.setOnClickListener(null);
        setOnClickListener(null);
    }

    @Override // com.my.target.fq.a
    public void J() {
        a aVar;
        if (!(this.aA instanceof iu)) {
            a aVar2 = this.lG;
            if (aVar2 != null) {
                aVar2.e("Playback within no hardware accelerated view is available only with ExoPlayer");
                return;
            }
            return;
        }
        this.gm.setViewMode(1);
        VideoData videoData = this.lF;
        if (videoData != null) {
            this.gm.d(videoData.getWidth(), this.lF.getHeight());
        }
        this.aA.a(this.gm);
        if (!this.aA.isPlaying() || (aVar = this.lG) == null) {
            return;
        }
        aVar.di();
    }

    void J(boolean z) {
        is isVar;
        is isVar2;
        this.playButton.setVisibility(8);
        this.lE.setVisibility(0);
        if (this.lF == null || (isVar = this.aA) == null) {
            return;
        }
        isVar.a(this.lG);
        this.aA.a(this.gm);
        this.gm.d(this.lF.getWidth(), this.lF.getHeight());
        String data = this.lF.getData();
        if (!z || data == null) {
            isVar2 = this.aA;
            data = this.lF.getUrl();
        } else {
            isVar2 = this.aA;
        }
        isVar2.a(Uri.parse(data), this.gm.getContext());
    }

    public void a(ce ceVar) {
        destroy();
        d(ceVar);
    }

    public void a(ce ceVar, int i) {
        if (ceVar.getVideoBanner() != null) {
            b(ceVar, i);
        } else {
            d(ceVar);
        }
    }

    public void destroy() {
        is isVar = this.aA;
        if (isVar != null) {
            isVar.destroy();
        }
        this.aA = null;
    }

    public void ek() {
        this.imageView.setVisibility(8);
        this.lE.setVisibility(8);
    }

    public void em() {
        this.imageView.setOnClickListener(this.lC);
        this.playButton.setOnClickListener(this.lC);
        setOnClickListener(this.lC);
    }

    public FrameLayout getClickableLayout() {
        return this.lD;
    }

    public is getVideoPlayer() {
        return this.aA;
    }

    public void initView() {
        io.a(this.playButton, "play_button");
        io.a(this.imageView, "media_image");
        io.a(this.gm, "video_texture");
        this.imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.imageView.setAdjustViewBounds(true);
        addView(this.gm);
        this.lE.setVisibility(8);
        addView(this.imageView);
        addView(this.lE);
        addView(this.playButton);
        addView(this.lD);
    }

    public boolean isPaused() {
        is isVar = this.aA;
        return isVar != null && isVar.isPaused();
    }

    public boolean isPlaying() {
        is isVar = this.aA;
        return isVar != null && isVar.isPlaying();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((i3 - i) - measuredWidth) / 2;
                int i7 = ((i4 - i2) - measuredHeight) / 2;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i4 = this.lH;
        if (i4 == 0 || (i3 = this.lI) == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
            return;
        }
        if (mode2 == 0 && size2 == 0) {
            size2 = i4;
            size = i3;
            mode = Integer.MIN_VALUE;
            mode2 = Integer.MIN_VALUE;
        }
        if (size2 == 0 || mode2 == 0) {
            size2 = (int) ((size / this.lI) * this.lH);
        }
        if (size == 0 || mode == 0) {
            size = (int) ((size2 / this.lH) * this.lI);
        }
        float f = this.lI / this.lH;
        float f2 = size / f;
        float f3 = size2;
        if (f2 > f3) {
            size = (int) (f * f3);
        } else {
            size2 = (int) f2;
        }
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                int i6 = (childAt == this.imageView || childAt == this.lD || childAt == this.gm) ? 1073741824 : Integer.MIN_VALUE;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(size, i6), View.MeasureSpec.makeMeasureSpec(size2, i6));
            }
        }
        setMeasuredDimension(size, size2);
    }

    public void pause() {
        is isVar = this.aA;
        if (isVar != null) {
            isVar.pause();
            this.imageView.setVisibility(0);
            Bitmap screenShot = this.gm.getScreenShot();
            if (screenShot != null && this.aA.isStarted()) {
                this.imageView.setImageBitmap(screenShot);
            }
            if (this.allowReplay) {
                this.playButton.setVisibility(0);
            }
        }
    }

    public void resume() {
        is isVar = this.aA;
        if (isVar != null) {
            if (this.lF != null) {
                isVar.resume();
                this.imageView.setVisibility(8);
            }
            this.playButton.setVisibility(8);
        }
    }

    public void setInterstitialPromoViewListener(a aVar) {
        this.lG = aVar;
        is isVar = this.aA;
        if (isVar != null) {
            isVar.a(aVar);
        }
    }
}
