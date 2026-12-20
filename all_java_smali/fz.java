package com.my.target;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.my.target.common.models.ImageData;
import com.my.target.nativeads.views.MediaAdView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fz extends RelativeLayout {
    private static final int jr = io.fi();
    private final fx fB;
    private final gc imageView;
    private final RelativeLayout.LayoutParams js;
    private final ft jt;
    private ImageData ju;
    private ImageData jv;
    private final io uiUtils;

    public fz(Context context) {
        super(context);
        setBackgroundColor(0);
        this.uiUtils = io.ae(context);
        gc gcVar = new gc(context);
        this.imageView = gcVar;
        gcVar.setId(jr);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        this.imageView.setLayoutParams(layoutParams);
        addView(this.imageView);
        fx fxVar = new fx(context);
        this.fB = fxVar;
        fxVar.a(fh.z((int) TypedValue.applyDimension(1, 28.0f, context.getResources().getDisplayMetrics())), false);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        this.js = layoutParams2;
        layoutParams2.addRule(7, jr);
        this.js.addRule(6, jr);
        this.fB.setLayoutParams(this.js);
        this.jt = new ft(context);
        addView(this.fB);
        addView(this.jt);
    }

    private void dW() {
        WindowManager windowManager = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            ImageData imageData = ((float) defaultDisplay.getWidth()) / ((float) defaultDisplay.getHeight()) > 1.0f ? this.jv : this.ju;
            if (imageData == null && (imageData = this.jv) == null) {
                imageData = this.ju;
            }
            if (imageData == null) {
                return;
            }
            this.imageView.setImageData(imageData);
        }
    }

    public void a(ImageData imageData, ImageData imageData2, ImageData imageData3) {
        this.jv = imageData;
        this.ju = imageData2;
        Bitmap bitmap = imageData3 != null ? imageData3.getBitmap() : null;
        if (bitmap != null) {
            this.fB.a(bitmap, true);
            RelativeLayout.LayoutParams layoutParams = this.js;
            int i = -this.fB.getMeasuredWidth();
            layoutParams.leftMargin = i;
            layoutParams.bottomMargin = i;
        }
        dW();
    }

    public fx getCloseButton() {
        return this.fB;
    }

    public ImageView getImageView() {
        return this.imageView;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        dW();
    }

    public void setAgeRestrictions(String str) {
        if (TextUtils.isEmpty(str)) {
            this.jt.setVisibility(8);
            return;
        }
        this.jt.e(1, -7829368);
        this.jt.setPadding(this.uiUtils.L(2), 0, 0, 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int iL = this.uiUtils.L(10);
        layoutParams.topMargin = iL;
        layoutParams.leftMargin = iL;
        layoutParams.addRule(5, jr);
        layoutParams.addRule(6, jr);
        this.jt.setLayoutParams(layoutParams);
        this.jt.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        this.jt.a(1, MediaAdView.COLOR_PLACEHOLDER_GRAY, this.uiUtils.L(3));
        this.jt.setBackgroundColor(1711276032);
        this.jt.setText(str);
    }
}
