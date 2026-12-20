package com.bytedance.sdk.openadsdk.preload.b;

/* JADX INFO: compiled from: Pipe.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class h {
    Class<? extends d> a;
    private com.bytedance.sdk.openadsdk.preload.b.b.a b;
    private Object[] c;

    private h(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        if (this.a == null) {
            throw new IllegalArgumentException("Interceptor class == null");
        }
    }

    Class<? extends d> a() {
        return this.a;
    }

    com.bytedance.sdk.openadsdk.preload.b.b.a b() {
        return this.b;
    }

    Object[] c() {
        return this.c;
    }

    /* JADX INFO: compiled from: Pipe.java */
    public static final class a {
        private Class<? extends d> a;
        private com.bytedance.sdk.openadsdk.preload.b.b.a b;
        private Object[] c;

        private a() {
        }

        public static a a() {
            return new a();
        }

        public a a(Class<? extends d> cls) {
            if (cls == null) {
                throw new IllegalArgumentException("interceptor class == null");
            }
            this.a = cls;
            return this;
        }

        public a a(com.bytedance.sdk.openadsdk.preload.b.b.a aVar) {
            this.b = aVar;
            return this;
        }

        public a a(Object... objArr) {
            if (objArr == null) {
                throw new IllegalArgumentException("args == null");
            }
            this.c = objArr;
            return this;
        }

        public h b() {
            return new h(this);
        }
    }
}
