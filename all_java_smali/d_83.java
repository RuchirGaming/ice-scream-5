package com.bytedance.sdk.openadsdk.m;

import java.util.List;

/* JADX INFO: compiled from: TrackAdUrlImplEmpty.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class d implements a {
    private static volatile d a;

    @Override // com.bytedance.sdk.openadsdk.m.a
    public void a() {
    }

    @Override // com.bytedance.sdk.openadsdk.m.a
    public void a(List<String> list) {
    }

    @Override // com.bytedance.sdk.openadsdk.m.a
    public void b() {
    }

    public static d c() {
        if (a == null) {
            synchronized (d.class) {
                if (a == null) {
                    a = new d();
                }
            }
        }
        return a;
    }

    private d() {
    }
}
