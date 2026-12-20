package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.media.MediaMetadataRetriever;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: NativeVideoWrapper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class et extends RelativeLayout {
    private static final String a = et.class.getSimpleName();
    private es b;
    private ImageView c;
    private ProgressBar d;

    public et(Context context) {
        super(context);
        this.b = new es(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.b, layoutParams);
        ImageView imageView = new ImageView(getContext());
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.c.setVisibility(8);
        addView(this.c, layoutParams);
        ProgressBar progressBar = new ProgressBar(getContext());
        this.d = progressBar;
        progressBar.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        addView(this.d, layoutParams2);
        er erVar = new er(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.addRule(13);
        this.b.setMediaController(erVar);
        addView(erVar, layoutParams3);
    }

    public final void a() {
        RelativeLayout.LayoutParams layoutParams;
        double d;
        double dC;
        bu buVar = (bu) this.b.getTag();
        if (buVar != null) {
            try {
                String strB = buVar.b().b();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(strB);
                int iIntValue = Integer.valueOf(mediaMetadataRetriever.extractMetadata(18)).intValue();
                int iIntValue2 = Integer.valueOf(mediaMetadataRetriever.extractMetadata(19)).intValue();
                mediaMetadataRetriever.release();
                Point point = buVar.c.a;
                double dC2 = eu.c(point.x);
                double dC3 = eu.c(point.y);
                Double.isNaN(dC2);
                Double.isNaN(dC3);
                double d2 = dC2 / dC3;
                double d3 = iIntValue;
                double d4 = iIntValue2;
                Double.isNaN(d3);
                Double.isNaN(d4);
                if (d2 > d3 / d4) {
                    double dC4 = eu.c(point.y);
                    Double.isNaN(dC4);
                    Double.isNaN(d4);
                    Double.isNaN(d3);
                    d = d3 * ((dC4 * 1.0d) / d4);
                    dC = eu.c(point.y);
                } else {
                    double dC5 = eu.c(point.x);
                    double dC6 = eu.c(point.x);
                    Double.isNaN(dC6);
                    Double.isNaN(d3);
                    Double.isNaN(d4);
                    double d5 = d4 * ((dC6 * 1.0d) / d3);
                    d = dC5;
                    dC = d5;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) d, (int) dC);
            } catch (Exception e) {
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                fq.a().a(new gq(e));
                layoutParams = layoutParams2;
            }
            layoutParams.addRule(13);
            this.b.setLayoutParams(layoutParams);
        }
    }

    public void setPosterImage(Bitmap bitmap) {
        this.c.setImageBitmap(bitmap);
    }

    public es getVideoView() {
        return this.b;
    }

    public ImageView getPoster() {
        return this.c;
    }

    public ProgressBar getProgressBar() {
        return this.d;
    }
}
