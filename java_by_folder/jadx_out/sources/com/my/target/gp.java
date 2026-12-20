package com.my.target;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gp extends RelativeLayout {
    private final boolean ld;
    private final RelativeLayout lg;
    private final ImageView lh;
    private final ImageView li;
    private final View.OnClickListener lj;
    private final io uiUtils;

    static class a implements View.OnClickListener {
        private final Context context;

        private a(Context context) {
            this.context = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://target.my.com/"));
                if (!(this.context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                this.context.startActivity(intent);
            } catch (Throwable th) {
                ae.a(th.getMessage());
            }
        }
    }

    public gp(Context context, io ioVar, boolean z) {
        super(context);
        this.lg = new RelativeLayout(context);
        ImageView imageView = new ImageView(context);
        this.lh = imageView;
        io.a(imageView, "logo_image");
        ImageView imageView2 = new ImageView(context);
        this.li = imageView2;
        io.a(imageView2, "store_image");
        this.uiUtils = ioVar;
        this.ld = z;
        this.lj = new a(context);
    }

    void a(int i, boolean z) {
        int iL;
        int iL2;
        int iL3;
        int iL4;
        int iL5;
        int iL6;
        int iL7;
        int i2 = i / 3;
        if (this.ld) {
            i2 = i / 5;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, i2);
        int iL8 = this.uiUtils.L(24);
        io ioVar = this.uiUtils;
        if (z) {
            iL = ioVar.L(4);
            iL2 = this.uiUtils.L(24);
            iL3 = this.uiUtils.L(8);
        } else {
            iL = ioVar.L(16);
            iL2 = this.uiUtils.L(24);
            iL3 = this.uiUtils.L(16);
        }
        layoutParams.setMargins(iL8, iL, iL2, iL3);
        layoutParams.addRule(15, -1);
        layoutParams.addRule(Build.VERSION.SDK_INT >= 17 ? 20 : 9);
        this.li.setScaleType(ImageView.ScaleType.FIT_START);
        this.li.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, i2);
        if (z) {
            iL4 = this.uiUtils.L(8);
            iL5 = this.uiUtils.L(4);
            iL6 = this.uiUtils.L(8);
            iL7 = this.uiUtils.L(8);
        } else {
            iL4 = this.uiUtils.L(24);
            iL5 = this.uiUtils.L(16);
            iL6 = this.uiUtils.L(24);
            iL7 = this.uiUtils.L(16);
        }
        layoutParams2.setMargins(iL4, iL5, iL6, iL7);
        layoutParams2.addRule(15, -1);
        layoutParams2.addRule(Build.VERSION.SDK_INT >= 17 ? 21 : 11);
        this.lh.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.lh.setLayoutParams(layoutParams2);
        this.lh.setOnClickListener(this.lj);
    }

    void initView() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12, -1);
        this.lg.setLayoutParams(layoutParams);
        this.lh.setImageBitmap(fi.Q(getContext()));
        this.lg.addView(this.lh);
        this.lg.addView(this.li);
        addView(this.lg);
    }
}
