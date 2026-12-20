package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.my.target.common.models.ImageData;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hg extends ViewGroup implements View.OnClickListener, hf {
    private final int bottomMargin;
    private final Button ctaButton;
    private final TextView descriptionTextView;
    private final TextView disclaimerTextView;
    private final int iconDimensions;
    private final gc mL;
    private final gc mM;
    private final gb mN;
    private final TextView mO;
    private final TextView mP;
    private final hf.a mQ;
    private final gc mR;
    private final int mS;
    private final int mT;
    private final int mU;
    private final int mV;
    private final int mW;
    private final ho mX;
    private final int mY;
    private a mZ;
    private boolean na;
    private final int padding;
    private final int smallMargin;
    private final TextView titleTextView;

    /* JADX INFO: renamed from: com.my.target.hg$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] nb;

        static {
            int[] iArr = new int[a.values().length];
            nb = iArr;
            try {
                iArr[a.SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                nb[a.PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                nb[a.LANDSCAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    enum a {
        PORTRAIT,
        LANDSCAPE,
        SQUARE
    }

    public hg(ho hoVar, Context context, hf.a aVar) {
        super(context);
        this.mZ = a.PORTRAIT;
        this.mQ = aVar;
        this.mX = hoVar;
        this.iconDimensions = hoVar.G(ho.om);
        this.mU = this.mX.G(ho.on);
        this.padding = this.mX.G(ho.oo);
        this.smallMargin = this.mX.G(ho.op);
        this.mS = this.mX.G(ho.oq);
        this.mT = this.mX.G(ho.nQ);
        this.bottomMargin = this.mX.G(ho.nN);
        this.mR = new gc(context);
        this.mY = this.mX.G(ho.oL);
        this.mV = this.mX.G(ho.nS) + (this.mY * 2);
        int iG = this.mX.G(ho.or);
        int i = this.mY;
        this.mW = iG + (i * 2);
        this.mR.setPadding(i, i, i, i);
        this.mL = new gc(context);
        this.mM = new gc(context);
        this.mN = new gb(context);
        TextView textView = new TextView(context);
        this.titleTextView = textView;
        textView.setMaxLines(this.mX.G(ho.os));
        this.titleTextView.setTextSize(this.mX.G(ho.ot));
        this.titleTextView.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView2 = this.titleTextView;
        textView2.setTypeface(textView2.getTypeface(), 1);
        TextView textView3 = new TextView(context);
        this.descriptionTextView = textView3;
        textView3.setTextSize(this.mX.G(ho.ov));
        this.descriptionTextView.setMaxLines(this.mX.G(ho.ow));
        this.descriptionTextView.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView4 = new TextView(context);
        this.disclaimerTextView = textView4;
        textView4.setTextSize(this.mX.G(ho.ox));
        this.disclaimerTextView.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView5 = new TextView(context);
        this.mO = textView5;
        textView5.setTextSize(this.mX.G(ho.oy));
        this.mO.setMaxWidth(this.mX.G(ho.oz));
        this.mO.setEllipsize(TextUtils.TruncateAt.END);
        this.mO.setLines(1);
        TextView textView6 = new TextView(context);
        this.mP = textView6;
        textView6.setTextSize(this.mX.G(ho.oA));
        Button button = new Button(context);
        this.ctaButton = button;
        button.setLines(1);
        this.ctaButton.setTextSize(this.mX.G(ho.oB));
        this.ctaButton.setEllipsize(TextUtils.TruncateAt.END);
        this.ctaButton.setMinimumWidth(hoVar.G(ho.oK));
        int iG2 = this.mX.G(ho.od);
        int i2 = iG2 * 4;
        this.ctaButton.setPadding(i2, iG2, i2, iG2);
        io.b(this.mL, "panel_icon");
        io.b(this.mM, "panel_image");
        io.b(this.titleTextView, "panel_title");
        io.b(this.descriptionTextView, "panel_description");
        io.b(this.disclaimerTextView, "panel_disclaimer");
        io.b(this.mO, "panel_domain");
        io.b(this.mP, "panel_rating");
        io.b(this.ctaButton, "panel_cta");
        io.b(this.mR, "panel_ads_logo");
        addView(this.mL);
        addView(this.mM);
        addView(this.mN);
        addView(this.titleTextView);
        addView(this.descriptionTextView);
        addView(this.mO);
        addView(this.mP);
        addView(this.ctaButton);
        addView(this.disclaimerTextView);
        addView(this.mR);
    }

    private void a(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        int i9;
        TextView textView = this.disclaimerTextView;
        int i10 = i4 - i2;
        int i11 = this.padding;
        io.d(textView, i10 - (i11 / 2), i11 / 2);
        if (this.disclaimerTextView.getVisibility() == 0) {
            int top = this.disclaimerTextView.getTop();
            i9 = this.smallMargin;
            i8 = top - (i9 / 2);
        } else {
            i8 = i10 - (this.padding / 2);
            i9 = this.smallMargin;
        }
        int i12 = i8 - i9;
        gc gcVar = this.mL;
        int i13 = this.padding;
        io.a(gcVar, i13, i13 / 2, gcVar.getMeasuredWidth() + i13, i12);
        int i14 = i3 - i;
        io.a(this.ctaButton, ((i14 - this.padding) - this.mR.getMeasuredWidth()) - this.ctaButton.getMeasuredWidth(), 0, (i14 - this.padding) - this.mR.getMeasuredWidth(), i10);
        int right = this.mL.getRight() + this.padding;
        int iC = io.c(this.mP.getMeasuredHeight(), i6, i5, i7);
        int iC2 = io.c(this.mL.getTop(), this.smallMargin) + ((((this.mL.getMeasuredHeight() - this.titleTextView.getMeasuredHeight()) - this.smallMargin) - iC) / 2);
        TextView textView2 = this.titleTextView;
        textView2.layout(right, iC2, textView2.getMeasuredWidth() + right, this.titleTextView.getMeasuredHeight() + iC2);
        io.a(this.titleTextView.getBottom() + this.smallMargin, right, this.titleTextView.getBottom() + this.smallMargin + iC, this.padding / 2, this.mP, this.mN, this.mO, this.mM);
        if (this.na) {
            i10 -= this.bottomMargin;
        }
        gc gcVar2 = this.mR;
        int i15 = this.mY;
        io.e(gcVar2, i10 + i15, i14 + i15);
    }

    private void c(int i, int i2, int i3) {
        this.titleTextView.setGravity(GravityCompat.START);
        this.descriptionTextView.setGravity(GravityCompat.START);
        this.descriptionTextView.setVisibility(0);
        this.disclaimerTextView.setVisibility(8);
        this.mR.setVisibility(8);
        this.ctaButton.setVisibility(8);
        this.titleTextView.setMaxLines(this.mX.G(ho.oD));
        this.titleTextView.setTextSize(this.mX.G(ho.ot));
        this.descriptionTextView.setMaxLines(2);
        io.b(this.descriptionTextView, 0, 0, 1073741824);
        io.b(this.titleTextView, (i2 - this.mL.getMeasuredWidth()) - this.smallMargin, this.mL.getMeasuredHeight() - (this.smallMargin * 2), Integer.MIN_VALUE);
        int measuredWidth = (((((i2 - (this.padding * 2)) - this.mL.getMeasuredWidth()) - this.mP.getMeasuredWidth()) - i3) - this.mO.getMeasuredWidth()) - this.smallMargin;
        if (measuredWidth > 0) {
            io.b(this.mM, measuredWidth, Math.max(i3, this.mO.getMeasuredHeight()), Integer.MIN_VALUE);
        } else {
            io.b(this.mM, 0, 0, 1073741824);
        }
        setMeasuredDimension(i, io.c(this.mL.getMeasuredHeight() + (this.padding * 2), this.titleTextView.getMeasuredHeight() + io.c(i3, this.mM.getMeasuredHeight(), this.mO.getMeasuredHeight()) + this.padding));
    }

    private void d(int i, int i2, int i3) {
        this.titleTextView.setGravity(GravityCompat.START);
        this.descriptionTextView.setVisibility(8);
        this.mR.setVisibility(0);
        this.ctaButton.setVisibility(0);
        this.disclaimerTextView.setMaxLines(1);
        this.titleTextView.setMaxLines(this.mX.G(ho.os));
        this.titleTextView.setTextSize(this.mX.G(ho.ou));
        io.b(this.mR, this.mW, this.mV, Integer.MIN_VALUE);
        if (!TextUtils.isEmpty(this.disclaimerTextView.getText())) {
            this.disclaimerTextView.setVisibility(0);
        }
        io.b(this.ctaButton, i2 / 3, i3 - (this.padding * 2), Integer.MIN_VALUE);
        int measuredWidth = i2 - (((this.mL.getMeasuredWidth() + this.ctaButton.getMeasuredWidth()) + (this.padding * 2)) + this.mR.getMeasuredWidth());
        io.b(this.titleTextView, measuredWidth, i3, Integer.MIN_VALUE);
        io.b(this.mO, measuredWidth, i3, Integer.MIN_VALUE);
        io.b(this.mM, (((measuredWidth - this.mN.getMeasuredWidth()) - this.mP.getMeasuredWidth()) - this.mO.getMeasuredWidth()) - (this.smallMargin * 3), Math.max(this.mN.getMeasuredHeight(), this.mO.getMeasuredHeight()), Integer.MIN_VALUE);
        io.b(this.disclaimerTextView, (i2 - this.ctaButton.getMeasuredWidth()) - this.mR.getMeasuredWidth(), i3, Integer.MIN_VALUE);
        int iC = io.c(this.iconDimensions, this.titleTextView.getMeasuredHeight() + io.c(this.mO.getMeasuredHeight(), this.mN.getMeasuredHeight(), this.mM.getMeasuredHeight()) + this.smallMargin, this.ctaButton.getMeasuredHeight()) + (this.padding / 2) + this.smallMargin + this.disclaimerTextView.getMeasuredHeight();
        if (this.na) {
            iC += this.bottomMargin;
        }
        setMeasuredDimension(i, iC);
    }

    private void d(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int measuredHeight = this.mL.getMeasuredHeight();
        if (measuredHeight > 0) {
            i5 = measuredHeight + 0;
            i6 = 1;
        } else {
            i5 = 0;
            i6 = 0;
        }
        int measuredHeight2 = this.titleTextView.getMeasuredHeight();
        if (measuredHeight2 > 0) {
            i6++;
            i5 += measuredHeight2;
        }
        int measuredHeight3 = this.descriptionTextView.getMeasuredHeight();
        if (measuredHeight3 > 0) {
            i6++;
            i5 += measuredHeight3;
        }
        int measuredHeight4 = this.disclaimerTextView.getMeasuredHeight();
        if (measuredHeight4 > 0) {
            i6++;
            i5 += measuredHeight4;
        }
        int iMax = Math.max(this.mN.getMeasuredHeight(), this.mO.getMeasuredHeight());
        if (iMax > 0) {
            i6++;
            i5 += iMax;
        }
        int measuredHeight5 = this.mM.getMeasuredHeight();
        if (measuredHeight5 > 0) {
            i6++;
            i5 += measuredHeight5;
        }
        int measuredHeight6 = this.ctaButton.getMeasuredHeight();
        if (measuredHeight6 > 0) {
            i6++;
            i5 += measuredHeight6;
        }
        int i7 = i4 - i2;
        int i8 = i7 - i5;
        int iE = io.e(this.smallMargin, this.padding, i8 / i6);
        int i9 = (i8 - (i6 * iE)) / 2;
        int i10 = i3 - i;
        io.a(this.mL, 0, i9, i10, measuredHeight + i9);
        int iC = io.c(i9, this.mL.getBottom() + iE);
        io.a(this.titleTextView, 0, iC, i10, measuredHeight2 + iC);
        int iC2 = io.c(iC, this.titleTextView.getBottom() + iE);
        io.a(this.descriptionTextView, 0, iC2, i10, measuredHeight3 + iC2);
        int iC3 = io.c(iC2, this.descriptionTextView.getBottom() + iE);
        io.a(this.disclaimerTextView, 0, iC3, i10, measuredHeight4 + iC3);
        int iC4 = io.c(iC3, this.disclaimerTextView.getBottom() + iE);
        int measuredWidth = ((i10 - this.mP.getMeasuredWidth()) - this.mN.getMeasuredWidth()) - this.mO.getMeasuredWidth();
        int i11 = this.smallMargin;
        io.a(iC4, (measuredWidth - (i11 * 2)) / 2, iMax + iC4, i11, this.mP, this.mN, this.mO);
        int iC5 = io.c(iC4, this.mO.getBottom(), this.mN.getBottom()) + iE;
        io.a(this.mM, 0, iC5, i10, measuredHeight5 + iC5);
        int iC6 = io.c(iC5, this.mM.getBottom() + iE);
        io.a(this.ctaButton, 0, iC6, i10, measuredHeight6 + iC6);
        if (this.na) {
            i7 -= this.bottomMargin;
        }
        gc gcVar = this.mR;
        int i12 = this.mY;
        io.e(gcVar, i7 + i12, i10 + i12);
    }

    private void e(int i, int i2, int i3, int i4) {
        gc gcVar = this.mL;
        int i5 = this.padding;
        io.b(gcVar, i5, i5);
        int right = this.mL.getRight() + this.padding;
        int iC = io.c(this.mP.getMeasuredHeight(), i3, i2, i4);
        int iC2 = io.c(i + this.padding, this.mL.getTop());
        if (this.mL.getMeasuredHeight() > 0) {
            iC2 += (((this.mL.getMeasuredHeight() - this.titleTextView.getMeasuredHeight()) - this.smallMargin) - iC) / 2;
        }
        TextView textView = this.titleTextView;
        textView.layout(right, iC2, textView.getMeasuredWidth() + right, this.titleTextView.getMeasuredHeight() + iC2);
        this.descriptionTextView.layout(0, 0, 0, 0);
        io.a(this.titleTextView.getBottom() + this.smallMargin, right, this.titleTextView.getBottom() + this.smallMargin + iC, this.padding / 2, this.mP, this.mN, this.mO, this.mM);
    }

    private void j(int i, int i2) {
        int i3 = this.mS / 4;
        this.titleTextView.setGravity(1);
        this.descriptionTextView.setGravity(1);
        this.disclaimerTextView.setGravity(1);
        this.descriptionTextView.setVisibility(0);
        this.ctaButton.setVisibility(0);
        this.titleTextView.setTextSize(this.mX.G(ho.ou));
        this.mR.setVisibility(0);
        io.b(this.mR, this.mW, this.mV, Integer.MIN_VALUE);
        if (!TextUtils.isEmpty(this.disclaimerTextView.getText())) {
            this.disclaimerTextView.setMaxLines(2);
            this.disclaimerTextView.setVisibility(0);
        }
        this.titleTextView.setMaxLines(this.mX.G(ho.oC));
        this.descriptionTextView.setMaxLines(3);
        this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec((i2 - (this.mR.getMeasuredWidth() * 2)) - this.padding, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        io.b(this.mM, this.mS, i3, Integer.MIN_VALUE);
        io.b(this.titleTextView, i2, i2, Integer.MIN_VALUE);
        io.b(this.descriptionTextView, i2, i2, Integer.MIN_VALUE);
        io.b(this.disclaimerTextView, i2, i2, Integer.MIN_VALUE);
        setMeasuredDimension(i, i);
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
        if (bqVar.dM) {
            this.mL.setOnClickListener(this);
        } else {
            this.mL.setOnClickListener(null);
        }
        if (bqVar.dL) {
            this.descriptionTextView.setOnClickListener(this);
        } else {
            this.descriptionTextView.setOnClickListener(null);
        }
        if (bqVar.dO) {
            this.mP.setOnClickListener(this);
            this.mN.setOnClickListener(this);
        } else {
            this.mP.setOnClickListener(null);
            this.mN.setOnClickListener(null);
        }
        if (bqVar.dT) {
            this.mO.setOnClickListener(this);
        } else {
            this.mO.setOnClickListener(null);
        }
    }

    @Override // com.my.target.hf
    public View ev() {
        return this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.mR) {
            this.mQ.dC();
        } else {
            this.mQ.c(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight = this.mO.getMeasuredHeight();
        int measuredHeight2 = this.mN.getMeasuredHeight();
        int measuredHeight3 = this.mM.getMeasuredHeight();
        int i5 = AnonymousClass1.nb[this.mZ.ordinal()];
        if (i5 == 1) {
            d(i, i2, i3, i4);
        } else if (i5 != 3) {
            e(i2, measuredHeight, measuredHeight2, measuredHeight3);
        } else {
            a(i, i2, i3, i4, measuredHeight, measuredHeight2, measuredHeight3);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        a aVar;
        gc gcVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i4 = this.padding;
        int i5 = size - (i4 * 2);
        int i6 = size2 - (i4 * 2);
        if (i5 == i6) {
            aVar = a.SQUARE;
        } else {
            aVar = i5 > i6 ? a.LANDSCAPE : a.PORTRAIT;
        }
        this.mZ = aVar;
        if (this.mZ == a.SQUARE) {
            gcVar = this.mL;
            i3 = this.mU;
        } else {
            gcVar = this.mL;
            i3 = this.iconDimensions;
        }
        io.b(gcVar, i3, i3, 1073741824);
        int measuredHeight = 0;
        if (this.mP.getText() != null && !TextUtils.isEmpty(this.mP.getText())) {
            io.b(this.mP, (i5 - this.mL.getMeasuredWidth()) - this.smallMargin, i6, Integer.MIN_VALUE);
            measuredHeight = this.mP.getMeasuredHeight();
            io.b(this.mN, measuredHeight, measuredHeight, 1073741824);
        }
        if (this.mO.getText() != null && this.mO.getText().length() > 0) {
            io.b(this.mO, (((i5 - this.mL.getMeasuredWidth()) - (this.padding * 2)) - (this.smallMargin * 2)) - this.mN.getMeasuredWidth(), i6, Integer.MIN_VALUE);
        }
        if (this.mZ == a.SQUARE) {
            j(size, i5);
        } else if (this.mZ == a.LANDSCAPE) {
            d(size, i5, i6);
        } else {
            c(size, i5, measuredHeight);
        }
    }

    @Override // com.my.target.hf
    public void setBanner(ce ceVar) {
        bu promoStyleSettings = ceVar.getPromoStyleSettings();
        int textColor = promoStyleSettings.getTextColor();
        this.titleTextView.setTextColor(promoStyleSettings.getTitleColor());
        this.descriptionTextView.setTextColor(textColor);
        this.disclaimerTextView.setTextColor(textColor);
        this.mO.setTextColor(textColor);
        this.mP.setTextColor(textColor);
        this.mN.setColor(textColor);
        this.na = ceVar.getVideoBanner() != null;
        ImageData imageDataBt = promoStyleSettings.bt();
        if (!"store".equals(ceVar.getNavigationType()) || imageDataBt == null) {
            this.mM.setVisibility(8);
        } else {
            this.mM.setVisibility(0);
            this.mM.setImageData(imageDataBt);
        }
        this.mL.setImageData(ceVar.getIcon());
        this.titleTextView.setText(ceVar.getTitle());
        this.descriptionTextView.setText(ceVar.getDescription());
        String disclaimer = ceVar.getDisclaimer();
        if (TextUtils.isEmpty(disclaimer)) {
            this.disclaimerTextView.setVisibility(8);
        } else {
            this.disclaimerTextView.setVisibility(0);
            this.disclaimerTextView.setText(disclaimer);
        }
        if (ceVar.getNavigationType().equals("store")) {
            this.mO.setText(ceVar.getPaidType());
            if (ceVar.getRating() > 0.0f) {
                String strValueOf = String.valueOf(ceVar.getRating());
                if (strValueOf.length() > 3) {
                    strValueOf = strValueOf.substring(0, 3);
                }
                this.mP.setText(strValueOf);
            }
        } else {
            this.mO.setText(ceVar.getDomain());
            this.mO.setTextColor(promoStyleSettings.bA());
        }
        this.ctaButton.setText(ceVar.getCtaText());
        io.a(this.ctaButton, promoStyleSettings.bu(), promoStyleSettings.bv(), this.mT);
        this.ctaButton.setTextColor(promoStyleSettings.getTextColor());
        ImageData adIcon = ceVar.getAdIcon();
        if (adIcon != null && adIcon.getBitmap() != null) {
            this.mR.setImageData(adIcon);
            this.mR.setOnClickListener(this);
        }
        setClickArea(ceVar.getClickArea());
    }
}
