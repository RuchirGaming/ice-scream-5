package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.ah;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class ExpressVideoView extends NativeVideoTsView implements View.OnClickListener {
    private boolean o;

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void a(boolean z) {
    }

    public ExpressVideoView(Context context, com.bytedance.sdk.openadsdk.core.e.i iVar, String str) {
        super(context, iVar, false, str, false, false);
        this.o = false;
        if ("draw_ad".equals(str)) {
            this.o = true;
        }
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void b() {
        this.d = false;
        int iD = ag.d(this.a.S());
        if ("banner_ad".equalsIgnoreCase(this.j)) {
            com.bytedance.sdk.openadsdk.core.n.h().r(String.valueOf(iD));
        }
        super.b();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void c() {
        if (this.o) {
            super.c();
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.o = z;
    }

    public void setShouldCheckNetChange(boolean z) {
        if (this.b != null) {
            this.b.f(z);
        }
    }

    public void d() {
        if (this.h != null) {
            ah.a((View) this.h, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    protected void onWindowVisibilityChanged(int i) {
        if (this.g != null && this.g.getVisibility() == 0) {
            k();
        } else {
            super.onWindowVisibilityChanged(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (this.g != null && this.g.getVisibility() == 0) {
            k();
        } else {
            super.onWindowFocusChanged(z);
        }
    }

    private void j() {
        ah.a((View) this.e, 0);
        ah.a((View) this.f, 0);
        ah.a((View) this.h, 8);
    }

    private void k() {
        g();
        if (this.e != null) {
            if (this.e.getVisibility() == 0) {
                return;
            } else {
                com.bytedance.sdk.openadsdk.j.e.c().a(this.a.B().g(), this.f);
            }
        }
        j();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.g != null && this.g.getVisibility() == 0) {
            ah.e(this.e);
        }
        c();
    }

    public void setShowAdInteractionView(boolean z) {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.h hVarV;
        if (this.b == null || (hVarV = this.b.v()) == null) {
            return;
        }
        hVarV.d(z);
    }

    protected void e() {
        g();
        ah.a((View) this.e, 0);
    }
}
