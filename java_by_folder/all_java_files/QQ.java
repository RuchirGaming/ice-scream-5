package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class QQ implements View.OnTouchListener {
    public final /* synthetic */ TextureViewSurfaceTextureListenerC0634Hh A00;

    public QQ(TextureViewSurfaceTextureListenerC0634Hh textureViewSurfaceTextureListenerC0634Hh) {
        this.A00 = textureViewSurfaceTextureListenerC0634Hh;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.A00.A09 != null && motionEvent.getAction() == 1) {
            if (this.A00.A09.isShowing()) {
                this.A00.A09.hide();
            } else {
                this.A00.A09.show();
            }
        }
        return true;
    }
}
