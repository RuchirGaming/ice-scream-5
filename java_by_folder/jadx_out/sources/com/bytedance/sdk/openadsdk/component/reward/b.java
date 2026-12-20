package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;

/* JADX INFO: compiled from: FullScreenVideoController.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b extends com.bytedance.sdk.openadsdk.core.video.c.a {
    @Override // com.bytedance.sdk.openadsdk.core.video.c.a
    protected int a() {
        return 2;
    }

    public b(Context context, ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.e.i iVar) {
        super(context, viewGroup, iVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.a
    protected void a(int i, int i2) {
        if (this.b == null) {
            return;
        }
        String str = this.h ? "play_error" : "play_start_error";
        Map<String, Object> mapA = ag.a(this.b, i, i2, u());
        mapA.put("play_type", Integer.valueOf(ag.a(this, this.g)));
        if (this.h) {
            mapA.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(p()));
            mapA.put("percent", Integer.valueOf(r()));
            mapA.put("buffers_time", Long.valueOf(o()));
        }
        com.bytedance.sdk.openadsdk.d.e.c(this.a.get(), this.b, "fullscreen_interstitial_ad", str, mapA);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.a
    protected void b() {
        Map<String, Object> mapC = C();
        mapC.put("play_type", Integer.valueOf(ag.a(this, this.g)));
        com.bytedance.sdk.openadsdk.d.e.a(this.a.get(), this.b, "fullscreen_interstitial_ad", "feed_over", this.c, 100, mapC);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.a
    protected void c() {
        Map<String, Object> mapC = C();
        mapC.put("play_type", Integer.valueOf(ag.a(this, this.g)));
        com.bytedance.sdk.openadsdk.d.e.a(this.a.get(), this.b, "fullscreen_interstitial_ad", "play_pause", p(), r(), mapC);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.a
    protected void d() {
        Map<String, Object> mapC = C();
        mapC.put("play_type", Integer.valueOf(ag.a(this, this.g)));
        com.bytedance.sdk.openadsdk.d.e.a(this.a.get(), this.b, "fullscreen_interstitial_ad", "continue_play", this.i, r(), mapC);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.a
    protected void e() {
        Map<String, Object> mapB = B();
        mapB.put("play_type", Integer.valueOf(ag.a(this, this.g)));
        com.bytedance.sdk.openadsdk.d.e.b(this.a.get(), this.b, "fullscreen_interstitial_ad", "feed_play", mapB);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.a
    protected void f() {
        Map<String, Object> mapB = B();
        mapB.put("play_type", Integer.valueOf(ag.a(this, this.g)));
        com.bytedance.sdk.openadsdk.d.e.b(this.a.get(), this.b, "fullscreen_interstitial_ad", "play_start", mapB);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.c.a
    protected void g() {
        Map<String, Object> mapB = B();
        mapB.put("play_type", Integer.valueOf(ag.a(this, this.g)));
        com.bytedance.sdk.openadsdk.d.e.b(this.a.get(), this.b, "fullscreen_interstitial_ad", "feed_play", mapB);
    }
}
