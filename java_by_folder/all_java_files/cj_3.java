package com.inmobi.media;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.GravityCompat;
import com.google.android.exoplayer2.audio.WavUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;

/* JADX INFO: compiled from: MraidResizeProcessor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cj {
    public n a;
    public ViewGroup b;
    public int c;

    public cj(n nVar) {
        this.a = nVar;
    }

    public final void a() {
        if (this.b == null) {
            ViewGroup viewGroup = (ViewGroup) this.a.getParent();
            this.b = viewGroup;
            this.c = viewGroup.indexOfChild(this.a);
        }
        cl resizeProperties = this.a.getResizeProperties();
        b();
        a(resizeProperties);
    }

    private void b() {
        if (this.b != null) {
            FrameLayout frameLayout = new FrameLayout(this.a.getContainerContext());
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(this.a.getWidth(), this.a.getHeight());
            frameLayout.setId(65535);
            this.b.addView(frameLayout, this.c, layoutParams);
            this.b.removeView(this.a);
        }
    }

    private void a(cl clVar) {
        float f = hj.a().c;
        int i = (int) ((clVar.width * f) + 0.5f);
        int i2 = (int) ((clVar.height * f) + 0.5f);
        ViewGroup viewGroup = this.b;
        View rootView = viewGroup == null ? null : viewGroup.getRootView();
        if (rootView != null) {
            FrameLayout frameLayout = (FrameLayout) rootView.findViewById(R.id.content);
            FrameLayout frameLayout2 = new FrameLayout(this.a.getContainerContext());
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            RelativeLayout relativeLayout = new RelativeLayout(this.a.getContainerContext());
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i, i2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i, i2);
            frameLayout2.setId(WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
            ViewGroup viewGroup2 = this.a.getParent() instanceof ViewGroup ? (ViewGroup) this.a.getParent() : null;
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            relativeLayout.addView(this.a, layoutParams3);
            a(relativeLayout, clVar.customClosePosition);
            frameLayout2.addView(relativeLayout, layoutParams2);
            frameLayout.addView(frameLayout2, layoutParams);
            a(frameLayout, frameLayout2, clVar, this.b);
            frameLayout2.setBackgroundColor(0);
            return;
        }
        ha.a((byte) 1, cj.class.getSimpleName(), "Couldn't process resize request as root view was found null.");
    }

    private void a(ViewGroup viewGroup, String str) {
        float f = hj.a().c;
        cc ccVar = new cc(this.a.getContainerContext(), f, (byte) 1);
        ccVar.setId(65531);
        ccVar.setOnClickListener(new View.OnClickListener() { // from class: com.inmobi.media.cj.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cj.this.a.b();
            }
        });
        viewGroup.addView(ccVar, a(str, f));
    }

    private static RelativeLayout.LayoutParams a(String str, float f) {
        String strA = a(str);
        int i = (int) (f * 50.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
        if ("top-right".equals(strA) || Constants.ForceClosePosition.BOTTOM_RIGHT.equals(strA)) {
            layoutParams.addRule(11);
        }
        if (Constants.ForceClosePosition.BOTTOM_RIGHT.equals(strA) || Constants.ForceClosePosition.BOTTOM_LEFT.equals(strA) || "bottom-center".equals(strA)) {
            layoutParams.addRule(12);
            layoutParams.addRule(4);
        }
        if ("bottom-center".equals(strA) || "top-center".equals(strA) || TtmlNode.CENTER.equals(strA)) {
            layoutParams.addRule(13);
        }
        if ("top-center".equals(strA)) {
            layoutParams.addRule(10);
        }
        return layoutParams;
    }

    private static String a(String str) {
        if (str == null || str.length() == 0) {
            return "top-right";
        }
        return (Constants.ForceClosePosition.TOP_LEFT.equals(str) || "top-right".equals(str) || Constants.ForceClosePosition.BOTTOM_LEFT.equals(str) || Constants.ForceClosePosition.BOTTOM_RIGHT.equals(str) || "top-center".equals(str) || "bottom-center".equals(str) || TtmlNode.CENTER.equals(str)) ? str : "top-right";
    }

    private static void a(FrameLayout frameLayout, FrameLayout frameLayout2, cl clVar, ViewGroup viewGroup) {
        float f = hj.a().c;
        int i = (int) ((clVar.width * f) + 0.5f);
        int i2 = (int) ((clVar.height * f) + 0.5f);
        int i3 = (int) ((clVar.offsetX * f) + 0.5f);
        int i4 = (int) ((clVar.offsetY * f) + 0.5f);
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        frameLayout.getLocationOnScreen(iArr2);
        iArr[1] = iArr[1] - iArr2[1];
        iArr[0] = iArr[0] - iArr2[0];
        iArr[0] = iArr[0] + i3;
        iArr[1] = iArr[1] + i4;
        if (!clVar.allowOffscreen.booleanValue()) {
            if (i > frameLayout.getWidth() - iArr[0]) {
                iArr[0] = frameLayout.getWidth() - i;
            }
            if (i2 > frameLayout.getHeight() - iArr[1]) {
                iArr[1] = frameLayout.getHeight() - i2;
            }
            if (iArr[0] < 0) {
                iArr[0] = 0;
            }
            if (iArr[1] < 0) {
                iArr[1] = 0;
            }
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
        layoutParams.leftMargin = iArr[0];
        layoutParams.topMargin = iArr[1];
        layoutParams.gravity = GravityCompat.START;
        frameLayout2.setLayoutParams(layoutParams);
    }
}
