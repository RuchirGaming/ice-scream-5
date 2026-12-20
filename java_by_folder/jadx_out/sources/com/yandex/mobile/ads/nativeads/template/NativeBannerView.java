package com.yandex.mobile.ads.nativeads.template;

import android.R;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.yandex.mobile.ads.impl.ad;
import com.yandex.mobile.ads.impl.aoh;
import com.yandex.mobile.ads.impl.aoi;
import com.yandex.mobile.ads.impl.aoj;
import com.yandex.mobile.ads.impl.fe;
import com.yandex.mobile.ads.impl.fo;
import com.yandex.mobile.ads.nativeads.MediaView;
import com.yandex.mobile.ads.nativeads.NativeAdAssets;
import com.yandex.mobile.ads.nativeads.NativeAdException;
import com.yandex.mobile.ads.nativeads.NativeAdImage;
import com.yandex.mobile.ads.nativeads.NativeAdImageLoadingListener;
import com.yandex.mobile.ads.nativeads.NativeAdMedia;
import com.yandex.mobile.ads.nativeads.NativeAdType;
import com.yandex.mobile.ads.nativeads.NativeGenericAd;
import com.yandex.mobile.ads.nativeads.ae;
import com.yandex.mobile.ads.nativeads.bg;
import com.yandex.mobile.ads.nativeads.template.appearance.NativeTemplateAppearance;
import com.yandex.mobile.ads.nativeads.v;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class NativeBannerView extends v<bg> {
    private MediaView A;
    private LinearLayout B;
    private NativeAdType C;
    private NativeAdAssets D;
    private f E;
    private e F;
    private NativeGenericAd G;
    private c H;
    private final NativeAdImageLoadingListener I;
    private final fe a;
    private NativeTemplateAppearance b;
    private TextView c;
    private TextView d;
    private Button e;
    private TextView f;
    private Button g;
    private ImageView h;
    private h i;
    private TextView j;
    private TextView k;
    private ImageView l;
    private g m;
    private TextView n;
    private ImageView o;
    private ImageView p;
    private LinearLayout q;
    private final int r;
    private final int s;
    private final int t;
    private FrameLayout u;
    private LinearLayout v;
    private LinearLayout w;
    private LinearLayout x;
    private ImageView y;
    private LinearLayout z;

    public NativeBannerView(Context context) {
        super(context);
        this.r = fo.a(getContext(), 4.0f);
        this.s = fo.a(getContext(), 8.0f);
        this.t = fo.a(getContext(), 12.0f);
        this.I = new NativeAdImageLoadingListener() { // from class: com.yandex.mobile.ads.nativeads.template.NativeBannerView.1
            @Override // com.yandex.mobile.ads.nativeads.NativeAdImageLoadingListener
            public final void onFinishLoadingImages() {
                if (NativeBannerView.this.G != null) {
                    NativeBannerView.this.G.removeImageLoadingListener(this);
                }
                NativeBannerView.this.H.a();
            }
        };
        this.a = new fe();
        o();
    }

    public NativeBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = fo.a(getContext(), 4.0f);
        this.s = fo.a(getContext(), 8.0f);
        this.t = fo.a(getContext(), 12.0f);
        this.I = new NativeAdImageLoadingListener() { // from class: com.yandex.mobile.ads.nativeads.template.NativeBannerView.1
            @Override // com.yandex.mobile.ads.nativeads.NativeAdImageLoadingListener
            public final void onFinishLoadingImages() {
                if (NativeBannerView.this.G != null) {
                    NativeBannerView.this.G.removeImageLoadingListener(this);
                }
                NativeBannerView.this.H.a();
            }
        };
        this.a = new fe();
        o();
    }

    public NativeBannerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = fo.a(getContext(), 4.0f);
        this.s = fo.a(getContext(), 8.0f);
        this.t = fo.a(getContext(), 12.0f);
        this.I = new NativeAdImageLoadingListener() { // from class: com.yandex.mobile.ads.nativeads.template.NativeBannerView.1
            @Override // com.yandex.mobile.ads.nativeads.NativeAdImageLoadingListener
            public final void onFinishLoadingImages() {
                if (NativeBannerView.this.G != null) {
                    NativeBannerView.this.G.removeImageLoadingListener(this);
                }
                NativeBannerView.this.H.a();
            }
        };
        this.a = new fe();
        o();
    }

    public final void applyAppearance(NativeTemplateAppearance nativeTemplateAppearance) {
        if (nativeTemplateAppearance == null || nativeTemplateAppearance.equals(this.b)) {
            return;
        }
        this.b = nativeTemplateAppearance;
        O();
    }

    public final void setAd(NativeGenericAd nativeGenericAd) {
        NativeAdImage image;
        NativeGenericAd nativeGenericAd2 = this.G;
        if (nativeGenericAd2 != nativeGenericAd) {
            if (nativeGenericAd2 != null) {
                try {
                    nativeGenericAd2.removeImageLoadingListener(this.I);
                } catch (NativeAdException unused) {
                    return;
                }
            }
            nativeGenericAd.addImageLoadingListener(this.I);
            this.C = nativeGenericAd.getAdType();
            NativeAdAssets adAssets = nativeGenericAd.getAdAssets();
            this.D = adAssets;
            this.E = new f(adAssets, this.C);
            this.F = new e(this.D, this.C);
            new aoh(getContext(), this.D).a(this.g, this.u, this.t);
            ((ae) nativeGenericAd).a(this);
            int i = 0;
            if (this.F != null && (image = this.D.getImage()) != null && e.b(image)) {
                this.p.setVisibility(0);
                i = 8;
            }
            this.q.setVisibility(i);
            this.G = nativeGenericAd;
        }
    }

    private void o() {
        this.b = new NativeTemplateAppearance.Builder().build();
        this.p = H();
        this.q = r();
        p();
        addView(this.p, new ViewGroup.LayoutParams(-1, -2));
        addView(this.q, new ViewGroup.LayoutParams(-1, -1));
        addView(this.u);
        q();
        this.H = new c(this.o, this.l, this.h, this.y, this.p);
        O();
    }

    private void p() {
        int iA = fo.a(getContext(), this.b.getBannerAppearance().getContentPadding().getRight()) - this.s;
        aoj aojVar = new aoj(getContext());
        this.u = new aoi(getContext()).a();
        Button buttonA = aojVar.a(iA, this.r);
        this.g = buttonA;
        this.u.addView(buttonA);
        this.u.setVisibility(8);
    }

    @Override // com.yandex.mobile.ads.nativeads.v, android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        NativeGenericAd nativeGenericAd = this.G;
        if (nativeGenericAd != null) {
            nativeGenericAd.addImageLoadingListener(this.I);
        }
    }

    @Override // com.yandex.mobile.ads.nativeads.v, android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        NativeGenericAd nativeGenericAd = this.G;
        if (nativeGenericAd != null) {
            nativeGenericAd.removeImageLoadingListener(this.I);
        }
        super.onDetachedFromWindow();
    }

    private void q() {
        this.p.setVisibility(8);
        this.q.setVisibility(8);
    }

    private LinearLayout r() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        View viewX = x();
        View viewD = D();
        View viewS = s();
        View viewT = t();
        View viewM = M();
        linearLayout.addView(viewX);
        linearLayout.addView(viewD);
        linearLayout.addView(viewS);
        linearLayout.addView(viewT);
        linearLayout.addView(viewM);
        return linearLayout;
    }

    private View s() {
        this.z = u();
        ImageView imageViewV = v();
        this.y = imageViewV;
        this.z.addView(imageViewV);
        return this.z;
    }

    private View t() {
        this.B = u();
        MediaView mediaViewW = w();
        this.A = mediaViewW;
        this.B.addView(mediaViewW);
        return this.B;
    }

    private LinearLayout u() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    private ImageView v() {
        ImageView imageView = new ImageView(getContext());
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        return imageView;
    }

    private MediaView w() {
        MediaView mediaView = new MediaView(getContext());
        mediaView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        return mediaView;
    }

    private View x() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.v = linearLayout;
        linearLayout.setOrientation(0);
        this.v.setGravity(17);
        this.v.setWeightSum(4.0f);
        View viewY = y();
        View viewZ = z();
        this.v.addView(B());
        this.v.addView(viewZ);
        this.v.addView(viewY);
        return this.v;
    }

    private View y() {
        View view = new View(getContext());
        view.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1.0f));
        return view;
    }

    private View z() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setGravity(17);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 2.0f));
        h hVarA = A();
        this.i = hVarA;
        linearLayout.addView(hVarA);
        return linearLayout;
    }

    private h A() {
        h hVar = new h(getContext());
        hVar.setEllipsize(TextUtils.TruncateAt.END);
        hVar.setMaxLines(1);
        hVar.setGravity(17);
        hVar.setPadding(0, 0, 0, fo.a(getContext(), 4.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        hVar.setLayoutParams(layoutParams);
        return hVar;
    }

    private View B() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewC = C();
        this.c = textViewC;
        linearLayout.addView(textViewC);
        return linearLayout;
    }

    private TextView C() {
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        textView.setGravity(GravityCompat.START);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.rightMargin = this.r;
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    private View D() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        this.w.setBaselineAligned(false);
        View viewF = F();
        View viewI = I();
        this.w.addView(viewF);
        this.w.addView(viewI);
        return this.w;
    }

    private View E() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.x = linearLayout;
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = this.s;
        this.x.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        g gVar = new g(getContext(), null, R.attr.ratingBarStyleSmall);
        gVar.setNumStars(5);
        gVar.setStepSize(0.5f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.rightMargin = this.s;
        gVar.setLayoutParams(layoutParams2);
        this.m = gVar;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.n = textView;
        linearLayout2.addView(this.m);
        linearLayout2.addView(this.n);
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(5);
        linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        Button button = new Button(getContext(), null, R.attr.borderlessButtonStyle);
        button.setEllipsize(TextUtils.TruncateAt.END);
        button.setMaxLines(1);
        button.setTransformationMethod(null);
        int iA = fo.a(getContext(), 26.0f);
        button.setMinimumHeight(iA);
        button.setMinHeight(iA);
        button.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.e = button;
        linearLayout3.addView(button);
        this.x.addView(linearLayout2);
        this.x.addView(linearLayout3);
        return this.x;
    }

    private View F() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = this.r;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(layoutParams);
        this.l = H();
        this.h = H();
        this.o = G();
        frameLayout.addView(this.l);
        frameLayout.addView(this.h);
        frameLayout.addView(this.o);
        return frameLayout;
    }

    private ImageView G() {
        ImageView imageView = new ImageView(getContext());
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return imageView;
    }

    private ImageView H() {
        ImageView imageView = new ImageView(getContext());
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return imageView;
    }

    private View I() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        this.j = J();
        this.d = K();
        this.f = L();
        linearLayout.addView(this.j);
        linearLayout.addView(this.d);
        linearLayout.addView(this.f);
        linearLayout.addView(E());
        return linearLayout;
    }

    private TextView J() {
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(2);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        return textView;
    }

    private TextView K() {
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(3);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        return textView;
    }

    private TextView L() {
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        return textView;
    }

    private View M() {
        TextView textViewN = N();
        this.k = textViewN;
        return textViewN;
    }

    private TextView N() {
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return textView;
    }

    private void O() {
        P();
        Q();
        S();
        T();
        invalidate();
        requestLayout();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.template.NativeBannerView$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SizeConstraint.SizeConstraintType.values().length];
            a = iArr;
            try {
                iArr[SizeConstraint.SizeConstraintType.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SizeConstraint.SizeConstraintType.FIXED_RATIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SizeConstraint.SizeConstraintType.PREFERRED_RATIO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static b a(SizeConstraint sizeConstraint) {
        int i = AnonymousClass2.a[sizeConstraint.getSizeConstraintType().ordinal()];
        if (i == 1) {
            return new b.a(sizeConstraint.getValue());
        }
        if (i == 2) {
            return new b.C0209b(sizeConstraint.getValue());
        }
        if (i == 3) {
            return new b.c(sizeConstraint.getValue());
        }
        return new b.c(sizeConstraint.getValue());
    }

    private void P() {
        ab();
        ac();
        ad();
        ae();
    }

    private void Q() {
        this.e.setTextColor(this.b.getCallToActionAppearance().getTextAppearance().getTextColor());
        this.e.setTextSize(this.b.getCallToActionAppearance().getTextAppearance().getTextSize());
        this.e.setTypeface(Typeface.create(this.b.getCallToActionAppearance().getTextAppearance().getFontFamilyName(), this.b.getCallToActionAppearance().getTextAppearance().getFontStyle()));
        R();
    }

    private void R() {
        float[] fArr = new float[8];
        Arrays.fill(fArr, fo.a(getContext(), 5.0f));
        RoundRectShape roundRectShape = new RoundRectShape(fArr, null, fArr);
        ShapeDrawable shapeDrawable = new ShapeDrawable(roundRectShape);
        shapeDrawable.getPaint().setColor(this.b.getCallToActionAppearance().getPressedColor());
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(roundRectShape);
        shapeDrawable2.getPaint().setColor(this.b.getCallToActionAppearance().getNormalColor());
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, shapeDrawable);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, shapeDrawable);
        stateListDrawable.addState(new int[0], shapeDrawable2);
        int iA = fo.a(getContext(), this.b.getCallToActionAppearance().getBorderWidth());
        ShapeDrawable shapeDrawable3 = new ShapeDrawable();
        shapeDrawable3.setShape(roundRectShape);
        Paint paint = shapeDrawable3.getPaint();
        paint.setColor(this.b.getCallToActionAppearance().getBorderColor());
        paint.setStrokeWidth(iA);
        paint.setStyle(Paint.Style.STROKE);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{stateListDrawable, shapeDrawable3});
        if (Build.VERSION.SDK_INT >= 16) {
            this.e.setBackground(layerDrawable);
        } else {
            this.e.setBackgroundDrawable(layerDrawable);
        }
    }

    private void S() {
        LayerDrawable layerDrawable = (LayerDrawable) this.m.getProgressDrawable();
        layerDrawable.getDrawable(2).setColorFilter(this.b.getRatingAppearance().getProgressStarColor(), PorterDuff.Mode.SRC_ATOP);
        layerDrawable.getDrawable(1).setColorFilter(this.b.getRatingAppearance().getBackgroundStarColor(), PorterDuff.Mode.SRC_ATOP);
        layerDrawable.getDrawable(0).setColorFilter(this.b.getRatingAppearance().getBackgroundStarColor(), PorterDuff.Mode.SRC_ATOP);
    }

    private void T() {
        U();
        V();
        W();
        X();
        Y();
        Z();
        aa();
    }

    private void U() {
        this.c.setTypeface(Typeface.create(this.b.getAgeAppearance().getFontFamilyName(), this.b.getAgeAppearance().getFontStyle()));
        this.c.setTextColor(this.b.getAgeAppearance().getTextColor());
        this.c.setTextSize(2, this.b.getAgeAppearance().getTextSize());
    }

    private void V() {
        this.d.setTypeface(Typeface.create(this.b.getBodyAppearance().getFontFamilyName(), this.b.getBodyAppearance().getFontStyle()));
        this.d.setTextColor(this.b.getBodyAppearance().getTextColor());
        this.d.setTextSize(2, this.b.getBodyAppearance().getTextSize());
    }

    private void W() {
        this.f.setTypeface(Typeface.create(this.b.getDomainAppearance().getFontFamilyName(), this.b.getDomainAppearance().getFontStyle()));
        this.f.setTextColor(this.b.getDomainAppearance().getTextColor());
        this.f.setTextSize(2, this.b.getDomainAppearance().getTextSize());
    }

    private void X() {
        this.n.setTypeface(Typeface.create(this.b.getReviewCountAppearance().getFontFamilyName(), this.b.getReviewCountAppearance().getFontStyle()));
        this.n.setTextColor(this.b.getReviewCountAppearance().getTextColor());
        this.n.setTextSize(2, this.b.getReviewCountAppearance().getTextSize());
    }

    private void Y() {
        this.i.setTypeface(Typeface.create(this.b.getSponsoredAppearance().getFontFamilyName(), this.b.getSponsoredAppearance().getFontStyle()));
        this.i.setTextColor(this.b.getSponsoredAppearance().getTextColor());
        this.i.setTextSize(2, this.b.getSponsoredAppearance().getTextSize());
    }

    private void Z() {
        this.j.setTypeface(Typeface.create(this.b.getTitleAppearance().getFontFamilyName(), this.b.getTitleAppearance().getFontStyle()));
        this.j.setTextColor(this.b.getTitleAppearance().getTextColor());
        this.j.setTextSize(2, this.b.getTitleAppearance().getTextSize());
    }

    private void aa() {
        this.k.setTypeface(Typeface.create(this.b.getWarningAppearance().getFontFamilyName(), this.b.getWarningAppearance().getFontStyle()));
        this.k.setTextColor(this.b.getWarningAppearance().getTextColor());
        this.k.setTextSize(2, this.b.getWarningAppearance().getTextSize());
    }

    private void ab() {
        int iA = fo.a(getContext(), this.b.getBannerAppearance().getBorderWidth());
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RectShape());
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(this.b.getBannerAppearance().getBackgroundColor());
        paint.setStyle(Paint.Style.FILL);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable();
        shapeDrawable2.setShape(new RectShape());
        Paint paint2 = shapeDrawable2.getPaint();
        paint2.setColor(this.b.getBannerAppearance().getBorderColor());
        paint2.setStrokeWidth(iA * 2.0f);
        paint2.setStyle(Paint.Style.STROKE);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, shapeDrawable2});
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(layerDrawable);
        } else {
            setBackgroundDrawable(layerDrawable);
        }
        setPadding(iA, iA, iA, iA);
    }

    private void ac() {
        int iA = fo.a(getContext(), this.b.getBannerAppearance().getContentPadding().getLeft());
        int iA2 = fo.a(getContext(), this.b.getBannerAppearance().getContentPadding().getRight());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(iA, this.s, iA2, this.r);
        this.v.setLayoutParams(layoutParams);
        this.v.invalidate();
    }

    private void ad() {
        int iA = fo.a(getContext(), this.b.getBannerAppearance().getContentPadding().getLeft());
        int iA2 = fo.a(getContext(), this.b.getBannerAppearance().getContentPadding().getRight());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = iA;
        layoutParams.rightMargin = iA2;
        layoutParams.bottomMargin = this.r;
        this.w.setLayoutParams(layoutParams);
        this.w.invalidate();
    }

    private void a(int i) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.w.getLayoutParams();
        layoutParams.leftMargin = i;
        this.w.setLayoutParams(layoutParams);
    }

    private void ae() {
        int iA = fo.a(getContext(), this.b.getBannerAppearance().getContentPadding().getLeft());
        int iA2 = fo.a(getContext(), this.b.getBannerAppearance().getContentPadding().getRight());
        TextView textView = this.k;
        int i = this.r;
        textView.setPadding(iA, i, iA2, i);
        this.k.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected final void onMeasure(int i, int i2) {
        LinearLayout.LayoutParams layoutParams;
        int iA;
        int iRound;
        if (this.F != null) {
            int size = View.MeasureSpec.getSize(i) - (fe.a(getContext(), this.b.getBannerAppearance().getBorderWidth()) * 2);
            if (size < 0) {
                size = 0;
            }
            e eVar = this.F;
            Context context = getContext();
            int iA2 = fo.a(context, this.b.getBannerAppearance().getContentPadding().getLeft());
            int iA3 = fo.a(context, this.b.getBannerAppearance().getContentPadding().getRight());
            if (eVar.a() || eVar.b() || eVar.c()) {
                int iRound2 = Math.round((size - iA2) - iA3);
                int iA4 = fo.a(getContext(), this.b.getBannerAppearance().getImageMargins().getLeft()) + fo.a(context, iA2);
                int iA5 = fo.a(getContext(), this.b.getBannerAppearance().getImageMargins().getRight());
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(0, 0);
                if (eVar.a()) {
                    NativeAdImage favicon = this.D.getFavicon();
                    b.d dVarA = a(this.b.getFaviconAppearance().getWidthConstraint()).a(getContext(), iRound2, favicon.getWidth(), favicon.getHeight());
                    int iA6 = fo.a(getContext(), 5.0f);
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(dVarA.a(), dVarA.b());
                    layoutParams3.leftMargin = iA4;
                    layoutParams3.rightMargin = iA6;
                    layoutParams2 = layoutParams3;
                }
                this.o.setLayoutParams(layoutParams2);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(0, 0);
                if (eVar.b()) {
                    layoutParams4 = a(this.D.getIcon(), iRound2, iA4, iA5);
                }
                this.l.setLayoutParams(layoutParams4);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(0, 0);
                if (eVar.c()) {
                    layoutParams5 = a(this.D.getImage(), iRound2, iA4, iA5);
                }
                this.h.setLayoutParams(layoutParams5);
                a(0);
            } else {
                FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(0, 0);
                this.o.setLayoutParams(layoutParams6);
                this.l.setLayoutParams(layoutParams6);
                this.h.setLayoutParams(layoutParams6);
                a(iA2);
            }
            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, 0);
            if (eVar.d()) {
                NativeAdImage image = this.D.getImage();
                int width = image.getWidth();
                int height = image.getHeight();
                float width2 = image.getWidth();
                float height2 = image.getHeight();
                if (height2 != 0.0f && width2 / height2 < 1.0f) {
                    iA = Math.round((size * 3) / 4);
                    iRound = Math.round((iA / height) * width);
                } else {
                    iA = a(size, width, height);
                    iRound = size;
                }
                float width3 = image.getWidth();
                float height3 = image.getHeight();
                if (!(height3 != 0.0f && width3 / height3 > 1.5f)) {
                    iA = Math.round(iA * 0.8f);
                }
                layoutParams7 = new LinearLayout.LayoutParams(iRound, iA);
                layoutParams7.topMargin = this.r;
                layoutParams7.gravity = 1;
            }
            this.z.setLayoutParams(layoutParams7);
            if (Build.VERSION.SDK_INT <= 17) {
                FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(0, 0);
                if (eVar.e()) {
                    NativeAdImage image2 = this.D.getImage();
                    layoutParams8 = new FrameLayout.LayoutParams(size, a(size, image2.getWidth(), image2.getHeight()));
                }
                this.p.setLayoutParams(layoutParams8);
            }
            e eVar2 = this.F;
            LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, 0);
            NativeAdMedia media = this.D.getMedia();
            if (media != null && eVar2.f()) {
                layoutParams9 = new LinearLayout.LayoutParams(size, new ad(media.getAspectRatio()).b(size));
            }
            this.B.setLayoutParams(layoutParams9);
            if (this.E.c()) {
                if (this.E.b()) {
                    ((ViewManager) this.x.getParent()).removeView(this.x);
                    LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, -2);
                    if (this.E.a()) {
                        layoutParams10.topMargin = this.t;
                    } else {
                        layoutParams10.topMargin = this.r;
                    }
                    layoutParams10.bottomMargin = this.s;
                    this.x.setLayoutParams(layoutParams10);
                    this.x.setPadding(fo.a(getContext(), this.b.getBannerAppearance().getContentPadding().getLeft()), 0, fo.a(getContext(), this.b.getBannerAppearance().getContentPadding().getRight()), 0);
                    LinearLayout linearLayout = this.q;
                    linearLayout.addView(this.x, linearLayout.getChildCount() - 1);
                } else {
                    ((ViewManager) this.x.getParent()).removeView(this.x);
                    this.x.setPadding(0, 0, 0, 0);
                    LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams11.topMargin = this.s;
                    layoutParams11.bottomMargin = this.s;
                    ((ViewManager) this.f.getParent()).addView(this.x, layoutParams11);
                }
                if (this.E.d()) {
                    layoutParams = new LinearLayout.LayoutParams(-1, -2);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -2);
                }
                this.e.setLayoutParams(layoutParams);
            } else {
                this.x.setLayoutParams(new LinearLayout.LayoutParams(0, 0));
            }
            int iRound3 = Math.round(size * 0.4f);
            this.e.setMinWidth(iRound3);
            this.e.setMinimumWidth(iRound3);
            if (this.E.f()) {
                TextView textView = this.k;
                if (this.E.e()) {
                    textView.setBackgroundColor(0);
                } else {
                    textView.setBackgroundColor(fo.a(textView.getCurrentTextColor(), 92.0f));
                }
                this.k.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            }
        }
        super.onMeasure(i, i2);
    }

    private FrameLayout.LayoutParams a(NativeAdImage nativeAdImage, int i, int i2, int i3) {
        b.d dVarA = a(this.b.getImageAppearance().getWidthConstraint()).a(getContext(), i, nativeAdImage.getWidth(), nativeAdImage.getHeight());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dVarA.a(), dVarA.b());
        layoutParams.leftMargin = i2;
        layoutParams.rightMargin = i3;
        return layoutParams;
    }

    private static int a(int i, int i2, int i3) {
        if (i2 == 0) {
            return i3;
        }
        return Math.round(i3 * (i / i2));
    }

    final TextView a() {
        return this.c;
    }

    final TextView b() {
        return this.d;
    }

    final Button c() {
        return this.e;
    }

    final TextView d() {
        return this.f;
    }

    final ImageView e() {
        NativeAdImage image;
        ImageView imageView = this.h;
        if (this.F == null || (image = this.D.getImage()) == null) {
            return imageView;
        }
        if (e.b(image)) {
            return this.p;
        }
        return e.a(image) ? this.y : imageView;
    }

    final MediaView f() {
        return this.A;
    }

    final TextView g() {
        return this.i;
    }

    final TextView h() {
        return this.j;
    }

    final TextView i() {
        return this.k;
    }

    final ImageView j() {
        return this.l;
    }

    final View k() {
        return this.m;
    }

    final TextView l() {
        return this.n;
    }

    final ImageView m() {
        return this.o;
    }

    final Button n() {
        return this.g;
    }
}
