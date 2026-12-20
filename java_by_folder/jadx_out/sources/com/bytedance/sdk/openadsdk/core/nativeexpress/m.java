package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;

/* JADX INFO: compiled from: TTNativeExpressDrawVideoAdImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class m extends n {
    public m(Context context, com.bytedance.sdk.openadsdk.core.e.i iVar, AdSlot adSlot) {
        super(context, iVar, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.n, com.bytedance.sdk.openadsdk.core.nativeexpress.k
    public void a(Context context, com.bytedance.sdk.openadsdk.core.e.i iVar, AdSlot adSlot) {
        this.d = "draw_ad";
        this.a = new NativeExpressVideoView(context, iVar, adSlot, "draw_ad");
        a(this.a, this.c);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.l, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setCanInterruptVideoPlay(boolean z) {
        if (this.a != null) {
            ((NativeExpressVideoView) this.a).setCanInterruptVideoPlay(z);
        }
    }
}
