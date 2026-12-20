package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fw extends FrameLayout {
    private final ImageView jl;

    public fw(Context context) {
        super(context);
        this.jl = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(this.jl, layoutParams);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.jl.setImageBitmap(bitmap);
    }
}
