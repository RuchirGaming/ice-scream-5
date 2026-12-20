package com.bytedance.sdk.openadsdk.d;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: StatsDispatcher4MultiProcess.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class n extends c<com.bytedance.sdk.openadsdk.i.b.c.a> {
    private AtomicBoolean a = new AtomicBoolean(false);
    private boolean b;

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void b() {
    }

    public n(boolean z) {
        this.b = true;
        this.b = z;
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void a() {
        if (this.a.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.c.a.a(this.b);
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void a(com.bytedance.sdk.openadsdk.i.b.c.a aVar) {
        if (!this.a.get()) {
            a();
        }
        if (this.a.get()) {
            com.bytedance.sdk.openadsdk.multipro.c.a.a(aVar.a(), this.b);
        }
    }
}
