package com.bytedance.sdk.openadsdk.component.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.core.e.i;

/* JADX INFO: compiled from: BannerCellView.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class c extends FrameLayout {
    private ImageView a;
    private final Context b;
    private i c;

    public c(Context context) {
        super(context);
        this.b = context;
        c();
    }

    private void c() {
        ImageView imageView = new ImageView(this.b);
        this.a = imageView;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.a.setScaleType(ImageView.ScaleType.FIT_XY);
        addView(this.a);
    }

    i a() {
        return this.c;
    }

    void a(i iVar) {
        this.c = iVar;
    }

    void a(Bitmap bitmap) {
        this.a.setImageBitmap(bitmap);
    }

    void b() {
        this.a.setImageBitmap(null);
        setOnClickListener(null);
        this.c = null;
    }
}
