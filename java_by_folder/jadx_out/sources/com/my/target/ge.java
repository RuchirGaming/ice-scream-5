package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.my.target.common.views.StarsRatingView;
import com.my.target.nativeads.views.MediaAdView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ge extends ViewGroup {
    static final int jH = io.fi();
    static final int jI = io.fi();
    static final int jJ = io.fi();
    static final int jK = io.fi();
    static final int jL = io.fi();
    static final int jM = io.fi();
    static final int jN = io.fi();
    static final int jO = io.fi();
    static final int jP = io.fi();
    static final int jQ = io.fi();
    static final int jR = io.fi();
    static final int jS = io.fi();
    static final int jT = io.fi();
    private final Button ctaButton;
    private final fq gm;
    private final Button jU;
    private final LinearLayout jV;
    private final TextView jW;
    private final FrameLayout jX;
    private final TextView jY;
    private final gg jZ;
    private final fx ka;
    private final fw kb;
    private final fw kc;
    private final fw kd;
    private final Runnable ke;
    private final c kf;
    private final View.OnClickListener kg;
    private final Bitmap kh;
    private final Bitmap ki;
    private int kj;
    private final int kk;
    private boolean kl;
    private d km;
    private final MediaAdView mediaAdView;
    private final int padding;
    private final StarsRatingView starsRatingView;
    private final TextView titleTextView;
    private final io uiUtils;

    class a implements View.OnClickListener {
        private a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ge.this.km != null) {
                int id = view.getId();
                if (id == ge.jI) {
                    ge.this.km.b(view);
                    return;
                }
                if (id == ge.jJ) {
                    ge.this.km.F();
                    return;
                }
                if (id == ge.jL) {
                    ge.this.km.G();
                    return;
                }
                if (id == ge.jK) {
                    ge.this.km.E();
                } else if (id == ge.jH) {
                    ge.this.km.H();
                } else if (id == ge.jQ) {
                    ge.this.km.I();
                }
            }
        }
    }

    class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ge.this.kj == 2) {
                ge.this.ed();
            }
        }
    }

    class c implements View.OnClickListener {
        private c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ge geVar = ge.this;
            geVar.removeCallbacks(geVar.ke);
            if (ge.this.kj == 2) {
                ge.this.ed();
                return;
            }
            if (ge.this.kj == 0) {
                ge.this.ee();
            }
            ge geVar2 = ge.this;
            geVar2.postDelayed(geVar2.ke, 4000L);
        }
    }

    public interface d {
        void E();

        void F();

        void G();

        void H();

        void I();

        void b(View view);
    }

    public ge(Context context) {
        super(context);
        this.jU = new Button(context);
        this.titleTextView = new TextView(context);
        this.starsRatingView = new StarsRatingView(context);
        this.ctaButton = new Button(context);
        this.jW = new TextView(context);
        this.jX = new FrameLayout(context);
        this.kb = new fw(context);
        this.kc = new fw(context);
        this.kd = new fw(context);
        this.jY = new TextView(context);
        this.mediaAdView = new MediaAdView(context);
        this.jZ = new gg(context);
        this.ka = new fx(context);
        this.jV = new LinearLayout(context);
        this.uiUtils = io.ae(context);
        this.ke = new b();
        this.kf = new c();
        this.kg = new a();
        this.gm = new fq(context);
        this.kh = fj.A(this.uiUtils.L(28));
        this.ki = fj.B(this.uiUtils.L(28));
        io.a(this.jU, "dismiss_button");
        io.a(this.titleTextView, "title_text");
        io.a(this.starsRatingView, "stars_view");
        io.a(this.ctaButton, "cta_button");
        io.a(this.jW, "replay_text");
        io.a(this.jX, "shadow");
        io.a(this.kb, "pause_button");
        io.a(this.kc, "play_button");
        io.a(this.kd, "replay_button");
        io.a(this.jY, "domain_text");
        io.a(this.mediaAdView, "media_view");
        io.a(this.jZ, "video_progress_wheel");
        io.a(this.ka, "sound_button");
        this.kk = this.uiUtils.L(28);
        this.padding = this.uiUtils.L(16);
        dj();
    }

    private void dj() {
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        int i = this.padding;
        this.ka.setId(jQ);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        this.mediaAdView.setId(jT);
        this.mediaAdView.setLayoutParams(layoutParams);
        this.mediaAdView.setId(jP);
        this.mediaAdView.setOnClickListener(this.kf);
        this.mediaAdView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.jX.setBackgroundColor(-1728053248);
        this.jX.setVisibility(8);
        this.jU.setId(jH);
        this.jU.setTextSize(2, 16.0f);
        this.jU.setTransformationMethod(null);
        this.jU.setEllipsize(TextUtils.TruncateAt.END);
        this.jU.setMaxLines(2);
        this.jU.setPadding(i, i, i, i);
        this.jU.setTextColor(-1);
        io.a(this.jU, -2013265920, -1, -1, this.uiUtils.L(1), this.uiUtils.L(4));
        this.titleTextView.setId(jN);
        this.titleTextView.setMaxLines(2);
        this.titleTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.titleTextView.setTextSize(2, 18.0f);
        this.titleTextView.setTextColor(-1);
        io.a(this.ctaButton, -2013265920, -1, -1, this.uiUtils.L(1), this.uiUtils.L(4));
        this.ctaButton.setId(jI);
        this.ctaButton.setTextColor(-1);
        this.ctaButton.setTransformationMethod(null);
        this.ctaButton.setGravity(1);
        this.ctaButton.setTextSize(2, 16.0f);
        this.ctaButton.setLines(1);
        this.ctaButton.setEllipsize(TextUtils.TruncateAt.END);
        this.ctaButton.setMinimumWidth(this.uiUtils.L(100));
        this.ctaButton.setPadding(i, i, i, i);
        this.titleTextView.setShadowLayer(this.uiUtils.L(1), this.uiUtils.L(1), this.uiUtils.L(1), ViewCompat.MEASURED_STATE_MASK);
        this.jY.setId(jO);
        this.jY.setTextColor(-3355444);
        this.jY.setMaxEms(10);
        this.jY.setShadowLayer(this.uiUtils.L(1), this.uiUtils.L(1), this.uiUtils.L(1), ViewCompat.MEASURED_STATE_MASK);
        this.jV.setId(jJ);
        this.jV.setOnClickListener(this.kg);
        this.jV.setGravity(17);
        this.jV.setVisibility(8);
        this.jV.setPadding(this.uiUtils.L(8), 0, this.uiUtils.L(8), 0);
        this.jW.setSingleLine();
        this.jW.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView = this.jW;
        textView.setTypeface(textView.getTypeface(), 1);
        this.jW.setTextColor(-1);
        this.jW.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = this.uiUtils.L(4);
        this.kd.setPadding(this.uiUtils.L(16), this.uiUtils.L(16), this.uiUtils.L(16), this.uiUtils.L(16));
        this.kb.setId(jL);
        this.kb.setOnClickListener(this.kg);
        this.kb.setVisibility(8);
        this.kb.setPadding(this.uiUtils.L(16), this.uiUtils.L(16), this.uiUtils.L(16), this.uiUtils.L(16));
        this.kc.setId(jK);
        this.kc.setOnClickListener(this.kg);
        this.kc.setVisibility(8);
        this.kc.setPadding(this.uiUtils.L(16), this.uiUtils.L(16), this.uiUtils.L(16), this.uiUtils.L(16));
        this.jX.setId(jR);
        Bitmap bitmapS = fj.S(getContext());
        if (bitmapS != null) {
            this.kc.setImageBitmap(bitmapS);
        }
        Bitmap bitmapT = fj.T(getContext());
        if (bitmapT != null) {
            this.kb.setImageBitmap(bitmapT);
        }
        io.a(this.kb, -2013265920, -1, -1, this.uiUtils.L(1), this.uiUtils.L(4));
        io.a(this.kc, -2013265920, -1, -1, this.uiUtils.L(1), this.uiUtils.L(4));
        io.a(this.kd, -2013265920, -1, -1, this.uiUtils.L(1), this.uiUtils.L(4));
        this.starsRatingView.setId(jS);
        this.starsRatingView.setStarSize(this.uiUtils.L(12));
        this.jZ.setId(jM);
        this.jZ.setVisibility(8);
        this.mediaAdView.addView(this.gm, new ViewGroup.LayoutParams(-1, -1));
        addView(this.mediaAdView);
        addView(this.jX);
        addView(this.ka);
        addView(this.jU);
        addView(this.jZ);
        addView(this.jV);
        addView(this.kb);
        addView(this.kc);
        addView(this.starsRatingView);
        addView(this.jY);
        addView(this.ctaButton);
        addView(this.titleTextView);
        this.jV.addView(this.kd);
        this.jV.addView(this.jW, layoutParams2);
        this.ctaButton.setOnClickListener(this.kg);
        this.jU.setOnClickListener(this.kg);
        this.ka.setOnClickListener(this.kg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed() {
        if (this.kj != 0) {
            this.kj = 0;
            this.mediaAdView.getImageView().setVisibility(8);
            this.mediaAdView.getProgressBarView().setVisibility(8);
            this.jV.setVisibility(8);
            this.kc.setVisibility(8);
            this.kb.setVisibility(8);
            this.jX.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ee() {
        if (this.kj != 2) {
            this.kj = 2;
            this.mediaAdView.getImageView().setVisibility(8);
            this.mediaAdView.getProgressBarView().setVisibility(8);
            this.jV.setVisibility(8);
            this.kc.setVisibility(8);
            this.kb.setVisibility(0);
            this.jX.setVisibility(8);
        }
    }

    public void E(boolean z) {
        fx fxVar;
        String str;
        if (z) {
            this.ka.a(this.ki, false);
            fxVar = this.ka;
            str = "sound off";
        } else {
            this.ka.a(this.kh, false);
            fxVar = this.ka;
            str = "sound on";
        }
        fxVar.setContentDescription(str);
    }

    public void a(float f, float f2) {
        if (this.jZ.getVisibility() != 0) {
            this.jZ.setVisibility(0);
        }
        this.jZ.setProgress(f / f2);
        this.jZ.setDigit((int) Math.ceil(f2 - f));
    }

    public void a(cg cgVar, VideoData videoData) {
        cf<VideoData> videoBanner = cgVar.getVideoBanner();
        if (videoBanner == null) {
            return;
        }
        this.jZ.setMax(cgVar.getDuration());
        this.kl = videoBanner.isAllowReplay();
        this.ctaButton.setText(cgVar.getCtaText());
        this.titleTextView.setText(cgVar.getTitle());
        if ("store".equals(cgVar.getNavigationType())) {
            this.jY.setVisibility(8);
            if (cgVar.getVotes() == 0 || cgVar.getRating() <= 0.0f) {
                this.starsRatingView.setVisibility(8);
            } else {
                this.starsRatingView.setVisibility(0);
                this.starsRatingView.setRating(cgVar.getRating());
            }
        } else {
            this.starsRatingView.setVisibility(8);
            this.jY.setVisibility(0);
            this.jY.setText(cgVar.getDomain());
        }
        this.jU.setText(videoBanner.getCloseActionText());
        this.jW.setText(videoBanner.getReplayActionText());
        Bitmap bitmapR = fj.R(getContext());
        if (bitmapR != null) {
            this.kd.setImageBitmap(bitmapR);
        }
        this.mediaAdView.setPlaceHolderDimension(videoData.getWidth(), videoData.getHeight());
        ImageData image = cgVar.getImage();
        if (image != null) {
            this.mediaAdView.getImageView().setImageBitmap(image.getBitmap());
        }
    }

    public void dY() {
        if (this.kj != 4) {
            this.kj = 4;
            this.mediaAdView.getImageView().setVisibility(0);
            this.mediaAdView.getProgressBarView().setVisibility(8);
            if (this.kl) {
                this.jV.setVisibility(0);
                this.jX.setVisibility(0);
            }
            this.kc.setVisibility(8);
            this.kb.setVisibility(8);
            this.jZ.setVisibility(8);
        }
    }

    public void dZ() {
        if (this.kj != 3) {
            this.kj = 3;
            this.mediaAdView.getProgressBarView().setVisibility(0);
            this.jV.setVisibility(8);
            this.kc.setVisibility(8);
            this.kb.setVisibility(8);
            this.jX.setVisibility(8);
        }
    }

    public void ea() {
        if (this.kj != 1) {
            this.kj = 1;
            this.mediaAdView.getImageView().setVisibility(0);
            this.mediaAdView.getProgressBarView().setVisibility(8);
            this.jV.setVisibility(8);
            this.kc.setVisibility(0);
            this.kb.setVisibility(8);
            this.jX.setVisibility(0);
        }
    }

    public void eb() {
        int i = this.kj;
        if (i == 0 || i == 2) {
            return;
        }
        this.kj = 0;
        this.mediaAdView.getImageView().setVisibility(8);
        this.mediaAdView.getProgressBarView().setVisibility(8);
        this.jV.setVisibility(8);
        this.kc.setVisibility(8);
        if (this.kj != 2) {
            this.kb.setVisibility(8);
        }
    }

    public void ec() {
        this.mediaAdView.getImageView().setVisibility(0);
    }

    public fq getAdVideoView() {
        return this.gm;
    }

    public MediaAdView getMediaAdView() {
        return this.mediaAdView;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int measuredWidth = this.mediaAdView.getMeasuredWidth();
        int measuredHeight = this.mediaAdView.getMeasuredHeight();
        int i7 = (i5 - measuredWidth) >> 1;
        int i8 = (i6 - measuredHeight) >> 1;
        this.mediaAdView.layout(i7, i8, measuredWidth + i7, measuredHeight + i8);
        this.jX.layout(this.mediaAdView.getLeft(), this.mediaAdView.getTop(), this.mediaAdView.getRight(), this.mediaAdView.getBottom());
        int measuredWidth2 = this.kc.getMeasuredWidth();
        int i9 = i3 >> 1;
        int i10 = measuredWidth2 >> 1;
        int i11 = i4 >> 1;
        int measuredHeight2 = this.kc.getMeasuredHeight() >> 1;
        this.kc.layout(i9 - i10, i11 - measuredHeight2, i10 + i9, measuredHeight2 + i11);
        int measuredWidth3 = this.kb.getMeasuredWidth();
        int i12 = measuredWidth3 >> 1;
        int measuredHeight3 = this.kb.getMeasuredHeight() >> 1;
        this.kb.layout(i9 - i12, i11 - measuredHeight3, i12 + i9, measuredHeight3 + i11);
        int measuredWidth4 = this.jV.getMeasuredWidth();
        int i13 = measuredWidth4 >> 1;
        int measuredHeight4 = this.jV.getMeasuredHeight() >> 1;
        this.jV.layout(i9 - i13, i11 - measuredHeight4, i9 + i13, i11 + measuredHeight4);
        Button button = this.jU;
        int i14 = this.padding;
        button.layout(i14, i14, button.getMeasuredWidth() + i14, this.padding + this.jU.getMeasuredHeight());
        if (i5 <= i6) {
            this.ka.layout(((this.mediaAdView.getRight() - this.padding) - this.ka.getMeasuredWidth()) + this.ka.getPadding(), ((this.mediaAdView.getBottom() - this.padding) - this.ka.getMeasuredHeight()) + this.ka.getPadding(), (this.mediaAdView.getRight() - this.padding) + this.ka.getPadding(), (this.mediaAdView.getBottom() - this.padding) + this.ka.getPadding());
            TextView textView = this.titleTextView;
            int i15 = i5 >> 1;
            textView.layout(i15 - (textView.getMeasuredWidth() >> 1), this.mediaAdView.getBottom() + this.padding, (this.titleTextView.getMeasuredWidth() >> 1) + i15, this.mediaAdView.getBottom() + this.padding + this.titleTextView.getMeasuredHeight());
            StarsRatingView starsRatingView = this.starsRatingView;
            starsRatingView.layout(i15 - (starsRatingView.getMeasuredWidth() >> 1), this.titleTextView.getBottom() + this.padding, (this.starsRatingView.getMeasuredWidth() >> 1) + i15, this.titleTextView.getBottom() + this.padding + this.starsRatingView.getMeasuredHeight());
            TextView textView2 = this.jY;
            textView2.layout(i15 - (textView2.getMeasuredWidth() >> 1), this.titleTextView.getBottom() + this.padding, (this.jY.getMeasuredWidth() >> 1) + i15, this.titleTextView.getBottom() + this.padding + this.jY.getMeasuredHeight());
            Button button2 = this.ctaButton;
            button2.layout(i15 - (button2.getMeasuredWidth() >> 1), this.starsRatingView.getBottom() + this.padding, i15 + (this.ctaButton.getMeasuredWidth() >> 1), this.starsRatingView.getBottom() + this.padding + this.ctaButton.getMeasuredHeight());
            this.jZ.layout(this.padding, (this.mediaAdView.getBottom() - this.padding) - this.jZ.getMeasuredHeight(), this.padding + this.jZ.getMeasuredWidth(), this.mediaAdView.getBottom() - this.padding);
            return;
        }
        int iMax = Math.max(this.ctaButton.getMeasuredHeight(), Math.max(this.titleTextView.getMeasuredHeight(), this.starsRatingView.getMeasuredHeight()));
        Button button3 = this.ctaButton;
        int measuredWidth5 = (i5 - this.padding) - button3.getMeasuredWidth();
        int measuredHeight5 = ((i6 - this.padding) - this.ctaButton.getMeasuredHeight()) - ((iMax - this.ctaButton.getMeasuredHeight()) >> 1);
        int i16 = this.padding;
        button3.layout(measuredWidth5, measuredHeight5, i5 - i16, (i6 - i16) - ((iMax - this.ctaButton.getMeasuredHeight()) >> 1));
        this.ka.layout((this.ctaButton.getRight() - this.ka.getMeasuredWidth()) + this.ka.getPadding(), (((this.mediaAdView.getBottom() - (this.padding << 1)) - this.ka.getMeasuredHeight()) - iMax) + this.ka.getPadding(), this.ctaButton.getRight() + this.ka.getPadding(), ((this.mediaAdView.getBottom() - (this.padding << 1)) - iMax) + this.ka.getPadding());
        StarsRatingView starsRatingView2 = this.starsRatingView;
        int left = (this.ctaButton.getLeft() - this.padding) - this.starsRatingView.getMeasuredWidth();
        int measuredHeight6 = ((i6 - this.padding) - this.starsRatingView.getMeasuredHeight()) - ((iMax - this.starsRatingView.getMeasuredHeight()) >> 1);
        int left2 = this.ctaButton.getLeft();
        int i17 = this.padding;
        starsRatingView2.layout(left, measuredHeight6, left2 - i17, (i6 - i17) - ((iMax - this.starsRatingView.getMeasuredHeight()) >> 1));
        TextView textView3 = this.jY;
        int left3 = (this.ctaButton.getLeft() - this.padding) - this.jY.getMeasuredWidth();
        int measuredHeight7 = ((i6 - this.padding) - this.jY.getMeasuredHeight()) - ((iMax - this.jY.getMeasuredHeight()) >> 1);
        int left4 = this.ctaButton.getLeft();
        int i18 = this.padding;
        textView3.layout(left3, measuredHeight7, left4 - i18, (i6 - i18) - ((iMax - this.jY.getMeasuredHeight()) >> 1));
        int iMin = Math.min(this.starsRatingView.getLeft(), this.jY.getLeft());
        TextView textView4 = this.titleTextView;
        int measuredWidth6 = (iMin - this.padding) - textView4.getMeasuredWidth();
        int measuredHeight8 = ((i6 - this.padding) - this.titleTextView.getMeasuredHeight()) - ((iMax - this.titleTextView.getMeasuredHeight()) >> 1);
        int i19 = this.padding;
        textView4.layout(measuredWidth6, measuredHeight8, iMin - i19, (i6 - i19) - ((iMax - this.titleTextView.getMeasuredHeight()) >> 1));
        gg ggVar = this.jZ;
        int i20 = this.padding;
        ggVar.layout(i20, ((i6 - i20) - ggVar.getMeasuredHeight()) - ((iMax - this.jZ.getMeasuredHeight()) >> 1), this.padding + this.jZ.getMeasuredWidth(), (i6 - this.padding) - ((iMax - this.jZ.getMeasuredHeight()) >> 1));
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.ka.measure(View.MeasureSpec.makeMeasureSpec(this.kk, 1073741824), View.MeasureSpec.makeMeasureSpec(this.kk, 1073741824));
        this.jZ.measure(View.MeasureSpec.makeMeasureSpec(this.kk, 1073741824), View.MeasureSpec.makeMeasureSpec(this.kk, 1073741824));
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.mediaAdView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        int i3 = this.padding;
        int i4 = size - (i3 << 1);
        int i5 = size2 - (i3 << 1);
        this.jU.measure(View.MeasureSpec.makeMeasureSpec(i4 / 2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
        this.kb.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
        this.kc.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
        this.jV.measure(View.MeasureSpec.makeMeasureSpec(i4 - (this.padding * 4), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
        this.starsRatingView.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
        this.jX.measure(View.MeasureSpec.makeMeasureSpec(this.mediaAdView.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.mediaAdView.getMeasuredHeight(), 1073741824));
        this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec(i4 - (this.padding * 4), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
        this.titleTextView.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
        this.jY.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
        if (size > size2) {
            int measuredWidth = this.ctaButton.getMeasuredWidth();
            int measuredWidth2 = this.titleTextView.getMeasuredWidth();
            if (this.jZ.getMeasuredWidth() + measuredWidth2 + Math.max(this.starsRatingView.getMeasuredWidth(), this.jY.getMeasuredWidth()) + measuredWidth + (this.padding * 3) > i4) {
                int measuredWidth3 = (i4 - this.jZ.getMeasuredWidth()) - (this.padding * 3);
                int i6 = measuredWidth3 / 3;
                this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
                this.starsRatingView.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
                this.jY.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
                this.titleTextView.measure(View.MeasureSpec.makeMeasureSpec(((measuredWidth3 - this.ctaButton.getMeasuredWidth()) - this.jY.getMeasuredWidth()) - this.starsRatingView.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
            }
        }
        setMeasuredDimension(size, size2);
    }

    public void setVideoDialogViewListener(d dVar) {
        this.km = dVar;
    }
}
