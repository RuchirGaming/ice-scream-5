package com.my.target;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.my.target.common.models.ImageData;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fm extends LinearLayout {
    private final TextView ix;
    private final gc iy;

    public fm(Context context) {
        super(context);
        this.ix = new TextView(context);
        this.iy = new gc(context);
        io ioVarAe = io.ae(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1157627904, -1157627904});
        gradientDrawable.setStroke(ioVarAe.o(1.0f), -1157627904);
        gradientDrawable.setCornerRadius(ioVarAe.o(10.0f));
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1157627904, -1157627904});
        gradientDrawable2.setStroke(ioVarAe.o(1.0f), -1157627904);
        gradientDrawable2.setCornerRadius(ioVarAe.o(10.0f));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
        int iL = ioVarAe.L(6);
        int iL2 = ioVarAe.L(12);
        this.ix.setTextColor(-1);
        this.ix.setTextSize(18.0f);
        this.ix.setMaxLines(5);
        this.ix.setEllipsize(TextUtils.TruncateAt.END);
        int iC = io.c(32, context);
        setPadding(iL2, iL, iL2, iL);
        setBackgroundDrawable(stateListDrawable);
        setGravity(16);
        setOrientation(0);
        addView(this.iy, iC, iC);
        addView(this.ix, new LinearLayout.LayoutParams(-2, -2));
    }

    public void a(String str, ImageData imageData) {
        this.ix.setText(str);
        this.iy.setImageData(imageData);
        ((LinearLayout.LayoutParams) this.ix.getLayoutParams()).leftMargin = imageData == null ? 0 : io.c(4, getContext()) * 2;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
