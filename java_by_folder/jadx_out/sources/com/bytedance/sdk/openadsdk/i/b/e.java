package com.bytedance.sdk.openadsdk.i.b;

/* JADX INFO: compiled from: LogUploaderImplEmpty.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class e implements a {
    private static volatile e a;

    @Override // com.bytedance.sdk.openadsdk.i.b.a
    public void a() {
    }

    @Override // com.bytedance.sdk.openadsdk.i.b.a
    public void a(com.bytedance.sdk.openadsdk.i.a.a aVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.b.a
    public void a(com.bytedance.sdk.openadsdk.i.a.a aVar, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.b.a
    public void b() {
    }

    public static e c() {
        if (a == null) {
            synchronized (e.class) {
                if (a == null) {
                    a = new e();
                }
            }
        }
        return a;
    }

    private e() {
    }
}
