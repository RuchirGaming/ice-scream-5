package com.my.target;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.my.target.common.views.StarsRatingView;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gy extends ViewGroup implements View.OnTouchListener {
    private final Button ctaButton;
    private final TextView descriptionView;
    private final TextView jY;
    private final gc kP;
    private final StarsRatingView lb;
    private final boolean ld;
    private final HashMap<View, Boolean> le;
    private View.OnClickListener lf;
    private int me;
    private int mf;
    private int padding;
    private final TextView titleView;
    private final io uiUtils;

    public gy(boolean z, Context context) {
        super(context);
        this.le = new HashMap<>();
        this.ld = z;
        this.uiUtils = io.ae(context);
        this.kP = new gc(context);
        this.titleView = new TextView(context);
        this.descriptionView = new TextView(context);
        this.ctaButton = new Button(context);
        this.lb = new StarsRatingView(context);
        this.jY = new TextView(context);
        initView();
    }

    private void a(int i, int i2, boolean z, int i3) {
        int i4 = this.padding;
        int i5 = i2 - (i4 * 2);
        int i6 = i - (i4 * 2);
        if (z) {
            this.titleView.measure(View.MeasureSpec.makeMeasureSpec(i, i3), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
            this.descriptionView.measure(0, 0);
            this.lb.measure(0, 0);
            this.jY.measure(0, 0);
            this.ctaButton.measure(0, 0);
            return;
        }
        this.titleView.measure(View.MeasureSpec.makeMeasureSpec(i6 - (this.mf * 2), i3), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
        this.descriptionView.measure(View.MeasureSpec.makeMeasureSpec(i6 - (this.mf * 2), i3), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
        this.lb.measure(View.MeasureSpec.makeMeasureSpec(i6, i3), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
        this.jY.measure(View.MeasureSpec.makeMeasureSpec(i6, i3), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
        this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec(i6 - (this.mf * 2), i3), View.MeasureSpec.makeMeasureSpec(i5 - (this.mf * 2), Integer.MIN_VALUE));
    }

    private void initView() {
        StarsRatingView starsRatingView;
        io ioVar;
        int i;
        io.a(this, 0, 0, -3355444, this.uiUtils.L(1), 0);
        this.padding = this.uiUtils.L(2);
        this.mf = this.uiUtils.L(12);
        this.ctaButton.setPadding(this.uiUtils.L(15), this.uiUtils.L(10), this.uiUtils.L(15), this.uiUtils.L(10));
        this.ctaButton.setMinimumWidth(this.uiUtils.L(100));
        this.ctaButton.setTransformationMethod(null);
        this.ctaButton.setSingleLine();
        if (this.ld) {
            this.ctaButton.setTextSize(20.0f);
        } else {
            this.ctaButton.setTextSize(18.0f);
        }
        this.ctaButton.setEllipsize(TextUtils.TruncateAt.END);
        if (Build.VERSION.SDK_INT >= 21) {
            this.ctaButton.setElevation(this.uiUtils.L(2));
        }
        this.me = this.uiUtils.L(12);
        io.a(this.ctaButton, -16733198, -16746839, this.uiUtils.L(2));
        this.ctaButton.setTextColor(-1);
        if (this.ld) {
            this.titleView.setTextSize(20.0f);
        } else {
            this.titleView.setTextSize(18.0f);
        }
        this.titleView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.titleView.setTypeface(null, 1);
        this.titleView.setLines(1);
        this.titleView.setEllipsize(TextUtils.TruncateAt.END);
        this.descriptionView.setTextColor(-7829368);
        this.descriptionView.setLines(2);
        if (this.ld) {
            this.descriptionView.setTextSize(20.0f);
        } else {
            this.descriptionView.setTextSize(18.0f);
        }
        this.descriptionView.setEllipsize(TextUtils.TruncateAt.END);
        if (this.ld) {
            starsRatingView = this.lb;
            ioVar = this.uiUtils;
            i = 24;
        } else {
            starsRatingView = this.lb;
            ioVar = this.uiUtils;
            i = 18;
        }
        starsRatingView.setStarSize(ioVar.L(i));
        this.lb.setStarsPadding(this.uiUtils.L(4));
        io.a(this, "card_view");
        io.a(this.titleView, "card_title_text");
        io.a(this.descriptionView, "card_description_text");
        io.a(this.jY, "card_domain_text");
        io.a(this.ctaButton, "card_cta_button");
        io.a(this.lb, "card_stars_view");
        io.a(this.kP, "card_image");
        addView(this.kP);
        addView(this.descriptionView);
        addView(this.titleView);
        addView(this.ctaButton);
        addView(this.lb);
        addView(this.jY);
    }

    public void a(View.OnClickListener onClickListener, bq bqVar) {
        this.lf = onClickListener;
        if (onClickListener == null || bqVar == null) {
            super.setOnClickListener(null);
            this.ctaButton.setOnClickListener(null);
            return;
        }
        setOnTouchListener(this);
        this.kP.setOnTouchListener(this);
        this.titleView.setOnTouchListener(this);
        this.descriptionView.setOnTouchListener(this);
        this.lb.setOnTouchListener(this);
        this.jY.setOnTouchListener(this);
        this.ctaButton.setOnTouchListener(this);
        this.le.put(this.kP, Boolean.valueOf(bqVar.dN || bqVar.dW));
        this.le.put(this, Boolean.valueOf(bqVar.dV || bqVar.dW));
        this.le.put(this.titleView, Boolean.valueOf(bqVar.dK || bqVar.dW));
        this.le.put(this.descriptionView, Boolean.valueOf(bqVar.dL || bqVar.dW));
        this.le.put(this.lb, Boolean.valueOf(bqVar.dO || bqVar.dW));
        this.le.put(this.jY, Boolean.valueOf(bqVar.dT || bqVar.dW));
        this.le.put(this.ctaButton, Boolean.valueOf(bqVar.dQ || bqVar.dW));
    }

    public Button getCtaButtonView() {
        return this.ctaButton;
    }

    public TextView getDescriptionTextView() {
        return this.descriptionView;
    }

    public TextView getDomainTextView() {
        return this.jY;
    }

    public StarsRatingView getRatingView() {
        return this.lb;
    }

    public gc getSmartImageView() {
        return this.kP;
    }

    public TextView getTitleTextView() {
        return this.titleView;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = (i3 - i) - (this.padding * 2);
        boolean z2 = !this.ld && getResources().getConfiguration().orientation == 2;
        gc gcVar = this.kP;
        gcVar.layout(0, 0, gcVar.getMeasuredWidth(), this.kP.getMeasuredHeight());
        if (z2) {
            this.titleView.setTypeface(null, 1);
            this.titleView.layout(0, this.kP.getBottom(), i5, this.kP.getBottom() + this.titleView.getMeasuredHeight());
            io.a(this, 0, 0);
            this.descriptionView.layout(0, 0, 0, 0);
            this.ctaButton.layout(0, 0, 0, 0);
            this.lb.layout(0, 0, 0, 0);
            this.jY.layout(0, 0, 0, 0);
            return;
        }
        this.titleView.setTypeface(null, 0);
        io.a(this, 0, 0, -3355444, this.uiUtils.L(1), 0);
        this.titleView.layout(this.padding + this.mf, this.kP.getBottom(), this.titleView.getMeasuredWidth() + this.padding + this.mf, this.kP.getBottom() + this.titleView.getMeasuredHeight());
        this.descriptionView.layout(this.padding + this.mf, this.titleView.getBottom(), this.descriptionView.getMeasuredWidth() + this.padding + this.mf, this.titleView.getBottom() + this.descriptionView.getMeasuredHeight());
        int measuredWidth = (i5 - this.ctaButton.getMeasuredWidth()) / 2;
        Button button = this.ctaButton;
        button.layout(measuredWidth, (i4 - button.getMeasuredHeight()) - this.mf, this.ctaButton.getMeasuredWidth() + measuredWidth, i4 - this.mf);
        int measuredWidth2 = (i5 - this.lb.getMeasuredWidth()) / 2;
        this.lb.layout(measuredWidth2, (this.ctaButton.getTop() - this.mf) - this.lb.getMeasuredHeight(), this.lb.getMeasuredWidth() + measuredWidth2, this.ctaButton.getTop() - this.mf);
        int measuredWidth3 = (i5 - this.jY.getMeasuredWidth()) / 2;
        this.jY.layout(measuredWidth3, (this.ctaButton.getTop() - this.jY.getMeasuredHeight()) - this.mf, this.jY.getMeasuredWidth() + measuredWidth3, this.ctaButton.getTop() - this.mf);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int measuredHeight;
        int measuredHeight2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = !this.ld && getResources().getConfiguration().orientation == 2;
        a(size, size2, z, size != 0 ? Integer.MIN_VALUE : 0);
        if (z) {
            measuredHeight = size2 - this.titleView.getMeasuredHeight();
            measuredHeight2 = this.padding;
        } else {
            measuredHeight = (((size2 - this.ctaButton.getMeasuredHeight()) - (this.me * 2)) - Math.max(this.lb.getMeasuredHeight(), this.jY.getMeasuredHeight())) - this.descriptionView.getMeasuredHeight();
            measuredHeight2 = this.titleView.getMeasuredHeight();
        }
        int i3 = measuredHeight - measuredHeight2;
        if (i3 <= size) {
            size = i3;
        }
        this.kP.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c A[PHI: r11
      0x002c: PHI (r11v5 android.widget.Button) = (r11v4 android.widget.Button), (r11v6 android.widget.Button) binds: [B:21:0x004c, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Button button;
        if (!this.le.containsKey(view)) {
            return false;
        }
        boolean zBooleanValue = this.le.get(view).booleanValue();
        view.setClickable(zBooleanValue);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                View.OnClickListener onClickListener = this.lf;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                if (zBooleanValue) {
                    button = this.ctaButton;
                    if (view == button) {
                        button.setPressed(false);
                    } else {
                        io.a(this, 0, 0, -3355444, this.uiUtils.L(1), 0);
                    }
                }
            } else if (action == 3 && zBooleanValue) {
                button = this.ctaButton;
                if (view == button) {
                    button.setPressed(false);
                } else {
                    io.a(this, 0, 0, -3355444, this.uiUtils.L(1), 0);
                }
            }
        } else if (zBooleanValue) {
            Button button2 = this.ctaButton;
            if (view == button2) {
                button2.setPressed(true);
            } else {
                setBackgroundColor(-3806472);
            }
        }
        return true;
    }
}
