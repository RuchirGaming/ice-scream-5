package com.bytedance.sdk.openadsdk.component.reward.b;

import android.app.Activity;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.FullInteractionStyleView;
import com.bytedance.sdk.openadsdk.core.e.i;

/* JADX INFO: compiled from: RewardFullTypeInteraction.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class c extends a {
    private FullInteractionStyleView i;

    public c(Activity activity, i iVar, int i, int i2) {
        super(activity, iVar, i, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.a
    public void a(FrameLayout frameLayout) {
        FullInteractionStyleView fullInteractionStyleView = new FullInteractionStyleView(this.a, this.g);
        this.i = fullInteractionStyleView;
        fullInteractionStyleView.setDownloadListener(this.h);
        this.i.a(this.b, this.f, this.e, this.c, this.d);
        frameLayout.addView(this.i.getInteractionStyleRootView());
    }

    public static boolean a(i iVar) {
        return (iVar == null || iVar.ae() == 100.0f) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.a
    public a.InterfaceC0056a a() {
        return new a.InterfaceC0056a() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.c.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.b.a.InterfaceC0056a
            public void a(boolean z) {
                if (c.this.i != null) {
                    c.this.i.setIsMute(z);
                }
            }
        };
    }

    public FrameLayout d() {
        FullInteractionStyleView fullInteractionStyleView = this.i;
        if (fullInteractionStyleView != null) {
            return fullInteractionStyleView.getVideoContainer();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.a
    public boolean b() {
        return e();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.a
    public boolean c() {
        return e();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.a
    public void a(com.bytedance.sdk.openadsdk.component.reward.a.c cVar, com.bytedance.sdk.openadsdk.component.reward.view.c cVar2) {
        cVar2.b(8);
        cVar2.a(8);
        if (this.b.c() == 2) {
            cVar.a(false);
            cVar.c(false);
            cVar.d(false);
            cVar2.d(8);
            return;
        }
        cVar.a(this.b.ag());
        cVar.c(e());
        cVar.d(e());
        if (e()) {
            cVar2.d(8);
        } else {
            cVar.d();
            cVar2.d(0);
        }
    }

    private boolean e() {
        if (this.b == null) {
            return false;
        }
        int iT = this.b.T();
        return iT == 15 || iT == 5 || iT == 50;
    }
}
