package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.my.target.common.models.ImageData;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hr extends LinearLayout implements View.OnTouchListener, hq {
    private final Button ctaButton;
    private final TextView descriptionView;
    private ImageData image;
    private final gc kP;
    private final ho mX;
    private final Set<View> oQ;
    private hq.a oR;
    private boolean oS;
    private final TextView titleView;

    public hr(Context context, bu buVar, ho hoVar) {
        super(context);
        this.oQ = new HashSet();
        setOrientation(1);
        this.mX = hoVar;
        this.kP = new gc(context);
        this.titleView = new TextView(context);
        this.descriptionView = new TextView(context);
        this.ctaButton = new Button(context);
        a(buVar);
    }

    private void a(bu buVar) {
        this.ctaButton.setTransformationMethod(null);
        this.ctaButton.setSingleLine();
        this.ctaButton.setTextSize(this.mX.G(ho.oJ));
        this.ctaButton.setEllipsize(TextUtils.TruncateAt.END);
        this.ctaButton.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = this.mX.G(ho.oF);
        layoutParams.rightMargin = this.mX.G(ho.oF);
        layoutParams.topMargin = this.mX.G(ho.oG) * 2;
        layoutParams.gravity = 1;
        this.ctaButton.setLayoutParams(layoutParams);
        io.a(this.ctaButton, buVar.bu(), buVar.bv(), this.mX.G(ho.nQ));
        this.ctaButton.setTextColor(buVar.bw());
        this.titleView.setTextSize(this.mX.G(ho.oH));
        this.titleView.setTextColor(buVar.getTitleColor());
        this.titleView.setPadding(this.mX.G(ho.oE), 0, this.mX.G(ho.oE), 0);
        this.titleView.setTypeface(null, 1);
        this.titleView.setLines(this.mX.G(ho.ok));
        this.titleView.setEllipsize(TextUtils.TruncateAt.END);
        this.titleView.setGravity(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = this.mX.G(ho.oG);
        this.titleView.setLayoutParams(layoutParams2);
        this.descriptionView.setTextColor(buVar.getTextColor());
        this.descriptionView.setLines(this.mX.G(ho.ol));
        this.descriptionView.setTextSize(this.mX.G(ho.oI));
        this.descriptionView.setEllipsize(TextUtils.TruncateAt.END);
        this.descriptionView.setPadding(this.mX.G(ho.oE), 0, this.mX.G(ho.oE), 0);
        this.descriptionView.setGravity(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = this.mX.G(ho.oG);
        layoutParams3.gravity = 1;
        this.descriptionView.setLayoutParams(layoutParams3);
        io.a(this, "card_view");
        io.a(this.titleView, "card_title_text");
        io.a(this.descriptionView, "card_description_text");
        io.a(this.ctaButton, "card_cta_button");
        io.a(this.kP, "card_image");
        addView(this.kP);
        addView(this.titleView);
        addView(this.descriptionView);
        addView(this.ctaButton);
    }

    private void m(int i, int i2) {
        this.kP.measure(i, i2);
        if (this.titleView.getVisibility() == 0) {
            this.titleView.measure(i, i2);
        }
        if (this.descriptionView.getVisibility() == 0) {
            this.descriptionView.measure(i, i2);
        }
        if (this.ctaButton.getVisibility() == 0) {
            this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec(this.kP.getMeasuredWidth() - (this.mX.G(ho.oF) * 2), 1073741824), i2);
        }
    }

    private void setClickArea(bq bqVar) {
        setOnTouchListener(this);
        this.kP.setOnTouchListener(this);
        this.titleView.setOnTouchListener(this);
        this.descriptionView.setOnTouchListener(this);
        this.ctaButton.setOnTouchListener(this);
        this.oQ.clear();
        if (bqVar.dW) {
            this.oS = true;
            return;
        }
        if (bqVar.dQ) {
            this.oQ.add(this.ctaButton);
        } else {
            this.ctaButton.setEnabled(false);
            this.oQ.remove(this.ctaButton);
        }
        if (bqVar.dV) {
            this.oQ.add(this);
        } else {
            this.oQ.remove(this);
        }
        if (bqVar.dK) {
            this.oQ.add(this.titleView);
        } else {
            this.oQ.remove(this.titleView);
        }
        if (bqVar.dL) {
            this.oQ.add(this.descriptionView);
        } else {
            this.oQ.remove(this.descriptionView);
        }
        if (bqVar.dN) {
            this.oQ.add(this.kP);
        } else {
            this.oQ.remove(this.kP);
        }
    }

    @Override // com.my.target.hq
    public View ev() {
        return this;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        m(i, i2);
        if (getMeasuredHeight() > 0 && getMeasuredWidth() > 0 && getMeasuredWidth() == size) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        int measuredWidth = this.kP.getMeasuredWidth();
        int measuredHeight = this.kP.getMeasuredHeight();
        if (size <= size2) {
            measuredHeight = getPaddingBottom() + 0 + getPaddingTop();
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                int measuredHeight2 = measuredHeight + childAt.getMeasuredHeight() + childAt.getPaddingTop() + childAt.getPaddingBottom();
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = measuredHeight2 + layoutParams.topMargin + layoutParams.bottomMargin;
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                setBackgroundColor(0);
                this.ctaButton.setPressed(false);
                hq.a aVar = this.oR;
                if (aVar != null) {
                    aVar.x(this.oS || this.oQ.contains(view));
                }
            } else if (action == 3) {
                setBackgroundColor(0);
                this.ctaButton.setPressed(false);
            }
        } else if (this.oS || this.oQ.contains(view)) {
            Button button = this.ctaButton;
            if (view == button) {
                button.setPressed(true);
            } else {
                setBackgroundColor(-13421773);
            }
        }
        return true;
    }

    @Override // com.my.target.hq
    public void setBanner(cb cbVar) {
        if (cbVar == null) {
            this.oQ.clear();
            ImageData imageData = this.image;
            if (imageData != null) {
                ia.b(imageData, this.kP);
            }
            this.kP.h(0, 0);
            this.titleView.setVisibility(8);
            this.descriptionView.setVisibility(8);
            this.ctaButton.setVisibility(8);
            return;
        }
        ImageData image = cbVar.getImage();
        this.image = image;
        if (image != null) {
            this.kP.h(image.getWidth(), this.image.getHeight());
            ia.a(this.image, this.kP);
        }
        if (cbVar.isImageOnly()) {
            this.titleView.setVisibility(8);
            this.descriptionView.setVisibility(8);
            this.ctaButton.setVisibility(8);
        } else {
            this.titleView.setVisibility(0);
            this.descriptionView.setVisibility(0);
            this.ctaButton.setVisibility(0);
            this.titleView.setText(cbVar.getTitle());
            this.descriptionView.setText(cbVar.getDescription());
            this.ctaButton.setText(cbVar.getCtaText());
        }
        setClickArea(cbVar.getClickArea());
    }

    @Override // com.my.target.hq
    public void setListener(hq.a aVar) {
        this.oR = aVar;
    }
}
