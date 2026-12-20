package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.my.target.common.models.ImageData;
import com.my.target.nativeads.views.MediaAdView;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class hk extends ViewGroup implements View.OnClickListener, hj {
    final Button ctaButton;
    final TextView descriptionTextView;
    final TextView disclaimerTextView;
    final gc imageView;
    final fo ji;
    final Bitmap kh;
    final Bitmap ki;
    final ProgressBar lE;
    int lH;
    int lI;
    final gf lw;
    final gc mR;
    int mT;
    final int mV;
    final ho mX;
    final int mY;
    final int me;
    final int nA;
    View nB;
    int nC;
    final fy ng;
    final fy nh;
    final View ni;
    final View nj;
    final hj.a nk;
    final gq nl;
    final Button nm;
    final View nn;
    final View no;
    final View np;
    final ft nq;
    final Bitmap nr;
    final Bitmap ns;
    final Bitmap nt;
    final int nu;
    final int nv;
    final int nw;
    final int nx;
    final int ny;
    final int nz;
    final int padding;
    final TextView titleTextView;

    public hk(View view, View view2, hj.a aVar, View view3, ho hoVar, Context context) {
        super(context);
        this.nk = aVar;
        this.nB = view3;
        this.nj = view2;
        this.ni = view;
        this.mX = hoVar;
        fy fyVar = new fy(context);
        this.nh = fyVar;
        fyVar.setVisibility(8);
        this.nh.setOnClickListener(this);
        gq gqVar = new gq(context);
        this.nl = gqVar;
        gqVar.setVisibility(8);
        this.nl.setOnClickListener(this);
        io.a(this.nl, -2013265920, -1, -1, hoVar.G(ho.nE), hoVar.G(ho.nF));
        Button button = new Button(context);
        this.nm = button;
        button.setTextColor(-1);
        this.nm.setLines(hoVar.G(ho.nG));
        this.nm.setTextSize(hoVar.G(ho.nH));
        this.nm.setMaxWidth(hoVar.G(ho.nD));
        this.nm.setOnClickListener(this);
        this.nm.setBackgroundColor(0);
        this.padding = hoVar.G(ho.nI);
        this.ny = hoVar.G(ho.nJ);
        this.nz = hoVar.G(ho.nK);
        this.nu = hoVar.G(ho.nL);
        this.nw = hoVar.G(ho.nM);
        this.nx = hoVar.G(ho.nN);
        this.nv = hoVar.G(ho.nO);
        this.nA = hoVar.G(ho.nP);
        this.mT = hoVar.G(ho.nQ);
        this.me = hoVar.G(ho.nR);
        this.mY = hoVar.G(ho.oL);
        this.mV = hoVar.G(ho.nS) + (this.mY * 2);
        fo foVar = new fo(context);
        this.ji = foVar;
        foVar.setFixedHeight(hoVar.G(ho.nT));
        this.nr = fi.S(context);
        this.ns = fi.R(context);
        this.nt = fi.T(context);
        this.kh = fi.A(hoVar.G(ho.nU));
        this.ki = fi.B(hoVar.G(ho.nU));
        this.imageView = new gc(context);
        ProgressBar progressBar = new ProgressBar(context, null, android.R.attr.progressBarStyleLarge);
        this.lE = progressBar;
        progressBar.setVisibility(8);
        View view4 = new View(context);
        this.nn = view4;
        view4.setBackgroundColor(-1728053248);
        this.nn.setVisibility(8);
        this.np = new View(context);
        this.no = new View(context);
        TextView textView = new TextView(context);
        this.titleTextView = textView;
        textView.setTextSize(hoVar.G(ho.nV));
        TextView textView2 = this.titleTextView;
        textView2.setTypeface(textView2.getTypeface(), 1);
        this.titleTextView.setTextColor(-1);
        this.titleTextView.setMaxLines(hoVar.G(ho.nW));
        this.titleTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.titleTextView.setGravity(17);
        TextView textView3 = new TextView(context);
        this.descriptionTextView = textView3;
        textView3.setTextSize(hoVar.G(ho.nX));
        this.descriptionTextView.setTextColor(-1);
        this.descriptionTextView.setMaxLines(hoVar.G(ho.nY));
        this.descriptionTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.descriptionTextView.setGravity(17);
        TextView textView4 = new TextView(context);
        this.disclaimerTextView = textView4;
        textView4.setTextSize(hoVar.G(ho.nZ));
        this.disclaimerTextView.setMaxLines(hoVar.G(ho.oa));
        this.disclaimerTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.disclaimerTextView.setGravity(17);
        Button button2 = new Button(context);
        this.ctaButton = button2;
        button2.setLines(hoVar.G(ho.oc));
        this.ctaButton.setTextSize(hoVar.G(ho.ob));
        this.ctaButton.setEllipsize(TextUtils.TruncateAt.END);
        int iG = hoVar.G(ho.od);
        int i = iG * 2;
        this.ctaButton.setPadding(i, iG, i, iG);
        ft ftVar = new ft(context);
        this.nq = ftVar;
        ftVar.setPadding(hoVar.G(ho.oe), 0, 0, 0);
        this.nq.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        this.nq.setMaxLines(hoVar.G(ho.oh));
        this.nq.setTextSize(hoVar.G(ho.oi));
        this.nq.a(hoVar.G(ho.of), 1711276032, hoVar.G(ho.og));
        this.nq.setBackgroundColor(1711276032);
        this.lw = new gf(context);
        int iG2 = hoVar.G(ho.oj);
        this.lw.setPadding(iG2, iG2, iG2, iG2);
        fy fyVar2 = new fy(context);
        this.ng = fyVar2;
        fyVar2.setPadding(0);
        gc gcVar = new gc(context);
        this.mR = gcVar;
        int i2 = this.mY;
        gcVar.setPadding(i2, i2, i2, i2);
        io.b(this, "ad_view");
        io.b(this.titleTextView, "title");
        io.b(this.descriptionTextView, InMobiNetworkValues.DESCRIPTION);
        io.b(this.disclaimerTextView, "disclaimer");
        io.b(this.imageView, "image");
        io.b(this.ctaButton, InMobiNetworkValues.CTA);
        io.b(this.nh, TapjoyConstants.TJC_FULLSCREEN_AD_DISMISS_URL);
        io.b(this.nl, "play");
        io.b(this.mR, "ads_logo");
        io.b(this.nn, "media_dim");
        io.b(this.no, "top_dim");
        io.b(this.np, "bot_dim");
        io.b(this.nq, "age_bordering");
        io.b(this.ji, "ad_choices");
        io.a(this.ng, "sound_button");
        if (view3 != null) {
            addView(view3);
        }
        addView(this.imageView);
        addView(this.nn);
        addView(this.np);
        addView(this.no);
        addView(this.ni);
        addView(this.nh);
        addView(this.titleTextView);
        addView(this.descriptionTextView);
        addView(this.ctaButton);
        addView(this.disclaimerTextView);
        addView(this.nq);
        addView(this.mR);
        addView(this.ji);
    }

    private void setClickArea(bq bqVar) {
        if (bqVar.dW) {
            setOnClickListener(this);
            this.ctaButton.setOnClickListener(this);
            return;
        }
        if (bqVar.dQ) {
            this.ctaButton.setOnClickListener(this);
        } else {
            this.ctaButton.setEnabled(false);
        }
        if (bqVar.dV) {
            setOnClickListener(this);
        } else {
            setOnClickListener(null);
        }
        if (bqVar.dK) {
            this.titleTextView.setOnClickListener(this);
        } else {
            this.titleTextView.setOnClickListener(null);
        }
        if (bqVar.dR || bqVar.dS) {
            this.nq.setOnClickListener(this);
        } else {
            this.nq.setOnClickListener(null);
        }
        if (bqVar.dL) {
            this.descriptionTextView.setOnClickListener(this);
        } else {
            this.descriptionTextView.setOnClickListener(null);
        }
        if (bqVar.dN) {
            this.imageView.setOnClickListener(this);
        } else {
            this.imageView.setOnClickListener(null);
        }
    }

    protected boolean F(int i) {
        int[] iArr = new int[2];
        View view = this.nB;
        iArr[0] = view != null ? view.getMeasuredWidth() : 0;
        iArr[1] = this.imageView.getMeasuredWidth();
        double dC = io.c(iArr);
        Double.isNaN(dC);
        return dC * 1.6d <= ((double) i);
    }

    @Override // com.my.target.hj
    public void M(boolean z) {
        this.imageView.setVisibility(z ? 0 : 4);
    }

    @Override // com.my.target.hj
    public void N(boolean z) {
        this.lE.setVisibility(z ? 0 : 8);
    }

    @Override // com.my.target.hj
    public void O(boolean z) {
        this.nn.setVisibility(z ? 0 : 8);
    }

    @Override // com.my.target.hj
    public void a(int i, float f) {
        this.lw.setDigit(i);
        this.lw.setProgress(f);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    @Override // com.my.target.hj
    public void a(int i, String str) {
        gq gqVar;
        Bitmap bitmap;
        Button button;
        this.nl.setVisibility(0);
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i == 2) {
                gqVar = this.nl;
                bitmap = this.ns;
            } else {
                this.nl.setImageBitmap(this.nr);
                this.nC = 0;
            }
            button = this.nm;
            if (str != null) {
                button.setVisibility(8);
            } else {
                button.setVisibility(0);
                this.nm.setText(str);
            }
        }
        gqVar = this.nl;
        bitmap = this.nt;
        gqVar.setImageBitmap(bitmap);
        this.nC = i2;
        button = this.nm;
        if (str != null) {
            button.setVisibility(8);
        } else {
            button.setVisibility(0);
            this.nm.setText(str);
        }
    }

    @Override // com.my.target.hj
    public void dH() {
        this.nh.setVisibility(0);
        this.lw.setVisibility(8);
    }

    @Override // com.my.target.hj
    public View ev() {
        return this;
    }

    @Override // com.my.target.hj
    public void ew() {
        this.nl.setVisibility(8);
        this.nm.setVisibility(8);
    }

    @Override // com.my.target.hj
    public void ex() {
        this.lw.setVisibility(8);
    }

    @Override // com.my.target.hj
    public void ey() {
        this.ng.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.nh) {
            this.nk.dB();
            return;
        }
        if (view == this.ng) {
            this.nk.df();
            return;
        }
        if (view == this.nl || view == this.nm) {
            this.nk.y(this.nC);
            return;
        }
        if (view == this.nB) {
            this.nk.dE();
            return;
        }
        if (view == this.nn) {
            this.nk.dF();
            return;
        }
        if (view == this.mR) {
            this.nk.dC();
        } else if (view == this.ji) {
            this.nk.dD();
        } else {
            this.nk.c(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected abstract void onLayout(boolean z, int i, int i2, int i3, int i4);

    @Override // android.view.View
    protected abstract void onMeasure(int i, int i2);

    @Override // com.my.target.hj
    public void setBackgroundImage(ImageData imageData) {
        this.imageView.setImageData(imageData);
    }

    @Override // com.my.target.hj
    public void setBanner(ce ceVar) {
        bu promoStyleSettings = ceVar.getPromoStyleSettings();
        setBackgroundColor(promoStyleSettings.getBackgroundColor());
        int textColor = promoStyleSettings.getTextColor();
        this.titleTextView.setTextColor(promoStyleSettings.getTitleColor());
        this.descriptionTextView.setTextColor(textColor);
        this.disclaimerTextView.setTextColor(textColor);
        if (TextUtils.isEmpty(ceVar.getAgeRestrictions()) && TextUtils.isEmpty(ceVar.getAdvertisingLabel())) {
            this.nq.setVisibility(8);
        } else {
            String advertisingLabel = ceVar.getAdvertisingLabel();
            if (!TextUtils.isEmpty(ceVar.getAgeRestrictions()) && !TextUtils.isEmpty(ceVar.getAdvertisingLabel())) {
                advertisingLabel = advertisingLabel + " ";
            }
            String str = advertisingLabel + ceVar.getAgeRestrictions();
            this.nq.setVisibility(0);
            this.nq.setText(str);
        }
        ImageData closeIcon = ceVar.getCloseIcon();
        if (closeIcon == null || closeIcon.getData() == null) {
            Bitmap bitmapZ = fh.z(this.mX.G(ho.nU));
            if (bitmapZ != null) {
                this.nh.a(bitmapZ, false);
            }
        } else {
            this.nh.a(closeIcon.getData(), true);
        }
        io.a(this.ctaButton, promoStyleSettings.bu(), promoStyleSettings.bv(), this.mT);
        this.ctaButton.setTextColor(promoStyleSettings.getTextColor());
        this.ctaButton.setText(ceVar.getCtaText());
        this.titleTextView.setText(ceVar.getTitle());
        this.descriptionTextView.setText(ceVar.getDescription());
        String disclaimer = ceVar.getDisclaimer();
        if (TextUtils.isEmpty(disclaimer)) {
            this.disclaimerTextView.setVisibility(8);
        } else {
            this.disclaimerTextView.setText(disclaimer);
        }
        ImageData adIcon = ceVar.getAdIcon();
        if (adIcon != null && adIcon.getBitmap() != null) {
            this.mR.setImageData(adIcon);
            this.mR.setOnClickListener(this);
        }
        bo adChoices = ceVar.getAdChoices();
        if (adChoices != null) {
            this.ji.setImageBitmap(adChoices.getIcon().getBitmap());
            this.ji.setOnClickListener(this);
        } else {
            this.ji.setVisibility(8);
        }
        setClickArea(ceVar.getClickArea());
    }

    @Override // com.my.target.hj
    public void setPanelColor(int i) {
        this.np.setBackgroundColor(i);
        this.no.setBackgroundColor(i);
    }

    @Override // com.my.target.hj
    public void setSoundState(boolean z) {
        fy fyVar;
        String str;
        if (z) {
            this.ng.a(this.kh, false);
            fyVar = this.ng;
            str = "sound_on";
        } else {
            this.ng.a(this.ki, false);
            fyVar = this.ng;
            str = "sound_off";
        }
        fyVar.setContentDescription(str);
    }
}
