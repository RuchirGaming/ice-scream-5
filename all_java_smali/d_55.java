package com.bytedance.sdk.openadsdk.d;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AdEventDispatcher4MultiProcess.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class d extends c<a> {
    private AtomicBoolean a = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void b() {
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void a() {
        if (this.a.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.c.a.c();
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void a(a aVar) {
        if (!this.a.get()) {
            a();
        }
        if (this.a.get()) {
            com.bytedance.sdk.openadsdk.multipro.c.a.a(aVar.a());
        }
    }
}
