package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.TextureView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.yandex.mobile.ads.R;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqq {
    private final aql a = new aql();
    private final aqz b = new aqz();

    public final aqo a(Context context, apk apkVar) {
        TextureView textureView = new TextureView(context);
        textureView.setVisibility(8);
        Button button = new Button(context);
        ara.a(button, apkVar.a());
        int iA = fe.a(context, 30.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, iA);
        int iA2 = fe.a(context, 7.0f);
        layoutParams.rightMargin = iA2;
        layoutParams.bottomMargin = iA2;
        layoutParams.gravity = 8388693;
        button.setLayoutParams(layoutParams);
        button.setVisibility(8);
        TextView textView = new TextView(context);
        textView.setBackground(context.getResources().getDrawable(R.drawable.yandex_ads_progress_view_background));
        textView.setTextColor(-1);
        textView.setTextSize(13.0f);
        textView.setSingleLine(true);
        textView.setGravity(17);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(fe.a(context, 40.0f), fe.a(context, 20.0f));
        int iA3 = fe.a(context, 7.0f);
        layoutParams2.topMargin = iA3;
        layoutParams2.leftMargin = iA3;
        layoutParams2.gravity = 8388659;
        textView.setLayoutParams(layoutParams2);
        textView.setVisibility(8);
        aqr aqrVar = new aqr(context, button, textView);
        aqrVar.addView(button);
        aqrVar.addView(textView);
        aqrVar.setVisibility(8);
        Button button2 = new Button(context);
        button2.setBackground(context.getResources().getDrawable(R.drawable.yandex_ads_video_ic_replay));
        int iA4 = fe.a(context, 90.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iA4, iA4);
        layoutParams3.gravity = 17;
        button2.setLayoutParams(layoutParams3);
        button2.setVisibility(8);
        aqv aqvVar = new aqv(context, button2);
        aqvVar.addView(button2);
        aqvVar.setVisibility(8);
        aqn aqnVar = new aqn(context, aqrVar, aqvVar);
        aqnVar.addView(aqrVar);
        aqnVar.addView(aqvVar);
        aqnVar.setVisibility(8);
        ProgressBar progressBar = new ProgressBar(context);
        progressBar.setIndeterminateDrawable(context.getResources().getDrawable(R.drawable.yandex_ads_video_progress_bar_background));
        int iA5 = fe.a(context, 45.0f);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(iA5, iA5);
        layoutParams4.gravity = 17;
        progressBar.setLayoutParams(layoutParams4);
        progressBar.setVisibility(8);
        aqy aqyVar = new aqy(context, progressBar);
        aqyVar.addView(progressBar);
        aqyVar.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        aqyVar.setVisibility(8);
        aqo aqoVar = new aqo(context, aqyVar, textureView, aqnVar);
        aqoVar.addView(aqyVar);
        aqoVar.addView(textureView);
        aqoVar.addView(aqnVar);
        return aqoVar;
    }
}
