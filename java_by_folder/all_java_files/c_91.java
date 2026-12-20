package com.bytedance.sdk.openadsdk.j;

import android.graphics.Bitmap;
import com.bytedance.sdk.adnet.core.m;
import com.bytedance.sdk.openadsdk.core.f;

/* JADX INFO: compiled from: StatsImageListener.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class c extends b {
    private boolean a;
    private com.bytedance.sdk.openadsdk.i.a.b b;

    @Override // com.bytedance.sdk.openadsdk.j.b, com.bytedance.sdk.adnet.b.d.e
    public void a() {
    }

    @Override // com.bytedance.sdk.openadsdk.j.b, com.bytedance.sdk.adnet.core.m.a
    public void a(m<Bitmap> mVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.j.b, com.bytedance.sdk.adnet.b.d.e
    public void b() {
    }

    public void a(String str) {
        com.bytedance.sdk.openadsdk.i.a.b bVar;
        if (!this.a || (bVar = this.b) == null) {
            return;
        }
        bVar.c(str);
    }

    public void a(int i) {
        com.bytedance.sdk.openadsdk.i.a.b bVar;
        if (!this.a || (bVar = this.b) == null) {
            return;
        }
        bVar.a(i);
    }

    public void b(String str) {
        com.bytedance.sdk.openadsdk.i.a.b bVar;
        if (!this.a || (bVar = this.b) == null) {
            return;
        }
        bVar.e(str);
    }

    public void c(String str) {
        com.bytedance.sdk.openadsdk.i.a.b bVar;
        if (!this.a || (bVar = this.b) == null) {
            return;
        }
        bVar.d(str);
    }

    public void d(String str) {
        com.bytedance.sdk.openadsdk.i.a.b bVar;
        if (!this.a || (bVar = this.b) == null) {
            return;
        }
        bVar.g(str);
    }

    public c(boolean z) {
        this.a = z;
        if (z) {
            this.b = com.bytedance.sdk.openadsdk.i.a.b.b();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.j.b, com.bytedance.sdk.adnet.b.d.e
    public void a(com.bytedance.sdk.adnet.b.d.c cVar, boolean z) {
        if (!this.a || this.b == null) {
            return;
        }
        if (cVar == null || cVar.a() == null) {
            this.b.b(202).f(f.a(202));
            com.bytedance.sdk.openadsdk.i.a.a().e(this.b);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.j.b, com.bytedance.sdk.adnet.core.m.a
    public void b(m<Bitmap> mVar) {
        com.bytedance.sdk.openadsdk.i.a.b bVar;
        if (!this.a || (bVar = this.b) == null) {
            return;
        }
        bVar.b(201).f(f.a(201));
        com.bytedance.sdk.openadsdk.i.a.a().e(this.b);
    }
}
