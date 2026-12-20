package com.bytedance.sdk.openadsdk.preload.geckox.a.a;

/* JADX INFO: compiled from: CacheConfig.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    final int a;
    final c b;
    private final b c;

    private a(C0081a c0081a) {
        this.a = c0081a.a;
        this.c = c0081a.b;
        this.b = c0081a.c;
    }

    public b a() {
        return this.c;
    }

    public int b() {
        return this.a;
    }

    public c c() {
        return this.b;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.preload.geckox.a.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheConfig.java */
    public static final class C0081a {
        private int a;
        private b b = b.a;
        private c c;

        public C0081a a(int i) {
            this.a = i;
            return this;
        }

        public C0081a a(b bVar) {
            if (bVar == null) {
                bVar = b.a;
            }
            this.b = bVar;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }
}
